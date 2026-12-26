# Summary: File Management and Handling Date/Time

> Reading, 2:38 — Module 4: File and Directory Management in Java

Chúc mừng hoàn thành module. Những gì đã nắm được:

## Tổng quan về File Handling & Character Streams
- **File handling** cho phép đọc từ file và ghi vào file, đảm bảo dữ liệu được lưu trữ bền vững (**persistent**) và truy cập lại được sau khi chương trình kết thúc.
- Các lớp **`File`** đại diện cho đường dẫn file hoặc thư mục, cung cấp các phương thức để tạo, xoá và kiểm tra thuộc tính của file.
- **Ghi file**: tạo đối tượng writer, ghi dữ liệu hiệu quả và đóng (`close`) writer để lưu dữ liệu và giải phóng tài nguyên.
- **Đọc file**: xử lý dữ liệu theo từng dòng (line by line) hoặc từng ký tự (character by character).
- Các lớp xử lý file quan trọng trong Java: **`File`**, **`FileReader`**, **`BufferedReader`**, **`FileWriter`**, và **`BufferedWriter`**.

## Byte Streams
- **Byte streams** thiết yếu để xử lý dữ liệu phi văn bản (non-text) hiệu quả, cung cấp các class và method thực hiện I/O trên dữ liệu nhị phân thô (**raw binary data**).
- **`FileInputStream`** dùng để đọc file; **`FileOutputStream`** dùng để ghi file.
- Đặc biệt quan trọng khi làm việc với định dạng nhị phân hoặc khi cần hiệu năng cao với kích thước dữ liệu lớn.
- Khác với **character streams** (xử lý dữ liệu văn bản/text), **byte streams** xử lý trực tiếp dữ liệu nhị phân thô.

## Quy trình đọc/ghi File trong `java.io`
- File handling trong Java dùng các class từ package **`java.io`** để đọc/ghi file, lưu trữ bền vững, chia sẻ file và quản lý cấu hình (configurations).
- Đọc và ghi dữ liệu có quy trình code tương tự nhau:
  1. **Import** các class cần thiết.
  2. **Định nghĩa** các class.
  3. **Triển khai** phương thức `main` để bắt đầu chạy chương trình.
  4. **Thực hiện** tiến trình đọc hoặc ghi.
  5. **Đóng** (`close`) tiến trình đọc hoặc ghi để giải phóng tài nguyên.

## Quản lý thư mục (Directory Management)
- **Directory** là nơi chứa các file và thư mục con khác, giúp tổ chức dữ liệu dễ quản lý và truy cập.
- Quản lý thư mục đúng cách đảm bảo xử lý dữ liệu hiệu quả và giảm thiểu rủi ro lỗi làm gián đoạn ứng dụng.
- Java cung cấp các API như **`java.io.File`** và **`java.nio.file`** để tạo, truy cập, liệt kê và xoá thư mục:
  - **`mkdirs()`**: Tạo thư mục kèm các thư mục cha cần thiết, kiểm tra thư mục đã tồn tại để tránh xung đột.
  - **`list()`**: Lấy tên tất cả file và thư mục con bên trong thư mục chỉ định (cần kiểm tra để không gặp kết quả `null`).
  - **`delete()`**: Xoá thư mục nếu nó tồn tại — lưu ý thư mục **chỉ xoá được khi đang rỗng**.
