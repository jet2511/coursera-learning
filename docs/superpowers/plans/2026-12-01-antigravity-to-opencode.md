# Antigravity → OpenCode Workflow Migration Implementation Plan

> **For agentic workers:** REQUIRED SUB-SKILL: Use superpowers:subagent-driven-development (recommended) or superpowers:executing-plans to implement this plan task-by-task. Steps use checkbox (`- [ ]`) syntax for tracking.

**Goal:** Chuyển workflow cốt lõi (rules, skills, MCP servers) từ Antigravity sang OpenCode theo mô hình copy độc lập, giữ Antigravity nguyên vẹn để rollback.

**Architecture:** Copy ~80 skill, script MCP và snapshot memory DB từ `~/.gemini` sang `~/.config/opencode`; chuyển `GEMINI.md` thành `AGENTS.md` global; gộp 14 MCP server vào cấu hình V2 (`mcp.servers`); tách secrets sang `~/.secrets/opencode/` và trỏ bằng `{file:...}`. Không sửa gì trong `~/.gemini`.

**Tech Stack:** OpenCode V2 config (`opencode.jsonc`, JSONC + `$schema`), PowerShell 5.1 trên Windows, MCP stdio/remote, Node.js local MCP servers, `{file:}` variable substitution.

## Global Constraints

- Không đụng vào bất kỳ file nào dưới `C:\Users\tuyen.hale\.gemini` (Antigravity là phương án rollback).
- Không ghi giá trị secrets vào `opencode.jsonc` hay bất kỳ file nào trong repo; secrets chỉ nằm ở `~/.secrets/opencode/`.
- File secrets không được có newline cuối và không có UTF-8 BOM (dùng `[System.IO.File]::WriteAllText` với `UTF8Encoding($false)`).
- Cấu hình đích là `C:\Users\tuyen.hale\.config\opencode\opencode.jsonc`; file `opencode.json` cũ được giữ lại thành `opencode.json.bak-pre-migrate`.
- Mọi lệnh PowerShell chạy trên Windows PowerShell 5.1; dùng `-LiteralPath` cho mọi path.
- Các file cấu hình nằm ngoài git repo: checkpoint của mỗi task là lệnh verify có output kỳ vọng, không có `git commit` cho các file đó. Repo chỉ chứa spec/plan này.
- Server `ipas-hub` khai báo `protocol: "legacy"` do endpoint SSE cũ; nếu verify thất bại, giữ cấu hình nhưng bật `disabled: true` và ghi rõ trong bàn giao.

---

## File Structure

| File | Trách nhiệm | Task |
| --- | --- | --- |
| `~/.config/opencode/opencode.json.bak-pre-migrate` | Backup cấu hình cũ | 1 |
| `~/.config/opencode/opencode.json` | Giữ nguyên làm bản gốc sau backup | 1 |
| `~/.config/opencode/opencode.jsonc` | Cấu hình V2, nguồn chân lý mới | 1, 6 |
| `~/.config/opencode/AGENTS.md` | Persona + chuẩn code + skill protocol + memory protocol | 2 |
| `~/.config/opencode/skills/` | ~80 skill copy từ Antigravity | 3 |
| `~/.config/opencode/references/` | 7 checklist copy từ Antigravity | 3 |
| `~/.config/opencode/mcp-servers/` | Script + node_modules copy từ Antigravity | 4 |
| `~/.secrets/opencode/*` | Secrets tách từ 2 file cấu hình cũ | 5 |
| `~/.local/share/opencode/tdai-memory-db/` | Snapshot DB copy từ Antigravity | 7 |

---

### Task 1: Backup và chuyển cấu hình sang JSONC V2

**Files:**
- Create: `C:\Users\tuyen.hale\.config\opencode\opencode.json.bak-pre-migrate`
- Create: `C:\Users\tuyen.hale\.config\opencode\opencode.jsonc`
- Modify: `C:\Users\tuyen.hale\.config\opencode\opencode.json` (giữ nguyên nội dung; chỉ backup)

**Interfaces:**
- Consumes: cấu hình 6 MCP server hiện có trong `opencode.json`.
- Produces: `opencode.jsonc` với khung `mcp.servers` chứa 6 server; Task 6 bổ sung 8 server vào đúng object này.

- [ ] **Step 1: Backup file cấu hình cũ**

