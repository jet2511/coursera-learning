# Using Key Java Features

## 1. 8 Đặc tính cốt lõi của Java (Key Features)

### 1. Lập trình hướng đối tượng (Object-Oriented Programming - OOP)
Java mô hình hóa thế giới thực thông qua các **Đối tượng (Objects)** và **Lớp (Classes)**:
- **Class:** Bản thiết kế (blueprint) định nghĩa thuộc tính (fields/properties) và hành vi (methods/actions).
- **Object:** Thực thể cụ thể được khởi tạo từ Class (Ví dụ: Class `Cars` định nghĩa màu sắc, tốc độ, tăng tốc; còn chiếc xe `red Toyota Corolla` là một object cụ thể).
- **4 Trụ cột OOP trong Java:**
  - **Encapsulation (Đóng gói):** Ẩn giấu trạng thái bên trong, chỉ cho phép truy cập/thay đổi thông qua các phương thức hợp lệ (ví dụ: số khung máy `engineNumber` để `private`, chỉ sửa qua method được ủy quyền để tránh can thiệp trái phép).
  - **Inheritance (Kế thừa):** Class con kế thừa thuộc tính/hành vi từ Class cha (ví dụ: `Car` kế thừa từ `Vehicle` có bánh xe, động cơ).
  - **Polymorphism (Đa hình):** Cùng một tên hành động nhưng hành vi khác nhau tùy đối tượng cụ thể (ví dụ: lệnh `start()` sẽ nổ máy ô tô nhưng với thuyền sẽ khởi động động cơ chân vịt).
  - **Abstraction (Trừu tượng hóa):** Tập trung vào bản chất hành vi thay vì chi tiết cài đặt.

---

### 2. Độc lập nền tảng (Platform Independence)
- Thực hiện qua triết lý **WORA (Write Once, Run Anywhere)**.
- Mã nguồn Java biên dịch thành **Bytecode** (`.class`). JVM trên từng hệ điều hành (Windows, macOS, Linux) sẽ thông dịch/JIT biên dịch bytecode thành mã máy phù hợp.
- Viết trên Windows, chạy nguyên vẹn trên Linux server mà không cần chỉnh sửa một dòng code nào.

---

### 3. Ngôn ngữ có định kiểu nghiêm ngặt (Strongly Typed Language)
- Mọi biến đều phải khai báo kiểu dữ liệu rõ ràng (`int`, `String`, `boolean`...) trước khi sử dụng.
- **Bắt lỗi tại thời điểm biên dịch (Compile-time type checking):** Ngăn chặn gán nhầm kiểu dữ liệu (ví dụ: không thể gán chuỗi vào biến `int`), giảm thiểu lỗi runtime trong các hệ thống doanh nghiệp lớn.

---

### 4. Quản lý bộ nhớ tự động (Automatic Memory Management)
- Tự động thu gom rác qua **Garbage Collection (GC)**.
- JVM tự động phát hiện khi nào một đối tượng không còn được tham chiếu và thu hồi vùng nhớ Heap, lập trình viên không phải giải phóng bộ nhớ thủ công (như `free()` / `delete` trong C/C++), giúp loại bỏ hầu hết rủi ro rò rỉ bộ nhớ (memory leaks).

---

### 5. Hỗ trợ đa luồng (Multithreading Support)
- Cho phép chạy đồng thời nhiều luồng thực thi trong cùng một tiến trình.
- Cải thiện tối đa hiệu năng và độ phản hồi (responsiveness).
- *Ví dụ:* Trong ứng dụng ngân hàng trực tuyến, một luồng xử lý nhận thao tác từ người dùng (UI), luồng khác chạy ngầm xử lý giao dịch tài chính mà không làm đơ ứng dụng.

---

### 6. Thư viện chuẩn phong phú (Comprehensive Standard Library)
- Cung cấp sẵn hàng nghìn class/interface chuẩn hóa cho các tác vụ phổ biến:
  - Thao tác I/O & File handling.
  - Cấu trúc dữ liệu & Thuật toán (Java Collections Framework).
  - Mạng (Networking & HTTP Client).
  - Xử lý Date & Time (`java.time`), Toán học, Bảo mật.
- Giúp tăng tốc độ phát triển và tránh việc phải tự viết lại các thành phần cơ bản (re-inventing the wheel).

---

### 7. Tính bảo mật tích hợp (Built-in Security)
- **Bytecode Verification:** Kiểm tra tính toàn vẹn và hợp lệ của bytecode trước khi thực thi để phát hiện mã độc.
- **Security Manager & Sandbox:** Kiểm soát chặt chẽ quyền truy cập file hệ thống, network và bộ nhớ của ứng dụng/applet.

---

### 8. Tính linh hoạt trên nhiều lĩnh vực (Domain Versatility)
- **Enterprise Web:** Spring Framework, Quarkus, Micronaut.
- **Mobile Development:** Nền tảng cốt lõi của Android OS.
- **Big Data & Cloud:** Hadoop, Spark, Kafka đều viết bằng Java/Scala trên JVM.

---

## 2. Xu hướng công nghệ Java hiện đại (Modern Trends)
1. **Cloud-Native & Microservices:**
   - Framework siêu nhẹ: **Spring Boot 3**, **Quarkus**, **Micronaut**.
   - Hỗ trợ **Native Image (GraalVM)**: Khởi động tức thì (mili-giây), ngốn ít RAM cho môi trường container/Kubernetes.
2. **Serverless Architecture:** Chạy Java function trên AWS Lambda, Google Cloud Functions.
3. **AI & Machine Learning:** Thư viện **Deep Learning 4J (DL4J)** và **DJL (Deep Java Library)** cho phép huấn luyện/tích hợp mô hình AI trực tiếp trong hệ sinh thái Java.
4. **Công cụ phát triển thế hệ mới:** IntelliJ IDEA, VS Code với Language Support for Java, tối ưu hóa AI coding assistant.
