# Checked and Runtime Exceptions Compared

## 1. Checked Exceptions
- **Khái niệm**: Là các ngoại lệ được kiểm tra tại thời điểm **biên dịch (compile time)**. Nếu code không xử lý, trình biên dịch sẽ báo lỗi và không thể compile.
- **Đặc điểm**:
  - Bắt buộc phải xử lý bằng `try-catch` hoặc khai báo bằng từ khóa `throws` ở chữ ký phương thức.
  - Đại diện cho các tình huống **có thể phục hồi (recoverable conditions)** từ tác nhân bên ngoài code.
- **Trường hợp sử dụng phổ biến**:
  - Thao tác với File (đọc/ghi file): `FileNotFoundException`, `IOException`.
  - Kết nối Database.
  - Giao tiếp mạng (Network communications): `IOException`.
  - Load class động lúc runtime: `ClassNotFoundException`.
- **Lợi ích**:
  - **Compile-Time Safety**: Giảm nguy cơ ngoại lệ chưa xử lý khi chạy, giúp ứng dụng ổn định hơn.
  - **Recoverable Errors**: Khuyến khích xử lý khéo léo các lỗi có thể lường trước.
  - **Clear API Contracts**: Chữ ký phương thức khai báo rõ các lỗi có thể xảy ra để người dùng API biết cách xử lý.
  - **Promotes Defensive Programming**: Thúc đẩy tư duy phòng ngừa lỗi chủ động.

---

## 2. Runtime Exceptions (Unchecked Exceptions)
- **Khái niệm**: Là các ngoại lệ **không** được kiểm tra lúc biên dịch, chỉ xảy ra trong quá trình **chạy chương trình (runtime)**.
- **Đặc điểm**:
  - Trình biên dịch không bắt buộc phải `try-catch` hay khai báo `throws`.
  - Thường chỉ ra **lỗi lập trình (programming errors)** như sai logic hoặc dùng API không đúng cách, có thể phòng tránh bằng cách sửa code.
- **Trường hợp sử dụng phổ biến**:
  - `ArithmeticException`: Lỗi toán học (như chia cho `0`, tràn số).
  - `NullPointerException`: Truy cập vào đối tượng `null` (chưa được khởi tạo).
  - `ArrayIndexOutOfBoundsException`: Truy cập chỉ số mảng hoặc collection không hợp lệ.
- **Lợi ích**:
  - **Simplicity**: Không cần viết code bắt lỗi bắt buộc khắp nơi, giúp code gọn gàng hơn.
  - **Indication of Programming Errors**: Giúp phát hiện và sửa bug/lỗi logic trong quá trình phát triển.
  - **Performance**: Giảm bớt cấu trúc kiểm tra dư thừa ở các đoạn code đòi hỏi hiệu năng cao.
  - **Control Flow**: Báo hiệu các điều kiện bất thường không nên xảy ra nếu logic đúng mà không làm rối code.

---

## 3. Bảng so sánh nhanh

| Tiêu chí | Checked Exceptions | Runtime Exceptions |
| :--- | :--- | :--- |
| **Thời điểm kiểm tra** | Compile time (lúc biên dịch). | Runtime (lúc chạy chương trình). |
| **Yêu cầu xử lý** | Bắt buộc (`try-catch` hoặc `throws`). | Không bắt buộc. |
| **Nguyên nhân chính** | Sự kiện bên ngoài (file thiếu, mất mạng, DB). | Lỗi lập trình (sai logic, `null`, sai index). |
| **Ví dụ tiêu biểu** | `IOException`, `FileNotFoundException`, `ClassNotFoundException` | `NullPointerException`, `ArithmeticException`, `ArrayIndexOutOfBoundsException` |