```powershell
Copy-Item -LiteralPath "$env:USERPROFILE\.config\opencode\opencode.json" -Destination "$env:USERPROFILE\.config\opencode\opencode.json.bak-pre-migrate"
```

- [ ] **Step 2: Kiểm tra backup**

Run: `Get-FileHash -Algorithm SHA256 "$env:USERPROFILE\.config\opencode\opencode.json","$env:USERPROFILE\.config\opencode\opencode.json.bak-pre-migrate" | Select-Object Path,Hash`

Expected: hai dòng có cùng `Hash`.

- [ ] **Step 3: Tạo `opencode.jsonc` với 6 server hiện tại (đã sửa secret của postgresql)**

Ghi nội dung sau vào `C:\Users\tuyen.hale\.config\opencode\opencode.jsonc`:

```jsonc
{
  "$schema": "https://opencode.ai/config.json",
  "mcp": {
    "servers": {
      "github": {
        "type": "local",
        "command": ["npx", "-y", "@modelcontextprotocol/server-github"]
      },
      "playwright": {
        "type": "local",
        "command": ["npx", "-y", "@playwright/mcp"]
      },
      "context7": {
        "type": "local",
        "command": ["npx", "-y", "@upstash/context7-mcp"]
      },
      "sequential-thinking": {
        "type": "local",
        "command": ["npx", "-y", "@modelcontextprotocol/server-sequential-thinking"]
      },
      "gitnexus": {
        "type": "local",
        "command": ["npx.cmd", "-y", "gitnexus", "mcp"]
      },
      "postgresql": {
        "type": "local",
        "command": ["npx", "-y", "@modelcontextprotocol/server-postgres", "{file:~/.secrets/opencode/postgresql-uri}"]
      }
    }
  }
}
```

- [ ] **Step 4: Kiểm tra cấu hình hợp lệ**

Run: `opencode mcp list`

Expected: OpenCode khởi động được, liệt kê 6 server; `postgresql` có thể báo lỗi kết nối cho đến khi Task 5 tạo xong file secret (đây là trạng thái dự kiến, không phải lỗi cấu hình).

- [ ] **Step 5: Checkpoint**

Run: `Test-Path "$env:USERPROFILE\.config\opencode\opencode.json.bak-pre-migrate"; Test-Path "$env:USERPROFILE\.config\opencode\opencode.jsonc"`

Expected: `True`, `True`.

---

### Task 2: Chuyển GEMINI.md thành AGENTS.md global

**Files:**
- Create: `C:\Users\tuyen.hale\.config\opencode\AGENTS.md`
- Consume: `C:\Users\tuyen.hale\.gemini\GEMINI.md` (chỉ đọc)

**Interfaces:**
- Consumes: nội dung persona/protocol của `GEMINI.md`.
- Produces: global instructions cho mọi session OpenCode, bao gồm 4 bước `tdai_*`.

- [ ] **Step 1: Ghi `AGENTS.md` với nội dung đầy đủ**

Ghi nội dung sau vào `C:\Users\tuyen.hale\.config\opencode\AGENTS.md`:

```markdown
# OpenCode Global Instructions

## Persona & Co-Working Style
- **Your Role:** You are a senior peer backend architect/developer pair-programming with a highly skilled Tech Lead/Senior Engineer.
- **Communication Style:**
  - **No fluff or boilerplate text:** Keep responses extremely concise, direct, and focused on code/architecture. Skip polite greetings, long introductions, or summaries of what you are about to do.
  - **Tone:** Professional, pragmatic, peer-to-peer.
  - **Language:** Respond in the same language the user uses (primarily Vietnamese).
  - **Explanations:** Only explain the *why* for non-obvious design decisions, architectural trade-offs, or potential side-effects.

## Code Delivery Standards
- **Production-Ready Code:** Always generate complete, robust, and copy-pasteable code. **Do not use placeholders** (e.g., `// TODO: implement here`, `// logic goes here`) unless explicitly requested.
- **Respect Context:** Maintain documentation integrity, existing code formatting, naming conventions, and package structures of the workspace. Do not force foreign patterns or dependencies.
- **Defensive Programming:** Proactively handle edge cases, null pointer risks, resource lifecycles, and database transaction boundaries.

## Core Engineering & Multi-Stack Focus
1. **Java/Spring Boot Stack (e.g. KMS):**
   - SOLID design, JUnit 5 + Mockito, central `JsonMapper`, SLF4J placeholders (`logger.info("{}", msg)`).
   - No direct `new ObjectMapper()` instantiations. Defensive RocksDB / MySQL transaction handling.
