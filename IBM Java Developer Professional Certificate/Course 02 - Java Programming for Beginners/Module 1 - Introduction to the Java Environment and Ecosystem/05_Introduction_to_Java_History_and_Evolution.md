# Introduction to Java: History and Evolution

## 1. Bản chất & Đặc tính cốt lõi của Java
- **Định nghĩa:** Java là ngôn ngữ lập trình bậc cao (high-level language), đa năng, hướng đối tượng.
- **Triết lý WORA (Write Once, Run Anywhere):** Viết một lần, chạy mọi nơi. Code Java sau khi biên dịch thành **Bytecode** có thể chạy trên bất kỳ hệ điều hành/thiết bị nào có **JVM (Java Virtual Machine)** mà không cần sửa đổi mã nguồn.
- **Phạm vi ứng dụng:**
  - **Web Applications:** Hệ thống web quy mô lớn, backend chịu tải cao nhờ tính ổn định và khả năng mở rộng.
  - **Mobile Applications:** Ngôn ngữ nền tảng chính trong phát triển ứng dụng di động Android.
  - **Enterprise Software:** Xương sống của các tập đoàn lớn (LinkedIn, eBay...) để xử lý nghiệp vụ phức tạp và lượng dữ liệu khổng lồ.

---

## 2. Các mốc lịch sử quan trọng (Timeline)
- **1991:** **James Gosling** và đội ngũ tại **Sun Microsystems** phát triển ngôn ngữ mang tên ban đầu là **Oak**, dự định dùng cho thiết bị điện tử gia dụng (TV, đầu VCR).
- **1995:** Oak được đổi tên thành **Java** (lấy cảm hứng từ cà phê Java của Indonesia). Phiên bản **Java 1.0** chính thức ra mắt công chúng với trọng tâm là dễ học và bảo mật cao.
- **1998:** Ra mắt **Java 2**, giới thiệu thư viện đồ họa **Swing** (GUI) và **Collections Framework** (quản lý nhóm đối tượng hiệu quả).
- **1999:** Ra mắt **J2EE (Java 2 Platform, Enterprise Edition)**, cung cấp các chuẩn và framework chuyên biệt cho các giải pháp doanh nghiệp quy mô lớn.
- **2006:** Sun Microsystems chính thức **mã nguồn mở hóa Java**, hình thành cộng đồng toàn cầu đóng góp phát triển thư viện và công cụ.
- **2010:** **Oracle Corporation mua lại Sun Microsystems**, tiếp quản và duy trì lộ trình phát hành đều đặn với nhiều cải tiến lớn.

---

## 3. Các phiên bản đột phá & Tính năng quan trọng

| Phiên bản | Năm | Các tính năng nổi bật |
| :--- | :--- | :--- |
| **Java 5** | 2004 | - **Generics:** Đảm bảo an toàn kiểu dữ liệu (compile-time type safety).<br>- **Annotations:** Thêm metadata vào code (phục vụ kiểm tra lỗi, cấu hình).<br>- **Enhanced for loop:** Vòng lặp `for-each` duyệt collection ngắn gọn, giảm lỗi. |
| **Java 8** | 2014 | - **Lambda Expressions:** Lập trình hàm (functional programming), code tinh gọn.<br>- **Stream API:** Thao tác trên tập dữ liệu dạng luồng mượt mà, khai báo trực quan.<br>- **New Date/Time API (`java.time`):** Thay thế các class Date/Calendar cũ kỹ, chuẩn xác và thread-safe. |
| **Java 11 (LTS)** | 2018 | - **HTTP Client API:** Hỗ trợ HTTP/2, WebSocket, gửi request hiện đại bất đồng bộ.<br>- **Garbage Collector mới (ZGC/Epsilon):** Tối ưu quản lý bộ nhớ, giảm độ trễ (pause time) cho hệ thống lớn. |
| **Java 17 (LTS)** | 2021 | - **Pattern Matching for `instanceof`:** Giảm thiểu boilerplate code ép kiểu.<br>- **Sealed Classes:** Kiểm soát chặt chẽ class nào được phép kế thừa hoặc implement. |
| **Java 21 / 23** | 2023+ | - **Virtual Threads (Project Loom):** Đơn giản hóa lập trình đồng thời (concurrency), tạo hàng triệu thread nhẹ mà không sợ quá tải OS thread.<br>- **Record Patterns:** Hủy cấu trúc (deconstructing) records kết hợp pattern matching trực quan.<br>- **Foreign Function & Memory API:** Tương tác trực tiếp với native code (C/C++) và bộ nhớ ngoài an toàn, hiệu năng cao. |

*(Lưu ý: LTS = Long-Term Support - Phiên bản được hỗ trợ lâu dài cho doanh nghiệp).*

---

## 4. Các đặc tính tạo nên sự thành công bền vững của Java
1. **Platform Independence (Độc lập nền tảng):** Chạy trên Bytecode qua JVM.
2. **Ubiquitous (Hiện diện khắp mọi nơi):** Từ startup nhỏ đến hệ thống lõi ngân hàng, viễn thông, thương mại điện tử lớn.
3. **Backwards Compatibility (Tính tương thích ngược):** Điểm mạnh hàng đầu của Java — mã nguồn viết ở các phiên bản cũ gần như luôn chạy tốt trên JVM phiên bản mới, bảo vệ vốn đầu tư công nghệ của doanh nghiệp.
4. **Cộng đồng khổng lồ:** Tài liệu, thư viện mã nguồn mở, diễn đàn hỗ trợ phong phú.
