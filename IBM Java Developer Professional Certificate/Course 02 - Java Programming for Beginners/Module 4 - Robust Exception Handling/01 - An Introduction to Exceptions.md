# An Introduction to Exceptions

## 1. Khái niệm Exception trong Java
- **Exception (Ngoại lệ)** là một sự kiện xảy ra trong quá trình thực thi chương trình, làm gián đoạn luồng chạy bình thường (normal flow) và có thể khiến chương trình hoạt động sai hoặc bị crash.
- **Vai trò**: Giúp xử lý lỗi một cách mềm dẻo (gracefully) thay vì để chương trình dừng đột ngột. Lập trình viên có thể bắt (catch) ngoại lệ để hiển thị thông báo lỗi hoặc khôi phục trạng thái.
- **Nguyên nhân phổ biến**:
  - Dữ liệu nhập từ người dùng không hợp lệ.
  - Lỗi phần cứng / thiết bị, mất kết nối mạng.
  - Truy cập vượt quá giới hạn mảng (out-of-bounds).
  - Tham chiếu `null` (null reference), sai kiểu dữ liệu (type mismatch).
  - Mở file không tồn tại, lỗi cơ sở dữ liệu, lỗi toán học (chia cho 0).

---

## 2. Phân biệt `Error` và `Exception`
| Tiêu chí | `Error` | `Exception` |
| :--- | :--- | :--- |
| **Bản chất** | Các sự cố nghiêm trọng, không thể phục hồi. | Các tình huống bất thường có thể xử lý được. |
| **Nguồn gốc** | Thường liên quan đến môi trường chạy (JVM) và nằm ngoài tầm kiểm soát của lập trình viên. | Thường do logic code, dữ liệu đầu vào hoặc tài nguyên bên ngoài. |
| **Cách xử lý** | **Không nên** cố gắng `catch` để xử lý. | Ứng dụng hợp lý **nên** `catch` và xử lý. |
| **Ví dụ** | Hết bộ nhớ JVM (`OutOfMemoryError`), rò rỉ bộ nhớ, tràn ngăn xếp (`StackOverflowError`), đệ quy vô hạn, thư viện không tương thích. | Chia cho 0, đọc file không tồn tại, truy cập index mảng không hợp lệ. |

---

## 3. Phân loại Exceptions
1. **Checked Exceptions (Ngoại lệ được kiểm tra lúc biên dịch)**
   - Trình biên dịch (compiler) kiểm tra tại thời điểm compile.
   - Bắt buộc phải xử lý bằng khối `try-catch` hoặc khai báo ném ra ở chữ ký phương thức bằng từ khóa `throws`.
   - **Ví dụ**:
     - `IOException`: Lỗi vào/ra (như đọc file không tồn tại).
     - `SQLException`: Lỗi truy cập cơ sở dữ liệu.
     - `ClassNotFoundException`: Không tìm thấy class khi cố gắng load theo tên.

2. **Unchecked Exceptions / Runtime Exceptions (Ngoại lệ không kiểm tra lúc biên dịch)**
   - Không bị compiler kiểm tra lúc biên dịch; thường xuất phát từ lỗi lập trình và có thể phòng tránh bằng cách viết code đúng.
   - **Ví dụ**:
     - `NullPointerException`: Sử dụng tham chiếu đối tượng `null` (gọi method trên đối tượng `null`).
     - `ArrayIndexOutOfBoundsException`: Truy cập mảng với chỉ số âm hoặc `>=` kích thước mảng.
     - `ArithmeticException`: Lỗi toán học bất thường (ví dụ: chia cho `0`).
     - `IllegalArgumentException`: Truyền tham số không hợp lệ vào phương thức.

3. **Custom Exceptions (Ngoại lệ tùy chỉnh)**
   - Tự định nghĩa class ngoại lệ riêng cho các điều kiện lỗi đặc thù của ứng dụng:
     - Kế thừa `Exception` để tạo **Checked Exception**.
     - Kế thừa `RuntimeException` để tạo **Unchecked Exception**.

---

## 4. Cơ chế xử lý Exception (`try` - `catch` - `finally`)
- **`try`**: Chứa đoạn code có khả năng phát sinh ngoại lệ.
- **`catch`**: Bắt và xử lý ngoại lệ nếu xảy ra. Có thể dùng nhiều khối `catch` cho các loại ngoại lệ khác nhau.
- **`finally`**: Chứa đoạn code **luôn luôn được thực thi** bất kể có ngoại lệ xảy ra hay không (thường dùng để dọn dẹp tài nguyên như đóng file, đóng kết nối).

### Ví dụ minh họa
```java
// 1. Xử lý chia cho 0 với try-catch-finally
try {
    int result = numerator / denominator; // denominator == 0 -> ném ArithmeticException
} catch (ArithmeticException e) {
    System.out.println("Error: Cannot divide by zero.");
} finally {
    System.out.println("Cleanup completed.");
}

// 2. Tạo và sử dụng Custom Exception
class MyCustomException extends Exception {
    public MyCustomException(String message) {
        super(message);
    }
}

public class Main {
    public static void main(String[] args) {
        try {
            throw new MyCustomException("Custom error occurred!");
        } catch (MyCustomException e) {
            System.out.println(e.getMessage());
        }
    }
}
```