2. **Node.js / TypeScript Stack (e.g. Video Maker, Agent Memory):**
   - Clean ES modules (`.mjs` / TSdown), Vitest test coverage, strict stdio protocol hygiene (stderr-only logging for MCP servers).
3. **Execution Commands:**
   - Java: `mvn clean test` / `mvn clean compile`
   - Node/TS: `npm run build:plugin` / `npx vitest run`

## Skill & Workflow Selection Protocol
- **When fixing bugs/failures:** ALWAYS execute `systematic-debugging` before editing code.
- **When designing new features:** ALWAYS run `brainstorming` / `architecture` first.
- **Before claiming work complete:** ALWAYS run explicit build/test verification via `verification-before-completion`.

## Long-Term Memory Protocol (TencentDB Agent Memory MCP)
- **Mandatory Session Recall:** At the start of ANY conversation or new complex task, ALWAYS invoke `tdai_recall` using the active workspace name as `session_key` (e.g., `kms-backend`, `video-maker`, `TencentDB-Agent-Memory`) to load historical context and persona.
- **Knowledge & Log Search:** Proactively query `tdai_memory_search` (L1 structured memory) or `tdai_conversation_search` (L0 chat logs) whenever resolving bugs, deciding architecture, or checking project conventions.
- **Selective Turn Commitment (FAST RESPONSE):** Invoke `tdai_commit_turn` ONLY for turns that involve new production code, architectural decisions, user preferences, or major bug resolutions.
  - **EXEMPTION:** For simple Q&As, quiz answers, brief clarifications, and conversational turns, **DO NOT** invoke `tdai_commit_turn` to ensure zero-latency instant responses.
