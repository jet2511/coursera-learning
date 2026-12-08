# Using Byte Streams in Java

> Video, 4:26 — Module 4: File and Directory Management in Java

## Mục tiêu sau video
- Giải thích được **byte streams** và nhận diện các class chính.
- Mô tả được quy trình đọc và ghi file bằng byte streams.
- So sánh được **byte streams** và **character streams** trong Java.

## Khái niệm & Các lớp chính
- **Byte streams** vận chuyển dữ liệu dưới dạng **raw bytes** (như băng chuyền), xử lý được mọi loại dữ liệu (văn bản, hình ảnh, video...), đặc biệt phù hợp với dữ liệu nhị phân (non-text) và tác vụ đòi hỏi hiệu suất cao.
- **Lớp cơ sở (Abstract superclasses)**: `InputStream` (đọc byte) và `OutputStream` (ghi byte).
- **Lớp con phổ biến**: `FileInputStream` / `FileOutputStream` (đọc/ghi byte trực tiếp với file), `BufferedInputStream` / `BufferedOutputStream` (tạo bộ đệm tăng hiệu suất).

## Đọc, Ghi và Sao chép file bằng Byte Streams
- **Đọc (`FileInputStream`)**: `read()` đọc từng byte một và trả về **`-1`** khi hết file (có thể ép kiểu sang `char` để in ký tự).
- **Ghi (`FileOutputStream`)**: `write()` ghi từng byte hoặc mảng byte vào file.
- **Quản lý tài nguyên**: Luôn đóng stream trong khối **`finally`** để giải phóng tài nguyên ngay cả khi có lỗi.
- **Ứng dụng**: File nhị phân (ảnh, âm thanh, video), lập trình mạng (sockets), **serialization** (chuyển object thành byte) và ứng dụng đa phương tiện.

```java
// Sao chép dữ liệu từ file nguồn sang file đích bằng Byte Streams
FileInputStream fis = null;
FileOutputStream fos = null;
try {
    fis = new FileInputStream("input.bin");
    fos = new FileOutputStream("output.bin");
    int b;
    while ((b = fis.read()) != -1) {
        fos.write(b);
    }
} catch (IOException e) {
    System.out.println("Error: " + e.getMessage());
} finally {
    try {
        if (fis != null) fis.close();
        if (fos != null) fos.close();
    } catch (IOException e) {
        System.out.println("Close error: " + e.getMessage());
    }
}
```

## So sánh Byte Streams và Character Streams

| Tiêu chí | Byte Streams | Character Streams |
|---|---|---|
| **Loại dữ liệu** | Raw binary data (dữ liệu nhị phân thô) | Character data / text (văn bản) |
| **Base classes** | `InputStream`, `OutputStream` | `Reader`, `Writer` |
| **Subclasses phổ biến** | `FileInputStream`, `FileOutputStream` | `FileReader`, `FileWriter` |
| **Encoding** | Không dùng encoding | Có dùng character encoding |
| **Trường hợp sử dụng** | File nhị phân (ảnh, âm thanh, video...) | File văn bản (text files) |

## Kết luận
Byte streams (`InputStream`/`OutputStream`) xử lý dữ liệu nhị phân thô không qua encoding, rất cần thiết cho file đa phương tiện, mạng và serialization; cần đóng stream trong `finally` để quản lý tài nguyên an toàn.
