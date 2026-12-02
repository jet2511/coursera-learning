# Summary: Building Blocks of Java Programming

Tài liệu tổng kết toàn bộ kiến thức trọng tâm của **Module 2: Building Blocks of Java Programming**.

---

## 1. Comments (Ghi chú trong Java)
- **Khái niệm:** Là các dòng ghi chú trong mã nguồn, **không được chương trình thực thi**.
- **3 loại Comments:**
  - **Single-line comments** (`// ...`): Ghi chú trên một dòng.
  - **Multiline comments** (`/* ... */`): Ghi chú trên nhiều dòng.
  - **Documentation comments** (`/** ... */`): Dùng để sinh tài liệu API (Javadoc).
- **Lợi ích:** Tăng **tính rõ ràng (Clarity)**, hỗ trợ **bảo trì (Maintenance)** và **cộng tác nhóm (Collaboration)**.

---

## 2. Packages (Gói)
- Dùng để gom nhóm các `class` và `interface` có liên quan lại với nhau, giúp tổ chức mã nguồn khoa học và tránh xung đột tên.

---

## 3. Data Types (Kiểu dữ liệu)
Là các "vùng chứa" (containers) quy định loại thông tin mà biến có thể lưu trữ:
- **Primitive Data Types (Kiểu nguyên thủy):** Có kích thước cố định và giá trị khởi tạo mặc định (`byte`, `short`, `int`, `long`, `float`, `double`, `char`, `boolean`).
- **Reference Data Types (Kiểu tham chiếu):** Sử dụng địa chỉ bộ nhớ để trỏ tới vị trí dữ liệu thực tế và hỗ trợ các cấu trúc dữ liệu phức tạp (`String`, `Array`, `Class`, `Interface`, `Enum`).

---

## 4. Operators (Toán tử)
Chỉ thị cho trình biên dịch Java thực hiện các phép toán số học hoặc xử lý logic:
- **Arithmetic operators:** Thực hiện các phép tính số học cơ bản (`+`, `-`, `*`, `/`, `%`).
- **Relational operators:** So sánh hai giá trị (`==`, `!=`, `>`, `<`, `>=`, `<=`).
- **Logical operators:** Kết hợp các biểu thức Boolean (`&&`, `||`, `!`).
- **Bitwise operators:** Thao tác trực tiếp trên dữ liệu nhị phân (`&`, `|`, `^`, `~`).
- **Shift operators:** Dịch chuyển các bit trong số (`<<`, `>>`, `>>>`).
- **Assignment operators:** Gán và cập nhật giá trị cho biến (`=`, `+=`, `-=`, `*=`, `/=`, `%=`).
- **Unary operators:** Thao tác trên một toán hạng duy nhất (`+`, `-`, `++`, `--`).
- **Ternary operator:** Dạng viết tắt ngắn gọn cho câu lệnh điều kiện `if-else` (`? :`).

---

## 5. Arrays (Mảng)
- **Khái niệm:** Tập hợp các phần tử **cùng kiểu dữ liệu**, lưu trữ trong các vùng nhớ liên tiếp (contiguous memory).
- **Quy trình tạo và sử dụng mảng:**
  1. **Khai báo mảng** (Array declaration).
  2. **Khởi tạo** (Initialization) để cấp phát bộ nhớ.
  3. **Truy xuất phần tử** (Accessing elements) qua chỉ mục (index bắt đầu từ `0`).
  4. **Duyệt mảng bằng vòng lặp** (Iteration using loops: `for`, `for-each`, nested loops cho mảng 2D).

---

## 6. Best Practices trong tổ chức mã nguồn
- Đặt tên biến, class và method **có ý nghĩa, dễ hiểu**.
- Giữ mã nguồn **ngăn nắp, cấu trúc rõ ràng** theo package/module.
- Viết comments **rõ ràng, súc tích**, tập trung vào ngữ cảnh (*Why*) thay vì lặp lại những gì code đã hiển nhiên thể hiện.
- Duy trì **định dạng (formatting) đồng nhất** xuyên suốt toàn bộ codebase (thụt lề, khoảng trắng, dấu ngoặc).
- Nắm vững **luồng thực thi (flow of execution)** từ trên xuống dưới (bắt đầu từ `main()`) để sắp xếp logic hợp lý.
