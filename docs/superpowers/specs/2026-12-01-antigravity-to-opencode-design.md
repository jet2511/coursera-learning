# Design: Di chuyển workflow từ Antigravity sang OpenCode

- Ngày: 2026-12-01
- Trạng thái: Đã duyệt thiết kế, chờ review spec trước khi lập kế hoạch triển khai

## Bối cảnh

Máy đang dùng song song hai hệ thống cấu hình agent:

- Antigravity (`~/.gemini`): `GEMINI.md` (persona, chuẩn code, skill protocol, memory protocol), ~80 skill trong `~/.gemini/config/skills`, 7 file `references/`, 7 `sidecars/`, và 8 MCP server trong `~/.gemini/antigravity/mcp_config.json` (mang credentials dạng plaintext).
- OpenCode (`~/.config/opencode`): `opencode.json` với 6 MCP server viết theo cấu trúc cũ (server đặt trực tiếp dưới `mcp`, dùng `enabled`), tự discover ~30 skill từ `~/.claude/skills`, chưa có `AGENTS.md` global.

Mục tiêu là chuyển workflow làm việc cốt lõi sang OpenCode mà không làm mất khả năng quay lại Antigravity.

## Mục tiêu / Không nằm trong phạm vi

### Mục tiêu

- Chuyển persona, chuẩn code, skill selection protocol và memory protocol sang `AGENTS.md` global của OpenCode.
- Migrate toàn bộ ~80 skill Antigravity, với bản Antigravity được ưu tiên khi trùng ID.
- Gộp toàn bộ MCP server của hai hệ thống (6 + 8 = 14) vào cấu hình OpenCode format V2.
- Tách toàn bộ secrets khỏi file cấu hình sang file riêng ngoài repo.

### Không nằm trong phạm vi

- UI settings và footer của Antigravity (vim mode, approval mode, quota widget).
- `sidecars/` (script tiện ích không thuộc workflow cốt lõi).
- Gỡ bỏ hoặc chỉnh sửa cấu hình Antigravity (giữ nguyên để rollback).
- Thay đổi model/provider đang dùng của OpenCode.

## Quyết định đã chốt với người dùng

| Quyết định | Lựa chọn |
| --- | --- |
| Phạm vi | Workflow cốt lõi: rules + skills + MCP, bỏ UI/sidecar |
| Memory protocol | Giữ nguyên cả 4 bước `tdai_recall`, `tdai_memory_search`/`tdai_conversation_search`, `tdai_commit_turn`, `tdai_session_end`, kèm migrate MCP `tencentdb-agent-memory` |
| MCP cần migrate | Tất cả 8 server của Antigravity, cộng giữ 6 server hiện có của OpenCode |
| Skills | Migrate tất cả; bản Antigravity thắng khi trùng ID |
| Secrets | File riêng `~/.secrets/opencode/`, config dùng `{file:...}` |
| Vị trí design doc | `docs/superpowers/specs/` trong repo hiện tại |
| Cutover | Giữ nguyên Antigravity, chỉ backup + chỉnh OpenCode |

## Kiến trúc: copy độc lập

Chọn phương án copy độc lập thay vì adapter tham chiếu: OpenCode không đọc trực tiếp thư mục của Antigravity lúc runtime, mà có bản copy riêng. Antigravity vẫn còn nguyên trên máy để rollback, nhưng hai hệ thống sẽ tiến hóa riêng sau cutover.

Cấu trúc đích (tất cả nằm ngoài repo):

```text
~/.config/opencode/
├── opencode.jsonc                 # cấu hình V2, thay opencode.json
├── opencode.json.bak-pre-migrate  # backup của file cũ
├── AGENTS.md                       # chuyển từ ~/.gemini/GEMINI.md
├── skills/                          # copy ~80 skill từ ~/.gemini/config/skills
├── references/                      # copy 7 checklist từ ~/.gemini/config/references
├── mcp-servers/                     # copy script + node_modules từ ~/.gemini/antigravity/mcp-servers
└── ...

~/.secrets/opencode/                 # file secrets, ngoài repo, không commit
~/.local/share/opencode/tdai-memory-db/  # snapshot DB copy từ Antigravity
```

## Thiết kế chi tiết

### 1. Instructions

`~/.config/opencode/AGENTS.md` được chuyển từ `GEMINI.md`, giữ nguyên các phần:

- Persona và co-working style (tiếng Việt, ngắn gọn, peer-to-peer).
- Code delivery standards (production-ready, không placeholder, defensive programming).
- Engineering standards theo stack (Java/Spring, Node/TS) và lệnh build/test.
- Skill & workflow selection protocol (`systematic-debugging` khi sửa lỗi, `brainstorming`/`architecture` khi thiết kế, `verification-before-completion` trước khi báo hoàn thành).
- Long-term memory protocol với 4 bước `tdai_*`, dùng workspace name làm `session_key`, và ngoại lệ "fast response" cho Q&A ngắn.

OpenCode nạp `~/.config/opencode/AGENTS.md` như global instructions; không cần cấu hình `instructions` thêm. Không tạo `CLAUDE.md` trùng nội dung.

### 2. Skills

- Copy toàn bộ thư mục skill từ `~/.gemini/config/skills` sang `~/.config/opencode/skills`, giữ nguyên cấu trúc `SKILL.md` + `scripts/` + `references/`.
- Không copy `~/.gemini/config/skills_backup` (bản sao cũ, trùng ID).
- Copy 7 file `~/.gemini/config/references/` sang `~/.config/opencode/references/` để các skill trỏ tới vẫn đọc được tài liệu; chỉnh lại path tương đối trong skill nếu có tham chiếu tới đường dẫn tuyệt đối Antigravity.
- Precedence của OpenCode: `~/.config/opencode/skills` cao hơn `~/.claude/skills`, nên skill trùng ID tự động dùng bản Antigravity mà không cần xóa bản cũ.
- Không migrate `sidecars/`.

