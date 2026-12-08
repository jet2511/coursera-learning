# Glossary: Advanced Object-Oriented Programming Concepts

> Glossary, 3 phút — Module 2: Advanced Object Oriented Programming Concepts in Java

Bảng thuật ngữ theo thứ tự bảng chữ cái, kèm giải nghĩa tiếng Việt.

| Term | Definition |
|---|---|
| **Abstract classes (Lớp trừu tượng)** | Chứa abstract method mà subclass bắt buộc implement, và concrete method có thể dùng lại hoặc override. |
| **Abstraction (Trừu tượng)** | Đơn giản hóa hệ thống phức tạp bằng cách ẩn chi tiết không cần thiết, chỉ expose tính năng thiết yếu. |
| **Anonymous inner class (Inner class vô danh)** | Không có tên; dùng để khởi tạo class không tái sử dụng ở nơi khác. Thường dùng để tạo subclass, implement interface hoặc mở rộng class với code tối thiểu. |
| **Code reusability (Tái sử dụng code)** | Cho phép class kế thừa method/property từ class khác, không phải viết lại code cũ. |
| **Compile-time polymorphism (Đa hình lúc biên dịch)** | Nhiều method cùng tên trong cùng class, khác số lượng/kiểu tham số; method được chọn lúc compile. Còn gọi là **method overloading**. |
| **Decoupling (Giảm liên kết)** | Tách code *sử dụng interface* khỏi code *implement interface* → hệ thống loosely coupled, dễ bảo trì. |
| **Dynamic method resolution (Phân giải method động)** | Cho phép thay đổi hành vi lúc runtime, hỗ trợ hệ thống phức tạp. |
| **`extends` keyword** | Từ khóa khai báo class kế thừa từ superclass, cho phép tái dùng và mở rộng code. |
| **Hierarchical classification (Phân loại phân cấp)** | Tổ chức class bằng cách cho subclass kế thừa từ superclass chung, thêm attribute riêng. |
| **Hierarchical inheritance (Kế thừa phân cấp)** | Nhiều subclass cùng kế thừa từ một superclass chung → dùng chung functionality hiệu quả. |
| **Inheritance (Kế thừa)** | Class con (child) kế thừa property/method từ class cha (parent). |
| **Inner class (Class bên trong)** | Class định nghĩa bên trong class khác trong Java; giúp tổ chức code tốt hơn. |
| **Interface** | Reference type định nghĩa contract cho class tuân theo. Chứa được constants, method signature, default method, static method, nested type; **không** có instance field hay constructor. |
| **Main class** | Thể hiện implementation của abstract method và kế thừa behavior concrete từ abstract class. |
| **Method-local inner class** | Định nghĩa bên trong method của outer class; chỉ truy cập được trong method đó. |
| **Method overriding (Ghi đè method)** | Cho phép class con thực hiện tác vụ theo cách riêng → hành vi linh hoạt, động hơn. |
| **Method signature (Chữ ký method)** | Chỉ cho phép khai báo method không có body, tạo blueprint cho class implement. |
| **Multilevel inheritance (Kế thừa nhiều cấp)** | Cho phép subclass kế thừa từ subclass khác (chuỗi kế thừa). |
| **Multiple inheritance (Kế thừa đa)** | Một subclass kế thừa property từ nhiều superclass (trong Java dùng interface). |
| **Non-static inner class** | Truy cập được cả member **static và non-static** của outer class. |
| **Organized code (Code có tổ chức)** | Cấu trúc class thành hệ thống phân cấp → dễ hiểu, dễ mở rộng functionality. |
| **Polymorphism (Đa hình)** | Object dùng chung interface nhưng hành vi khác nhau theo implementation cụ thể. |
| **Runtime polymorphism (Đa hình lúc chạy)** | Subclass cung cấp implementation riêng cho method của superclass; method được chọn lúc runtime theo kiểu object. Còn gọi là **method overriding**. |
| **Single inheritance (Kế thừa đơn)** | Subclass chỉ kế thừa từ **một** superclass → cấu trúc đơn giản. |
| **Static nested class** | Không truy cập trực tiếp member non-static của outer class; liên kết với outer class nhưng **không cần instance outer** để khởi tạo. |
| **Subclass (Lớp con)** | Kế thừa property/method từ superclass. |
| **Superclass (Lớp cha)** | Class có property/method được class khác kế thừa. |
| **Virtual method (Method ảo)** | Method có thể bị override trong subclass, cho phép dynamic method resolution. |
