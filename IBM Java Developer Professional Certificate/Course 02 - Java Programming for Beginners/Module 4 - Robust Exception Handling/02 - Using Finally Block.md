# Using Finally Block

## 1. Khái niệm & Đặc điểm của `finally`
- Trong cấu trúc `try - catch - finally`:
  - **`try`**: Chứa đoạn code có thể ném ra ngoại lệ.
  - **`catch`**: Bắt và xử lý ngoại lệ nếu xảy ra.
  - **`finally`**: Chứa đoạn code **luôn luôn được thực thi** sau `try` và `catch`, bất kể có ngoại lệ xảy ra hay không (trừ khi chương trình bị crash hoặc buộc dừng đột ngột).
- **Mục đích chính**: Quản lý và giải phóng tài nguyên (cleanup code) như đóng file, đóng kết nối cơ sở dữ liệu (database connection).

```java
try {
    System.out.println("In try block");
    int result = 10 / 0; // Ném ArithmeticException
} catch (ArithmeticException e) {
    System.out.println("Caught an exception: " + e.getMessage());
} finally {
    System.out.println("Finally block executed");
}
```
*Kết quả:* `In try block` → `Caught an exception: / by zero` → `Finally block executed`.

---

## 2. Cách sử dụng `finally` ĐÚNG (Correct Usage)
- **Đóng file an toàn**: Đọc file trong `try`, xử lý lỗi như `FileNotFoundException` trong `catch`, và luôn đóng file trong `finally` để tránh rò rỉ tài nguyên (resource leaks). Nếu việc đóng file cũng có thể gây lỗi, cần xử lý ngoại lệ bên trong `finally`.
- **Đóng kết nối Database**: Kết nối và thao tác với DB (như MySQL) trong `try`, xử lý lỗi kết nối/sai thông tin đăng nhập trong `catch`, và đảm bảo đóng kết nối trong `finally` để tránh rò rỉ bộ nhớ (memory leaks) hoặc khóa tài nguyên (locking issues).

---

## 3. Các lỗi thường gặp khi dùng `finally` (Incorrect Usage)
1. **Không xử lý ngoại lệ phát sinh bên trong `finally`**:
   - Nếu `finally` ném ra một ngoại lệ mới mà không được xử lý, nó sẽ **ghi đè / che lấp (suppress)** ngoại lệ ban đầu từ `try` hoặc `catch`, gây khó khăn cho việc debug.
2. **Dùng lệnh `return` bên trong `finally`**:
   - Vì `finally` luôn chạy sau `try` và `catch`, một lệnh `return` trong `finally` sẽ **ghi đè (override)** mọi giá trị `return` trước đó trong `try` hoặc `catch`.
   ```java
   // Ví dụ: Luôn trả về 3 bất kể try hay catch chạy
   try {
       return 1;
   } catch (Exception e) {
       return 2;
   } finally {
       return 3; // Ghi đè kết quả trả về thành 3
   }
   ```
3. **Hiểu nhầm rằng `finally` không chạy khi có ngoại lệ**:
   - Người mới học thường nghĩ nếu có ngoại lệ thì `finally` sẽ bị bỏ qua. Thực tế `finally` **luôn chạy** trừ khi chương trình bị crash hoặc bị dừng cưỡng bức.
