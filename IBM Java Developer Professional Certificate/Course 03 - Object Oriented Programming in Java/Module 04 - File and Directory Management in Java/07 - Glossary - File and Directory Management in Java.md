# Glossary: File and Directory Management in Java

> Ungraded Plugin, ~3 min — Module 4: File and Directory Management in Java

## Tóm tắt theo nhóm

- **Nền tảng & Cấu trúc chương trình**: `File handling` cho phép đọc/ghi file trên máy tính; `File class` đại diện cho đường dẫn file/thư mục; chương trình bắt đầu từ `Import statement`, `Class definition`, `main() method` và dùng `try block` để xử lý ngoại lệ.
- **Byte Streams (Dữ liệu nhị phân thô)**: `Byte stream` đọc/ghi dữ liệu dạng raw bytes (xử lý được cả text, ảnh, video). Gồm hai lớp trừu tượng cơ sở `InputStream` / `OutputStream`, các lớp đọc/ghi file `FileInputStream` / `FileOutputStream`, và các lớp đệm `BufferedInputStream` / `BufferedOutputStream`.
- **Character Streams (Dữ liệu văn bản)**: `Character stream` xử lý dữ liệu ký tự/văn bản qua `FileReader`, `BufferedReader` (kết hợp `Loop` đọc từng dòng), `FileWriter`, `BufferedWriter`, cùng các phương thức `write() method`, `newLine()`, và `close()`.
- **Quản lý thư mục (`java.io` & `Java NIO`)**: `Directories` tổ chức file/thư mục con theo cấu trúc rõ ràng. Với `java.io.File` có các thao tác `create directory` (`mkdirs()`), `list directory` (`list()`), `delete directory` (`delete()` — chỉ xoá khi thư mục rỗng). Với `Java NIO` có `Paths.get()` và `Files.createDirectories()` hiệu quả hơn.

---

## Bảng thuật ngữ (A–Z)

| Thuật ngữ | Định nghĩa |
|---|---|
| **`BufferedInputStream`** | Class dùng để tạo bộ đệm (buffer) cho luồng dữ liệu đầu vào (input). |
| **`BufferedOutputStream`** | Class dùng để tạo bộ đệm (buffer) cho luồng dữ liệu đầu ra (output). |
| **`BufferedReader`** | Class trong Java đọc văn bản từ character-input stream, tạo bộ đệm ký tự giúp đọc hiệu quả từng ký tự, mảng và dòng. |
| **`BufferedWriter`** | Class giúp cải thiện hiệu suất khi ghi dữ liệu văn bản. |
| **`Byte stream`** | Dùng để đọc và ghi dữ liệu dưới dạng các byte thô (raw bytes); xử lý được mọi loại dữ liệu như văn bản, hình ảnh, video nên rất linh hoạt. |
| **`Character stream`** | Luồng xử lý dữ liệu ký tự hoặc văn bản (text). |
| **`Class definition`** | Định nghĩa class, thể hiện mục đích của chương trình. |
| **`close()`** | Phương thức đóng writer/stream, lưu dữ liệu và giải phóng tài nguyên hệ thống. |
| **`create directory`** | Thao tác cho phép tạo thư mục mới để phân loại file vào các folder riêng biệt, giúp quản lý và truy cập dễ dàng hơn. |
| **`delete directory`** | Thao tác xoá một thư mục nếu nó tồn tại; tuy nhiên thư mục **phải rỗng** trước khi xoá. |
| **`delete()`** | Phương thức trả về `true` nếu xoá thành công; báo thất bại nếu thư mục còn chứa file hoặc không tồn tại. |
| **`Directories`** | Các thư mục (folders) lưu trữ file và thư mục con khác bên trong, giúp tổ chức dữ liệu rõ ràng và dễ sử dụng. |
| **`File class`** | Đại diện cho đường dẫn file hoặc thư mục, cung cấp các phương thức tạo/xoá file hoặc thư mục và kiểm tra thuộc tính của chúng. |
| **`File handling`** | Phần thiết yếu của lập trình cho phép đọc dữ liệu từ file và ghi dữ liệu vào file trên máy tính. |
| **`FileInputStream`** | Class đọc dữ liệu dạng byte từ một file. |
| **`FileOutputStream`** | Class ghi dữ liệu dạng byte ra một file. |
| **`FileReader`** | Class trong Java dùng để đọc dữ liệu từ file dưới dạng các ký tự (characters). |
| **`Files.createDirectories()`** | Phương thức (thuộc Java NIO) tạo thư mục được chỉ định cùng mọi thư mục cha cần thiết nếu chúng chưa tồn tại. |
| **`FileWriter`** | Class xử lý ghi dữ liệu ra file: tự tạo file nếu chưa tồn tại và ghi đè (overwrite) nếu file đã tồn tại. |
| **`Import statement`** | Câu lệnh import (ví dụ import lớp `File` từ package `java.io`) để cho phép thao tác với file. |
| **`InputStream`** | Abstract class đại diện cho luồng byte đầu vào; là superclass của mọi class đọc dữ liệu byte. |
| **`Java new input or output (NIO)`** | Cung cấp cách tiếp cận cải tiến và hiệu quả hơn để xử lý thao tác file và thư mục so với Java IO truyền thống. |
| **`list directory`** | Thao tác xem nội dung của một thư mục chỉ định, lấy tên tất cả file và thư mục con bên trong để kiểm tra và điều hướng nhanh. |
| **`list()`** | Phương thức trả về mảng chuỗi (`String[]`) chứa tên các file và thư mục con. |
| **`Loop`** | Vòng lặp dùng khi đọc file để đọc từng dòng cho đến khi hết dòng và in từng dòng ra console. |
| **`main() method`** | Phương thức đánh dấu điểm bắt đầu thực thi của chương trình Java. |
| **`mkdirs()`** | Phương thức tạo thư mục cùng các thư mục cha còn thiếu (kiểm tra sự tồn tại trước khi tạo). |
| **`newLine()` (`newline()`)** | Phương thức thêm một dòng mới khi ghi văn bản. |
| **`OutputStream`** | Abstract class đại diện cho luồng byte đầu ra; là superclass của mọi class ghi dữ liệu byte. |
| **`Paths.get()`** | Tạo đối tượng `Path` đại diện cho đường dẫn thư mục/file để dùng trong các thao tác đọc, ghi hoặc tạo thư mục. |
| **`try block`** | Khối lệnh dùng để xử lý ngoại lệ (exception handling), đảm bảo các lỗi phát sinh trong quá trình đọc/ghi được bắt lại. |
| **`write() method`** | Phương thức dùng để ghi dữ liệu vào file. |
