# An Introduction to Java File Handling

> Video, 5:05 — Module 4: File and Directory Management in Java

## Mục tiêu sau video
- Giải thích được vai trò của **file handling** trong Java.
- Mô tả được quy trình **đọc (read)** và **ghi (write)** dữ liệu vào file.
- So sánh được các class xử lý file trong `java.io`: `File`, `FileReader`, `BufferedReader`, `FileWriter`, `BufferedWriter`.

## Vai trò & Lớp `File` (`java.io`)
- **File handling** dùng các class trong `java.io` để đọc/ghi dữ liệu trên thiết bị lưu trữ, giúp dữ liệu **lưu trữ bền vững (persistent)** sau khi chương trình kết thúc, chia sẻ dữ liệu giữa các chương trình/người dùng và đọc file cấu hình.
- **Lớp `File`**: Đại diện cho đường dẫn (**path**) của file hoặc thư mục, hỗ trợ tạo/xoá và kiểm tra thuộc tính (như kiểm tra tồn tại bằng `if`). Khởi tạo `new File(...)` **không** tự tạo file vật lý và `File` không trực tiếp đọc/ghi nội dung.

## Quy trình Ghi & Đọc file

### Ghi file (`FileWriter` + `BufferedWriter`)
1. Import `BufferedWriter`, `FileWriter`, `IOException` từ `java.io`; dùng `try-catch` xử lý `IOException`.
2. Tạo `FileWriter` (tạo mới nếu chưa có, hoặc **ghi đè** nếu đã tồn tại), bọc bằng `BufferedWriter` để tăng hiệu suất.
3. Ghi bằng `write(...)`, xuống dòng với `newLine()`, rồi gọi `close()` để lưu và giải phóng tài nguyên.

```java
try {
    BufferedWriter writer = new BufferedWriter(new FileWriter("example.txt"));
    writer.write("Hello, Java File Handling!");
    writer.newLine();
    writer.close();
} catch (IOException e) {
    System.out.println("Error: " + e.getMessage());
}
```

### Đọc file (`FileReader` + `BufferedReader`)
1. Import `BufferedReader`, `FileReader`, `IOException`; dùng `try-catch` xử lý `IOException`.
2. Tạo `FileReader`, bọc bằng `BufferedReader` để đọc hiệu quả theo từng dòng hoặc ký tự.
3. Lặp đọc từng dòng cho đến khi hết file (`null`), in ra console và gọi `close()` để giải phóng tài nguyên.

```java
try {
    BufferedReader reader = new BufferedReader(new FileReader("example.txt"));
    String line;
    while ((line = reader.readLine()) != null) {
        System.out.println(line);
    }
    reader.close();
} catch (IOException e) {
    System.out.println("Error: " + e.getMessage());
}
```

## So sánh các lớp xử lý file

| Class | Mục đích & Đặc điểm |
|---|---|
| **`File`** | Quản lý đường dẫn, tạo/xoá và kiểm tra thuộc tính file/thư mục; không đọc/ghi nội dung. |
| **`FileReader`** | Đọc character stream từ các file văn bản đơn giản. |
| **`BufferedReader`** | Bọc quanh `FileReader` để tăng hiệu suất đọc theo dòng (tốt cho file lớn). |
| **`FileWriter`** | Ghi văn bản cơ bản (tự tạo mới hoặc ghi đè file). |
| **`BufferedWriter`** | Bọc quanh `FileWriter` để tăng hiệu suất khi ghi lượng dữ liệu lớn. |

## Kết luận
File handling trong `java.io` giúp lưu trữ dữ liệu bền vững ngoài thời gian chạy của ứng dụng: `File` quản lý đường dẫn, `FileReader`/`BufferedReader` dùng để đọc, `FileWriter`/`BufferedWriter` dùng để ghi và cần đóng stream sau khi dùng.
