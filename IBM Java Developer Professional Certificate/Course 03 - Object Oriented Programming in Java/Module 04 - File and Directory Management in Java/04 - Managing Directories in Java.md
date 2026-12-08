# Managing Directories in Java

> Video, 4:55 — Module 4: File and Directory Management in Java

## Mục tiêu sau video
- Mô tả được các thao tác chính khi quản lý thư mục (**directories**) trong Java và giải thích ứng dụng thực tế.

## Khái niệm & Vai trò
- **Directory** giống như thư mục (folder) chứa các file và thư mục con, giúp tổ chức dữ liệu có cấu trúc, dễ tìm kiếm/truy cập và xử lý khối lượng dữ liệu lớn an toàn, ít lỗi.
- Java hỗ trợ quản lý thư mục qua hai API chính: **`java.io.File`** và **`java.nio.file`**.

## Các thao tác cơ bản với `java.io.File`

| Thao tác | Phương thức | Lưu ý quan trọng |
|---|---|---|
| **Tạo thư mục** | `mkdirs()` | Tạo thư mục cùng các thư mục cha còn thiếu; nên kiểm tra `exists()` trước khi tạo. |
| **Liệt kê nội dung** | `list()` | Trả về `String[]` tên các file và thư mục con; cần kiểm tra `!= null` để tránh `NullPointerException` nếu thư mục không tồn tại hoặc không hợp lệ. |
| **Xoá thư mục** | `delete()` | Thư mục **bắt buộc phải rỗng** trước khi xoá; kiểm tra `exists()` trước và dựa vào giá trị trả về `true`/`false` để biết kết quả. |

## Cải tiến với Java NIO (`java.nio.file`)
- **Java NIO (New Input/Output)** tối ưu hiệu năng hơn `java.io` (nhất là với file lớn hoặc thao tác tần suất cao) và cung cấp cơ chế xử lý lỗi linh hoạt hơn.
- **`Paths.get(...)`**: Tạo đối tượng `Path` đại diện cho đường dẫn thư mục để dùng cho đọc, ghi hoặc tạo thư mục.
- **`Files.createDirectories(path)`**: Tạo thư mục chỉ định cùng các thư mục cha nếu chưa có; ném **`IOException`** khi gặp sự cố (ví dụ: thiếu quyền truy cập) để developer chủ động xử lý.

## Ứng dụng thực tế (Document Management System)
Hệ thống quản lý tài liệu thường tổ chức file theo danh mục (`reports`, `invoices`, `letters`), liệt kê danh sách file/thư mục con bên trong và xoá thư mục trống khi không còn nhu cầu.

```java
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class DirectoryExample {
    public static void main(String[] args) throws IOException {
        // 1. Tạo thư mục với Java NIO
        Path dirPath = Paths.get("documents/reports");
        Files.createDirectories(dirPath);

        // 2. Liệt kê & Xoá thư mục với java.io.File
        File dir = new File("documents/reports");
        String[] contents = dir.list();
        if (contents != null) {
            for (String name : contents) System.out.println(name);
        }
        if (dir.exists() && dir.delete()) {
            System.out.println("Directory deleted.");
        }
    }
}
```

## Kết luận
Quản lý thư mục đúng cách giúp lưu trữ dữ liệu có tổ chức và hạn chế lỗi ứng dụng: `java.io.File` cung cấp `mkdirs()`, `list()`, `delete()` (chỉ xoá được thư mục rỗng), trong khi `java.nio.file` (`Paths.get`, `Files.createDirectories`) mang lại hiệu năng cao và xử lý ngoại lệ `IOException` chặt chẽ hơn.