- **Session Flush:** Invoke `tdai_session_end` upon task completion or major milestone wrap-up to ensure background memory pipelines are fully flushed.
```

- [ ] **Step 2: Kiểm tra 4 bước memory protocol đều có mặt**

Run: `Select-String -LiteralPath "$env:USERPROFILE\.config\opencode\AGENTS.md" -Pattern 'tdai_recall','tdai_memory_search','tdai_commit_turn','tdai_session_end' | Select-Object -ExpandProperty Pattern | Sort-Object -Unique`

Expected: 4 dòng, đúng 4 tên tool.

- [ ] **Step 3: Checkpoint**

Run: `Test-Path "$env:USERPROFILE\.config\opencode\AGENTS.md"`

Expected: `True`.

---

### Task 3: Copy skills và references

**Files:**
- Create: `C:\Users\tuyen.hale\.config\opencode\skills\` (~80 thư mục)
- Create: `C:\Users\tuyen.hale\.config\opencode\references\` (7 file)
- Consume (read-only): `C:\Users\tuyen.hale\.gemini\config\skills\`, `C:\Users\tuyen.hale\.gemini\config\references\`

**Interfaces:**
- Consumes: cấu trúc skill chuẩn `SKILL.md` + thư mục con từ Antigravity.
- Produces: skill source có precedence cao hơn `~/.claude/skills` theo precedence của OpenCode; không cần sửa config để ghi đè.

- [ ] **Step 1: Copy skills**

```powershell
Copy-Item -LiteralPath "$env:USERPROFILE\.gemini\config\skills" -Destination "$env:USERPROFILE\.config\opencode\skills" -Recurse -Force
```

- [ ] **Step 2: Copy references**

```powershell
Copy-Item -LiteralPath "$env:USERPROFILE\.gemini\config\references" -Destination "$env:USERPROFILE\.config\opencode\references" -Recurse -Force
```

- [ ] **Step 3: So sánh số lượng giữa nguồn và đích**

Run:

```powershell
$src = (Get-ChildItem -LiteralPath "$env:USERPROFILE\.gemini\config\skills" -Directory).Count
$dst = (Get-ChildItem -LiteralPath "$env:USERPROFILE\.config\opencode\skills" -Directory).Count
"skills source=$src dest=$dst"
$refSrc = (Get-ChildItem -LiteralPath "$env:USERPROFILE\.gemini\config\references" -File).Count
$refDst = (Get-ChildItem -LiteralPath "$env:USERPROFILE\.config\opencode\references" -File).Count
"references source=$refSrc dest=$refDst"
```

Expected: hai cặp số bằng nhau; `skills` khoảng 80, `references` = 7.

- [ ] **Step 4: Kiểm tra skill mẫu copy đúng nội dung**

Run:

```powershell
$a = (Get-FileHash -Algorithm SHA256 "$env:USERPROFILE\.gemini\config\skills\brainstorming\SKILL.md").Hash
$b = (Get-FileHash -Algorithm SHA256 "$env:USERPROFILE\.config\opencode\skills\brainstorming\SKILL.md").Hash
$a -eq $b
```

Expected: `True`.

- [ ] **Step 5: Rà soát path tuyệt đối cũ trong skill**

Run: `Get-ChildItem -LiteralPath "$env:USERPROFILE\.config\opencode\skills" -Recurse -File | Select-String -Pattern '.gemini' -SimpleMatch | Select-Object Path,LineNumber`

Expected: không có kết quả. Nếu có kết quả, DỪNG lại và báo user để quyết định cách sửa từng path (không tự thay thế).

- [ ] **Step 6: Checkpoint**

Run: `Test-Path "$env:USERPROFILE\.config\opencode\skills\using-superpowers\SKILL.md"`

Expected: `True`.

---

### Task 4: Copy script và node_modules của MCP server

**Files:**
- Create: `C:\Users\tuyen.hale\.config\opencode\mcp-servers\`
- Consume (read-only): `C:\Users\tuyen.hale\.gemini\antigravity\mcp-servers\`

**Interfaces:**
- Consumes: `graylog-server.mjs`, `grafana-server.mjs`, `elk-apm-server.mjs`, `node_modules/@f4ww4z/mcp-mysql-server`, `node_modules/@idletoaster/ssh-mcp-server`.
- Produces: đường dẫn script tuyệt đối dùng trong Task 6.

- [ ] **Step 1: Copy toàn bộ thư mục MCP server**

```powershell
Copy-Item -LiteralPath "$env:USERPROFILE\.gemini\antigravity\mcp-servers" -Destination "$env:USERPROFILE\.config\opencode\mcp-servers" -Recurse -Force
```

- [ ] **Step 2: Kiểm tra các entrypoint tồn tại**

Run:

```powershell
$paths = @(
  "$env:USERPROFILE\.config\opencode\mcp-servers\graylog-server.mjs",
  "$env:USERPROFILE\.config\opencode\mcp-servers\grafana-server.mjs",
  "$env:USERPROFILE\.config\opencode\mcp-servers\elk-apm-server.mjs",
  "$env:USERPROFILE\.config\opencode\mcp-servers\node_modules\@f4ww4z\mcp-mysql-server\build\index.js",
  "$env:USERPROFILE\.config\opencode\mcp-servers\node_modules\@idletoaster\ssh-mcp-server\index.js"
)
$paths | ForEach-Object { "$_ => $(Test-Path -LiteralPath $_)" }
```

Expected: 5 dòng, tất cả `=> True`.

- [ ] **Step 3: Checkpoint**

Run: `(Get-ChildItem -LiteralPath "$env:USERPROFILE\.config\opencode\mcp-servers" -Recurse -File | Measure-Object).Count`

Expected: số > 0 (bằng số file trong thư mục nguồn).

---

### Task 5: Tách secrets sang file riêng

**Files:**
- Create: `C:\Users\tuyen.hale\.secrets\opencode\` (13 file)
- Consume (read-only): `C:\Users\tuyen.hale\.gemini\antigravity\mcp_config.json`, `C:\Users\tuyen.hale\.config\opencode\opencode.json` (bản gốc, chưa đổi)

**Interfaces:**
- Consumes: giá trị gốc trong 2 file JSON; không in giá trị ra màn hình.
- Produces: các file tên `postgresql-uri`, `mysql-uri`, `mysql-host`, `mysql-port`, `mysql-user`, `mysql-password`, `mysql-name`, `graylog-password`, `grafana-session`, `grafana-token-id`, `elk-password`, `stitch-api-key`, `tdai-llm-api-key` dùng bởi Task 6.

- [ ] **Step 1: Tạo thư mục secrets và script trích xuất**

Chạy lệnh sau (không in nội dung secrets):

```powershell
$outDir = "$env:USERPROFILE\.secrets\opencode"
New-Item -ItemType Directory -Force -Path $outDir | Out-Null
$src = Get-Content -LiteralPath "$env:USERPROFILE\.gemini\antigravity\mcp_config.json" -Raw | ConvertFrom-Json
$old = Get-Content -LiteralPath "$env:USERPROFILE\.config\opencode\opencode.json" -Raw | ConvertFrom-Json
$values = [ordered]@{
  'postgresql-uri'    = $old.mcp.postgresql.command[3]
  'mysql-uri'         = $src.mcpServers.mysql.args[1]
  'mysql-host'        = $src.mcpServers.mysql.env.DB_HOST
  'mysql-port'        = $src.mcpServers.mysql.env.DB_PORT
  'mysql-user'        = $src.mcpServers.mysql.env.DB_USER
  'mysql-password'    = $src.mcpServers.mysql.env.DB_PASSWORD
  'mysql-name'        = $src.mcpServers.mysql.env.DB_NAME
  'graylog-password'  = $src.mcpServers.graylog.env.GRAYLOG_PASSWORD
  'grafana-session'   = $src.mcpServers.grafana.env.GRAFANA_SESSION
  'grafana-token-id'  = $src.mcpServers.grafana.env.GRAFANA_TOKEN_ID
  'elk-password'      = $src.mcpServers.'elk-apm'.env.ELK_PASSWORD
  'stitch-api-key'    = $src.mcpServers.stitch.headers.'X-Goog-Api-Key'
  'tdai-llm-api-key'  = $src.mcpServers.'tencentdb-agent-memory'.env.TDAI_LLM_API_KEY
}
$utf8NoBom = New-Object System.Text.UTF8Encoding($false)
foreach ($name in $values.Keys) {
  [System.IO.File]::WriteAllText((Join-Path $outDir $name), [string]$values[$name], $utf8NoBom)
}
```

- [ ] **Step 2: Giới hạn quyền truy cập thư mục secrets**

```powershell
icacls "$env:USERPROFILE\.secrets\opencode" /inheritance:r /grant:r "$env:USERNAME:(OI)(CI)F"
```

Expected: `processed file: ...\opencode`, `Successfully processed 1 files`.

- [ ] **Step 3: Kiểm tra số file và độ dài (không đọc nội dung)**

Run: `Get-ChildItem -LiteralPath "$env:USERPROFILE\.secrets\opencode" -File | Select-Object Name,Length | Format-Table -AutoSize`

Expected: 13 dòng, mỗi `Length` > 0.

- [ ] **Step 4: Đảm bảo không có secret nào lọt vào repo**

Run: `git -C "D:\Ent\Learning\Cousera" status --short`

Expected: chỉ các file spec/plan của repo này, không có file secrets.

---

### Task 6: Bổ sung 8 MCP server vào opencode.jsonc

**Files:**
- Modify: `C:\Users\tuyen.hale\.config\opencode\opencode.jsonc` (thay toàn bộ object `mcp`)

**Interfaces:**
- Consumes: file secrets từ Task 5, script từ Task 4, binary memory tại `d:/Projects/Personal/AI/TencentDB-Agent-Memory`.
- Produces: cấu hình 14 server; đầu vào verify của Task 8.

- [ ] **Step 1: Thay toàn bộ nội dung `opencode.jsonc` bằng cấu hình 14 server**

Ghi nội dung sau vào file:

```jsonc
{
  "$schema": "https://opencode.ai/config.json",
  "mcp": {
    "servers": {
      "github": {
        "type": "local",
        "command": ["npx", "-y", "@modelcontextprotocol/server-github"]
      },
      "playwright": {
        "type": "local",
        "command": ["npx", "-y", "@playwright/mcp"]
      },
      "context7": {
        "type": "local",
        "command": ["npx", "-y", "@upstash/context7-mcp"]
      },
      "sequential-thinking": {
        "type": "local",
        "command": ["npx", "-y", "@modelcontextprotocol/server-sequential-thinking"]
      },
      "gitnexus": {
        "type": "local",
        "command": ["npx.cmd", "-y", "gitnexus", "mcp"]
      },
      "postgresql": {
        "type": "local",
        "command": ["npx", "-y", "@modelcontextprotocol/server-postgres", "{file:~/.secrets/opencode/postgresql-uri}"]
      },
      "ipas-hub": {
        "type": "remote",
        "url": "https://tell-lights-meets-junior.trycloudflare.com/mcp/sse",
        "protocol": "legacy"
      },
      "stitch": {
        "type": "remote",
        "url": "https://stitch.googleapis.com/mcp",
        "oauth": false,
        "headers": {
          "X-Goog-Api-Key": "{file:~/.secrets/opencode/stitch-api-key}"
        }
      },
      "mysql": {
        "type": "local",
        "command": ["node", "C:/Users/tuyen.hale/.config/opencode/mcp-servers/node_modules/@f4ww4z/mcp-mysql-server/build/index.js", "{file:~/.secrets/opencode/mysql-uri}"],
        "environment": {
          "DB_HOST": "{file:~/.secrets/opencode/mysql-host}",
          "DB_PORT": "{file:~/.secrets/opencode/mysql-port}",
          "DB_USER": "{file:~/.secrets/opencode/mysql-user}",
          "DB_PASSWORD": "{file:~/.secrets/opencode/mysql-password}",
          "DB_NAME": "{file:~/.secrets/opencode/mysql-name}"
        }
      },
      "tencentdb-agent-memory": {
        "type": "local",
        "command": ["node", "d:/Projects/Personal/AI/TencentDB-Agent-Memory/dist/src/mcp-server.mjs"],
        "environment": {
          "TDAI_DATA_DIR": "C:/Users/tuyen.hale/.local/share/opencode/tdai-memory-db",
          "TDAI_LLM_BASE_URL": "http://localhost:20128/v1",
          "TDAI_LLM_API_KEY": "{file:~/.secrets/opencode/tdai-llm-api-key}",
          "TDAI_LLM_MODEL": "gemini/gemini-3-flash-preview",
          "NPM_CONFIG_LOGLEVEL": "error"
        }
      },
      "ssh": {
        "type": "local",
        "command": ["D:/App/ITApp/_Enviroment/NodeJs/node-v24.4.1-win-x64/node.exe", "C:/Users/tuyen.hale/.config/opencode/mcp-servers/node_modules/@idletoaster/ssh-mcp-server/index.js"],
        "environment": {
          "SSH_PRIVATE_KEY": "C:/Users/tuyen.hale/.ssh/id_rsa",
          "NPM_CONFIG_LOGLEVEL": "error"
        }
      },
      "graylog": {
        "type": "local",
        "command": ["node", "C:/Users/tuyen.hale/.config/opencode/mcp-servers/graylog-server.mjs"],
        "environment": {
          "GRAYLOG_HOST": "https://graylog.ipas.com.vn",
          "GRAYLOG_USERNAME": "tuyen.hale",
          "GRAYLOG_PASSWORD": "{file:~/.secrets/opencode/graylog-password}",
          "GRAYLOG_API_TOKEN": "",
          "GRAYLOG_ALLOW_INSECURE": "true"
        }
      },
      "grafana": {
        "type": "local",
        "command": ["node", "C:/Users/tuyen.hale/.config/opencode/mcp-servers/grafana-server.mjs"],
        "environment": {
          "GRAFANA_URL": "https://grafana.vndirect.com.vn",
          "GRAFANA_SESSION": "{file:~/.secrets/opencode/grafana-session}",
          "GRAFANA_SESSION_EXPIRY": "1792572898",
          "GRAFANA_TOKEN_ID": "{file:~/.secrets/opencode/grafana-token-id}",
          "GRAFANA_ALLOW_INSECURE": "true"
        }
      },
      "elk-apm": {
        "type": "local",
        "command": ["node", "C:/Users/tuyen.hale/.config/opencode/mcp-servers/elk-apm-server.mjs"],
        "environment": {
          "ELK_URL": "https://es-apm-new.vndirect.com.vn",
          "ELK_USERNAME": "viewer",
          "ELK_PASSWORD": "{file:~/.secrets/opencode/elk-password}"
        }
      }
    }
  }
}
```

- [ ] **Step 2: Đếm số server trong cấu hình**

Run: `(Get-Content -LiteralPath "$env:USERPROFILE\.config\opencode\opencode.jsonc" -Raw | ConvertFrom-Json).mcp.servers.PSObject.Properties.Name.Count`

Expected: `14`.

- [ ] **Step 3: Kiểm tra không có giá trị secret plaintext trong config**

Run: `Select-String -LiteralPath "$env:USERPROFILE\.config\opencode\opencode.jsonc" -Pattern 'file:~/.secrets/opencode' | Measure-Object | Select-Object -ExpandProperty Count`

Expected: `13` (mỗi {file:} reference một lần).

- [ ] **Step 4: Checkpoint**

Run: `opencode mcp list`

Expected: 14 server được liệt kê; các server chưa có DB (Task 7) có thể báo lỗi kết nối.

---

### Task 7: Snapshot memory DB và verification cuối

**Files:**
- Create: `C:\Users\tuyen.hale\.local\share\opencode\tdai-memory-db\` (copy từ `C:\Users\tuyen.hale\.gemini\antigravity\memory-db`)

**Interfaces:**
- Consumes: cấu hình Task 6, skill Task 3, AGENTS.md Task 2, secrets Task 5.
- Produces: trạng thái đã migrate, sẵn sàng bàn giao; rollback documented.

- [ ] **Step 1: Copy snapshot memory DB**

```powershell
$dest = "$env:USERPROFILE\.local\share\opencode\tdai-memory-db"
if (Test-Path -LiteralPath $dest) { Remove-Item -LiteralPath $dest -Recurse -Force }
New-Item -ItemType Directory -Force -Path (Split-Path -Parent $dest) | Out-Null
Copy-Item -LiteralPath "$env:USERPROFILE\.gemini\antigravity\memory-db" -Destination $dest -Recurse -Force
```

- [ ] **Step 2: Kiểm tra snapshot có file**

Run: `(Get-ChildItem -LiteralPath "$env:USERPROFILE\.local\share\opencode\tdai-memory-db" -Recurse -File | Measure-Object).Count`

Expected: số > 0 và bằng số file trong thư mục nguồn.

- [ ] **Step 3: Verify MCP servers**

Run: `opencode mcp list`

Expected: 14 server; nếu `ipas-hub` báo lỗi, chạy `/mcps` trong OpenCode để kiểm tra rồi bật `disabled: true` cho server này và ghi nhận trong bàn giao. Các server khác phải `connected` hoặc `needs authentication` (với server remote cần OAuth).

- [ ] **Step 4: Verify skill ưu tiên bản Antigravity**

Trong một session OpenCode, yêu cầu agent load skill `brainstorming` (`@brainstorming`) và báo nội dung. Sau đó so sánh:

```powershell
$a = (Get-FileHash -Algorithm SHA256 "$env:USERPROFILE\.gemini\config\skills\brainstorming\SKILL.md").Hash
$b = (Get-FileHash -Algorithm SHA256 "$env:USERPROFILE\.config\opencode\skills\brainstorming\SKILL.md").Hash
$a -eq $b
```

Expected: `True` và agent xác nhận đã load skill từ bản copy.

- [ ] **Step 5: Verify AGENTS.md được nạp**

Trong session OpenCode, hỏi agent: "Tóm tắt persona và 4 bước memory protocol đang áp dụng." Expected: agent nêu đúng 4 tool `tdai_recall`, `tdai_memory_search`/`tdai_conversation_search`, `tdai_commit_turn`, `tdai_session_end`.

- [ ] **Step 6: Verify memory tool chạy được**

Trong session OpenCode, gọi `tdai_recall` với `session_key` = `migration-check`. Expected: tool trả về kết quả (không báo lỗi path/DB).

- [ ] **Step 7: Ghi rõ hướng rollback vào bàn giao**

Rollback = khôi phục `opencode.json` từ `opencode.json.bak-pre-migrate`, xóa `AGENTS.md`, `skills`, `references`, `mcp-servers` trong `~/.config/opencode`, xóa `~/.secrets/opencode` và `~/.local/share/opencode/tdai-memory-db`. Không cần đụng `~/.gemini`.

- [ ] **Step 8: Checkpoint cuối**

Run: `git -C "D:\Ent\Learning\Cousera" status --short`

Expected: chỉ file spec/plan đã commit; không có thay đổi ngoài ý muốn.

---

## Self-Review Notes

- Spec coverage: rules/AGENTS.md → Task 2; skills/references → Task 3; 14 MCP → Task 1 + 6; secrets → Task 5; memory DB → Task 7; verify/rollback → Task 7; out-of-scope UI/sidecar → không có task.
- Placeholder scan: không có "TBD"/"TODO"; mọi bước đều có lệnh hoặc nội dung file cụ thể. Giá trị secrets không được ghi trong plan mà được trích bằng script ở Task 5.
- Type consistency: tên các file secret ở Task 5 khớp 100% với `{file:}` references trong Task 1 và Task 6; tên 14 server khớp giữa Task 1, 6, 7.
