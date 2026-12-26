# Working with File Input and Output Streams

> Video, 6:50 — Module 4: File and Directory Management in Java

## Mục tiêu sau video
- Nêu được tầm quan trọng của **Java file handling**.
- Mô tả được cách sử dụng lớp **`File`**.
- Giải thích được quy trình **ghi** và **đọc** dữ liệu với file.

## Tầm quan trọng & Lớp `File` (`java.io`)
- **File handling** (`java.io`) giúp ứng dụng đọc/ghi file để:
  - **Lưu trữ bền vững (Persistence)**: Dữ liệu vẫn tồn tại sau khi đóng chương trình.
  - **Chia sẻ file**: Trao đổi dữ liệu giữa các chương trình và người dùng.
  - **Configuration files**: Lưu cấu hình cho nhiều môi trường (`development`, `testing`, `production`) hoặc dùng chung giữa nhiều chương trình.
- **Lớp `File`**: Đại diện cho đường dẫn file/thư mục, hỗ trợ tạo, xoá và kiểm tra thuộc tính (không trực tiếp đọc/ghi nội dung). Khởi tạo `new File("example.txt")` **không** tạo file trên đĩa; dùng `exists()` để kiểm tra tồn tại.

```java
import java.io.File;

public class FileExample {
    public static void main(String[] args) {
        File myFile = new File("example.txt");
        if (myFile.exists()) {
            System.out.println("File exists");
        } else {
            System.out.println("File does not exist");
        }
    }
}
```

## Ghi dữ liệu vào file (`FileWriter` + `BufferedWriter`)
- Tạo `FileWriter("output.txt")`: tự tạo file nếu chưa tồn tại, hoặc **ghi đè (overwrite)** nếu file đã có.
- Bọc bằng `BufferedWriter` để ghi ký tự, mảng, chuỗi hiệu quả; dùng `write(...)`, `newLine()` và `close()` để lưu dữ liệu.
- Đặt trong `try-catch (IOException e)` để bắt và in thông báo lỗi nếu xảy ra sự cố.

```java
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class WriteToFile {
    public static void main(String[] args) {
        try {
            FileWriter writer = new FileWriter("output.txt");
            BufferedWriter bufferedWriter = new BufferedWriter(writer);
            bufferedWriter.write("Hello, World!");
            bufferedWriter.newLine();
            bufferedWriter.close();
        } catch (IOException e) {
            System.out.print(e.getMessage());
        }
    }
}
```

## Đọc dữ liệu từ file (`FileReader` + `BufferedReader`)
- Tạo `FileReader("output.txt")` và bọc bằng `BufferedReader` để đọc văn bản theo từng dòng hiệu quả.
- Lặp `while ((line = bufferedReader.readLine()) != null)` cho đến khi hết file, sau đó gọi `close()` và xử lý `IOException` bằng `try-catch`.

```java
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class ReadFromFile {
    public static void main(String[] args) {
        try {
            FileReader reader = new FileReader("output.txt");
            BufferedReader bufferedReader = new BufferedReader(reader);
            String line;
            while ((line = bufferedReader.readLine()) != null) {
                System.out.println(line);
            }
            bufferedReader.close();
        } catch (IOException e) {
            System.out.print(e.getMessage());
        }
    }
}
```

## Kết luận
Quy trình đọc và ghi file trong `java.io` tương đồng nhau: import các class cần thiết → định nghĩa class và `main` → thực hiện đọc/ghi trong khối `try-catch (IOException)` → gọi `close()` để lưu và giải phóng tài nguyên.