### 3. MCP servers

Config `~/.config/opencode/opencode.jsonc` dùng cấu trúc V2:

```jsonc
{
  "$schema": "https://opencode.ai/config.json",
  "mcp": {
    "servers": {
      "...": { "type": "local", "command": ["..."] }
    }
  }
}
```

Danh sách server đích (14):

| Nhóm | Server | Nguồn | Kiểu đích |
| --- | --- | --- | --- |
| OpenCode hiện có | github, playwright, context7, sequential-thinking, gitnexus, postgresql | `opencode.json` | local, giữ lệnh cũ; bỏ `enabled`, dùng `disabled` nếu cần tắt |
| Tri thức | ipas-hub | Antigravity | remote (URL SSE cũ), dự phòng `protocol: "legacy"` |
| Tri thức | stitch | Antigravity | remote, `oauth: false`, header API key qua `{file:}` |
| Dữ liệu | mysql | Antigravity | local, script/node_modules copy sang `mcp-servers/` |
| Dữ liệu | tencentdb-agent-memory | Antigravity | local, binary giữ nguyên tại `d:/Projects/Personal/AI/TencentDB-Agent-Memory/dist/src/mcp-server.mjs`, `TDAI_DATA_DIR` trỏ tới DB copy mới |
| Hạ tầng | ssh | Antigravity | local, copy node_modules |
| Observability | graylog, grafana, elk-apm | Antigravity | local, copy script `.mjs` |

Lưu ý chuyển đổi:

- Mọi credentials trong `command`, `args`, `environment`, `headers` được thay bằng `{file:~/.secrets/opencode/<name>}` hoặc `{env:...}`. File secrets không có newline cuối để trùng khớp giá trị.
- Local server Antigravity dùng `node`/đường dẫn node tuyệt đối; giữ interpreter và chỉ đổi đường dẫn script về `~/.config/opencode/mcp-servers/`.
- `postgresql` server hiện tại cũng có credentials plaintext trong `command`: tách ra secrets trong đợt này.

### 4. Secrets

- Tạo `~/.secrets/opencode/` ngoài repo, chỉ chứa giá trị (DB URI, password, API key, session/token, LLM key), mỗi server một file.
- Không ghi giá trị secrets vào design doc, plan, hay bất kỳ file được commit.
- Nếu credentials từng nằm plaintext trong file cấu hình cũ, ghi chú trong plan bước rotate (không tự rotate trong đợt migrate).

## Verification plan

1. `opencode mcp list` — 14 server xuất hiện; nếu server nào `needs authentication`, dùng `/mcps` để authorize.
2. Session thử: kiểm tra skill bản Antigravity được advertise (ví dụ ID trùng như `brainstorming` phải là bản copy mới).
3. Session thử: xác nhận `AGENTS.md` global được nạp (agent trả lời đúng persona/protocol khi hỏi).
4. Gọi tool `tdai_recall` với `session_key` mẫu để xác nhận memory server hoạt động với `TDAI_DATA_DIR` mới.
5. Chạy lại lệnh build/test mẫu (`mvn clean test` hoặc `npx vitest run`) trong project đại diện để xác nhận rules trong AGENTS.md không làm sai quy trình.

## Rollback

- Khôi phục `opencode.json` từ `opencode.json.bak-pre-migrate` (đổi tên nếu cần).
- Xóa `~/.config/opencode/skills`, `references`, `mcp-servers`, `AGENTS.md` copy và `~/.secrets/opencode/` nếu muốn quay lại hoàn toàn.
- Antigravity không bị đụng tới trong suốt quá trình, nên cấu hình gốc và `memory-db` gốc vẫn dùng được ngay.

## Rủi ro / Giảm thiểu

| Rủi ro | Giảm thiểu |
| --- | --- |
| `ipas-hub` dùng SSE cũ, OpenCode V2 dùng Streamable HTTP | Thử `protocol: "legacy"`; nếu vẫn lỗi, giữ server `disabled` và ghi rõ trong bàn giao |
| ~110 skill được advertise gây tốn context | Nếu quan sát thấy overhead, đặt `metadata.opencode/autoinvoke: false` cho skill ít dùng (vẫn load được bằng ID) |
| DB memory tách riêng, không đồng bộ ngược về Antigravity | Chấp nhận theo phương án copy độc lập; ghi rõ ngày chốt snapshot |
| Skill có path tuyệt đối tới `~/.gemini/...` | Rà soát các file `SKILL.md`/script trong lúc copy và chỉnh sang đường dẫn mới |
| Secrets lộ trong file cấu hình cũ | Tách secrets trong đợt này; rotate là bước riêng, không làm tự động |

## Tiêu chí nghiệm thu

- OpenCode khởi động không lỗi cấu hình, `opencode mcp list` báo connected cho cả 14 server (hoặc có lý do document cho server bị disable).
- Skill trùng ID giữa Antigravity và `.claude/skills` trỏ tới bản copy từ Antigravity.
- `AGENTS.md` global chứa đủ 4 phần của `GEMINI.md` và memory protocol gọi được.
- Không có giá trị secrets nào nằm trong `opencode.jsonc` hay file trong repo.
- Antigravity nguyên vẹn; rollback được thực hiện trong một phiên nếu cần.
