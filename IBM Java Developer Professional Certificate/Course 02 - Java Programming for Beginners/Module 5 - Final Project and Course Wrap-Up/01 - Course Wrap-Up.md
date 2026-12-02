# Course Wrap-Up: Java Programming for Beginners

Tổng kết các kiến thức cốt lõi đã học xuyên suốt khóa học **Java Programming for Beginners**:

## 1. Hệ sinh thái & Kiến trúc Java
- **Java**: Ngôn ngữ lập trình đa năng dùng cho web app, mobile app và phần mềm doanh nghiệp.
- **JVM (Java Virtual Machine)**: Chuyển đổi Java bytecode thành mã máy (machine code), giúp Java chạy độc lập nền tảng (platform-independent).
- **JRE (Java Runtime Environment)**: Cung cấp môi trường để chạy các ứng dụng Java.
- **JDK (Java Development Kit)**: Bao gồm JRE và các công cụ phát triển, dùng để xây dựng, biên dịch (compile) và chạy ứng dụng Java.
- **Tính năng nổi bật**: Hướng đối tượng (OOP), độc lập nền tảng, định kiểu mạnh (strong typing), quản lý bộ nhớ tự động, đa luồng (multithreading), thư viện chuẩn phong phú, bảo mật tích hợp và tính linh hoạt cao.

## 2. Cú pháp & Thành phần cơ bản
- **Comments**: Ghi chú trong code (không được thực thi), giúp tăng tính rõ ràng, dễ bảo trì và cộng tác.
- **Data Types & Operators**: Kiểu dữ liệu dùng để lưu trữ thông tin cụ thể; toán tử dùng để thực hiện các phép toán học hoặc logic.
- **Arrays**: Tập hợp các phần tử cùng kiểu dữ liệu lưu trữ liên tiếp trong bộ nhớ. Quy trình làm việc gồm: khai báo (declaration) → khởi tạo (initialization) → truy cập phần tử → duyệt bằng vòng lặp.

## 3. Cấu trúc điều khiển, Chuỗi & Tổ chức code
- **Conditional Statements**: Điều hướng chương trình thực thi các hành động khác nhau dựa trên điều kiện.
- **Loops**: Cho phép lặp lại một khối lệnh nhiều lần.
- **Strings**: Chuỗi ký tự (bao gồm cả khoảng trắng và dấu câu).
- **Packages & Imports**: `package` dùng để tổ chức các class và interface liên quan; `import` dùng để truy cập các class từ bên ngoài.
- **Functions & Methods**:
  - **Function**: Khối code độc lập có thể tái sử dụng.
  - **Method**: Hàm gắn liền với một class, có thể truy cập các biến thực thể (instance variables).

## 4. Xử lý ngoại lệ (Exception Handling)
- **Exception**: Sự kiện làm gián đoạn luồng chạy bình thường; giúp xử lý lỗi mềm dẻo mà không làm crash chương trình.
- **`finally` block**: Luôn thực thi bất kể có ngoại lệ xảy ra hay không.
- **Multiple `try-catch`**: Dùng nhiều khối `catch` trong một `try` (hoặc nhiều cặp `try-catch`) để xử lý riêng từng loại lỗi.
- **Checked vs Runtime Exceptions**:
  - *Checked exceptions*: Được kiểm tra tại thời điểm biên dịch (compile time).
  - *Runtime exceptions*: Xảy ra trong lúc chạy (runtime), thường có thể phòng tránh bằng cách sửa code.

## 5. Dự án thực hành cuối khóa
- Áp dụng toàn bộ kiến thức đã học để xây dựng ứng dụng thực tế **Grocery Store Calculator** (máy tính cửa hàng tạp hóa).
