# Using Multiple Try Catch

## 1. Cơ chế `try - catch` cơ bản
- Trước khi bắt (catch) một ngoại lệ, code phải ném (throw) một ngoại lệ (một biểu thức có kiểu thuộc `Throwable` hoặc lớp con của nó).
- Khối **`try - catch`** dùng để xử lý các ngoại lệ xảy ra trong quá trình chạy chương trình, giúp ngăn chương trình bị crash đột ngột.
  - **`try`**: Chứa đoạn code có khả năng ném ra ngoại lệ.
  - **`catch`**: Bắt và xử lý ngoại lệ nếu nó xảy ra.

---

## 2. Multiple `try - catch`
- **Khái niệm**: Sử dụng nhiều khối `catch` cho cùng một khối `try` (hoặc dùng nhiều cặp `try-catch` trong code) để xử lý riêng biệt từng loại ngoại lệ khác nhau phát sinh từ cùng một đoạn code.

### Ví dụ minh họa
```java
try {
    int[] arr = {1, 2, 3};
    System.out.println(arr[5]); // Có thể ném ArrayIndexOutOfBoundsException
    int result = 10 / 0;        // Có thể ném ArithmeticException
} catch (ArrayIndexOutOfBoundsException e) {
    System.out.println("Invalid array index!");
} catch (ArithmeticException e) {
    System.out.println("Cannot divide by zero!");
}
```

### Lợi ích của Multiple `try - catch`
- **Clearer Error Handling**: Xử lý từng loại ngoại lệ riêng lẻ, giúp việc debug dễ dàng hơn.
- **Specific Responses**: Hiển thị thông báo lỗi hoặc phản hồi cụ thể tương ứng với từng loại lỗi.
- **Code Organization**: Giữ cho code gọn gàng, dễ đọc và dễ bảo trì.

### Ứng dụng thực tế
- **Kiểm tra dữ liệu nhập (Input Validation)**: Chuyển đổi chuỗi sang số nguyên; nếu không hợp lệ sẽ bắt `NumberFormatException`.
- **Thao tác với File**: Đọc file có thể gặp `FileNotFoundException` (không tìm thấy file) hoặc `IOException` (lỗi trong quá trình đọc/ghi).

---

## 3. Từ khóa `throws`
- **Cú pháp**:
  ```java
  returnType methodName(parameters) throws ExceptionType1, ExceptionType2 {
      // method body
  }
  ```
- **Mục đích**: Khai báo ở chữ ký phương thức để thông báo rằng phương thức này có thể ném ra một hoặc nhiều ngoại lệ. Người gọi (caller) phương thức bắt buộc phải xử lý các ngoại lệ đó bằng `try-catch` hoặc tiếp tục khai báo `throws`.

### Lợi ích của `throws`
- **Separation of Concerns (Tách biệt trách nhiệm)**: Phương thức tập trung vào logic chính mà không cần tự xử lý mọi ngoại lệ bên trong.
- **Rõ ràng cho người gọi**: Giúp người sử dụng phương thức biết trước các lỗi tiềm ẩn để chủ động xử lý.
- **Thiết kế code bền vững**: Khuyến khích lập trình viên lên kế hoạch quản lý ngoại lệ bài bản.

### Ví dụ minh họa
```java
public static void readFile(String fileName) throws IOException {
    FileReader reader = new FileReader(fileName);
    // ...
}

public static void main(String[] args) {
    try {
        readFile("data.txt");
    } catch (IOException e) {
        System.out.println("Error reading file: " + e.getMessage());
    }
}
```
