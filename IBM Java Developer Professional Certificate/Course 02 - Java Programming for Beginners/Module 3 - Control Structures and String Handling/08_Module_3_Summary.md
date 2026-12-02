# Summary: Control Structures and String Handling

## 1. Câu lệnh điều kiện (Conditional Statements)
Điều hướng luồng thực thi của chương trình dựa trên điều kiện:
- **`if` statement**: Thực thi khối lệnh nếu điều kiện đúng (`true`).
- **`if-else` statement**: Cung cấp nhánh xử lý thay thế nếu điều kiện sai (`false`).
- **`switch` statement**: So sánh một biến đơn lẻ với nhiều giá trị khác nhau.
- **Nested conditional statements**: Các câu lệnh điều kiện lồng nhau để xử lý logic phức tạp.

## 2. Vòng lặp (Loops)
Thực thi lặp đi lặp lại một khối lệnh dựa trên điều kiện:
- **`for` loop**: Dùng khi biết trước số lần lặp.
- **`while` loop**: Dùng khi chưa biết trước số lần lặp.
- **`do-while` loop**: Thực thi ít nhất 1 lần trước khi kiểm tra điều kiện.
- **Nested loops**: Vòng lặp lồng nhau, hữu ích cho cấu trúc dữ liệu nhiều chiều (như mảng 2D).
- **`break`**: Kết thúc vòng lặp ngay lập tức.
- **`continue`**: Bỏ qua lần lặp hiện tại và chuyển sang lần lặp tiếp theo.

## 3. Xử lý chuỗi (Strings)
- **String** là chuỗi các ký tự, bao gồm cả khoảng trắng và dấu câu.
- **Tính bất biến (Immutability)**: Mọi thao tác chỉnh sửa chuỗi đều tạo ra một `String` mới.
- **Các phương thức phổ biến**:
  - `length()`: Trả về số lượng ký tự.
  - `charAt()`: Lấy ký tự tại một vị trí index cụ thể.
  - `concat()` hoặc `+`: Nối chuỗi.
  - `equals()`: So sánh nội dung hai chuỗi.
  - `substring()`: Trích xuất một phần của chuỗi.
  - `split()`: Tách chuỗi thành các phần nhỏ hơn.
  - `String.join()`: Ghép các chuỗi lại với ký tự phân cách.

## 4. Packages & Imports
- **Packages**: Tổ chức các class và interface liên quan vào các namespace (khai báo bằng từ khóa `package`).
- **Import**: Đưa class hoặc toàn bộ package vào file hiện tại (dùng từ khóa `import`).
- **Các package phổ biến**: `java.lang`, `java.util`, `java.io`, `java.net`, `java.sql`, `java.time`.

## 5. Functions & Methods
- **Function**: Một khối code độc lập thực hiện một tác vụ cụ thể.
- **Method**: Một function gắn liền với một class (định nghĩa hành vi của đối tượng).
