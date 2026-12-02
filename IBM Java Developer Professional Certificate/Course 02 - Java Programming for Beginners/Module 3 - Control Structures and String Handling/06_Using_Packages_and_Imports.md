# Using Packages and Imports

## 1. Khái niệm Package
- **Package** trong Java là một **namespace** dùng để tổ chức và nhóm các class và interface có liên quan lại với nhau theo cấu trúc giống như thư mục (folder).
- **Lợi ích của Package**:
  - **Quản lý file hiệu quả**: Giúp dễ dàng tìm kiếm, sử dụng và bảo trì các dự án lớn.
  - **Tránh xung đột tên (Name conflicts)**: Cho phép các class có cùng tên tồn tại ở các package khác nhau.
  - **Kiểm soát quyền truy cập (Access control)**: Cho phép thiết lập một số class là `public` hoặc giới hạn phạm vi truy cập chỉ trong cùng package (package-level visibility).

## 2. Cách tạo Package
- Khai báo bằng từ khóa `package` ở **dòng đầu tiên** của file Java, theo sau là tên package và dấu chấm phẩy `;`.
- **Quy ước đặt tên**: Dùng tên miền đảo ngược (reverse domain name) để đảm bảo tính duy nhất (ví dụ: `com.example`).

```java
package shapes;

public class Circle {
    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    public double area() {
        return Math.PI * radius * radius;
    }
}
```

## 3. Khái niệm và cách dùng Import
- **Import** là câu lệnh cho phép đưa các class hoặc toàn bộ package vào file hiện tại, giúp code sạch và dễ đọc hơn (không cần gõ đầy đủ tên package mỗi lần gọi class).
- **Import một class cụ thể**:
  ```java
  import shapes.Circle;
  ```
- **Import toàn bộ class trong một package** (dùng dấu `*` - wildcard):
  ```java
  import shapes.*;
  ```

## 4. Các Package tích hợp sẵn (Built-in Packages) quan trọng
1. **`java.lang`** *(tự động import mặc định)*: Chứa các class cốt lõi của Java.
   - Ví dụ: `String`, `Math`, `System`.
2. **`java.util`**: Chứa các cấu trúc dữ liệu (collections), thuật toán và tiện ích.
   - Ví dụ: `ArrayList`, `HashMap`, `Date`.
3. **`java.io`**: Hỗ trợ thao tác nhập/xuất dữ liệu (Input/Output), xử lý file và luồng (stream).
   - Ví dụ: `File`, `InputStream`, `OutputStream`, `BufferedReader`.
4. **`java.net`**: Hỗ trợ lập trình mạng và truy cập tài nguyên web.
   - Ví dụ: `Socket`, `URL`.
5. **`java.sql`**: Hỗ trợ kết nối cơ sở dữ liệu và thực thi câu lệnh SQL.
   - Ví dụ: `Connection`, `Statement`.
6. **`java.time`**: API hiện đại để xử lý ngày và giờ.
   - Ví dụ: `LocalDate`, `LocalTime`.

## 5. Best Practices (Thực hành tốt)
- **Với Package**: Đặt tên ngắn gọn, rõ ràng theo chuẩn tên miền đảo ngược; nhóm các class liên quan vào cùng một package.
- **Với Import**:
  - Chỉ import những class thực sự cần dùng thay vì lạm dụng wildcard (`*`).
  - Sắp xếp các lệnh import hợp lý để dễ đọc.
  - Xóa bỏ các lệnh import không sử dụng (unused imports) để giữ code gọn gàng.
