# The Java Virtual Machine (JVM), Development Kit (JDK), and Runtime Environment (JRE) Explained

## 1. Mối quan hệ lồng ghép giữa JDK, JRE và JVM
Hệ thống phân tầng kiến trúc của Java tuân thủ nguyên lý lồng nhau:
```
+-------------------------------------------------------+
| JDK (Java Development Kit)                            |
|  +-------------------------------------------------+  |
|  | JRE (Java Runtime Environment)                  |  |
|  |  +-----------------------+  +-----------------+ |  |
|  |  | JVM                   |  | Core Libraries  | |  |
|  |  | (Java Virtual Machine)|  | & Components    | |  |
|  |  +-----------------------+  +-----------------+ |  |
|  +-------------------------------------------------+  |
|  +-------------------------------------------------+  |
|  | Development Tools: javac, jdb, jar, javadoc...   |  |
|  +-------------------------------------------------+  |
+-------------------------------------------------------+
```

---

## 2. Chi tiết từng thành phần

### A. JVM (Java Virtual Machine) - Động cơ thực thi & Phiên dịch
- **Bản chất:** Là máy ảo trừu tượng giúp máy tính chạy được chương trình Java.
- **Nhiệm vụ chính:**
  1. **Chuyển đổi Bytecode:** Chuyển đổi mã bytecode độc lập nền tảng (`.class`) thành mã máy (Machine code) tương thích với hệ điều hành cụ thể qua trình biên dịch **JIT (Just-In-Time Compiler)**.
  2. **Quản lý bộ nhớ tự động:** Chạy tiến trình **Garbage Collection (GC)** để tự động thu hồi vùng nhớ của các đối tượng không còn sử dụng, hạn chế tối đa rò rỉ bộ nhớ (memory leaks).
- **Hình ảnh ẩn dụ:** Giống như một **người phiên dịch đa ngôn ngữ** (chuyển ngữ Bytecode sang tiếng mẹ đẻ của từng loại CPU/OS).

---

### B. JRE (Java Runtime Environment) - Môi trường chạy ứng dụng
- **Bản chất:** Gói phần mềm chỉ dùng để **thực thi** (chạy) ứng dụng Java, không dùng để phát triển code.
- **Thành phần:**
  - Máy ảo JVM.
  - Các thư viện chuẩn cốt lõi (Core Libraries / Class Libraries như `rt.jar`, `java.lang`, `java.util`, `java.io`...).
  - Các file cấu hình hỗ trợ runtime.
- **Đặc điểm:** Không chứa các công cụ phát triển (như trình biên dịch `javac`).
- **Hình ảnh ẩn dụ:** Giống như một **căn phòng đã hoàn thiện đầy đủ nội thất** (chỉ việc dọn vào ở và sử dụng, nhưng không có sẵn dụng cụ như búa, cưa để xây sửa).

---

### C. JDK (Java Development Kit) - Bộ công cụ phát triển toàn diện
- **Bản chất:** Gói công cụ đầy đủ dành cho **lập trình viên** để viết, biên dịch, đóng gói, debug và chạy chương trình Java.
- **Thành phần:**
  - Toàn bộ gói **JRE** (bao gồm cả JVM và Core Libraries).
  - Trình biên dịch **`javac`** (Java Compiler: biên dịch file `.java` thành file bytecode `.class`).
  - Bộ công cụ gỡ lỗi (debugger: `jdb`), đóng gói lưu trữ (`jar`), tạo tài liệu (`javadoc`) và các CLI utilities khác.
- **Hình ảnh ẩn dụ:** Giống như **hộp đồ nghề hoàn chỉnh của một người thợ mộc** (chứa tất cả công cụ từ cưa, đục đến nguyên vật liệu để dựng nên sản phẩm từ đầu).

---

## 3. Bảng so sánh tổng hợp

| Đặc điểm | JVM | JRE | JDK |
| :--- | :--- | :--- | :--- |
| **Tên đầy đủ** | Java Virtual Machine | Java Runtime Environment | Java Development Kit |
| **Mục đích** | Thực thi bytecode và quản lý bộ nhớ runtime. | Cung cấp môi trường để **chạy** ứng dụng Java. | Cung cấp công cụ để **phát triển & chạy** ứng dụng Java. |
| **Đối tượng sử dụng** | Được gọi ngầm bởi JRE/JDK. | Người dùng cuối (End-users) hoặc máy chủ triển khai (Deploy-only). | Lập trình viên phần mềm (Developers). |
| **Chứa trình biên dịch `javac`?** | Không | Không | **Có** |
| **Phụ thuộc nền tảng?** | **Có** (mỗi OS có JVM riêng để sinh mã máy riêng). | **Có** (tùy thuộc vào OS). | **Có** (tải bản riêng cho Windows, Linux, macOS). |

---

## 4. Chu kỳ phát hành & Phiên bản (Release Cadence)
- JDK, JRE và JVM luôn được cập nhật đồng bộ theo số hiệu phiên bản.
- Phiên bản ổn định mới (tại thời điểm tài liệu phát hành): **Java 23** (tháng 09/2024).
- Oracle duy trì cập nhật định kỳ hàng quý qua các bản vá bảo mật và hiệu năng (Critical Patch Updates - CPU).
