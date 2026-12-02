# Exploring Data Types in Java

Tài liệu tóm tắt nội dung bài học về các kiểu dữ liệu (Data Types) trong Java: Primitive Types và Reference Types.

---

## 1. Khái niệm Data Type (Kiểu dữ liệu)

- **Định nghĩa:** Data type đóng vai trò như các "vùng chứa" (containers) được thiết kế để chứa các loại thông tin cụ thể.
- **Ý nghĩa:**
  - Quy định loại dữ liệu mà biến có thể lưu trữ.
  - Xác định kích thước bộ nhớ (size), phạm vi giá trị (range) và các thao tác (operations) hợp lệ trên dữ liệu đó.
- Trong Java, dữ liệu chia làm **2 nhóm chính**:
  1. **Primitive Data Types** (Kiểu dữ liệu nguyên thủy)
  2. **Reference Data Types** (Kiểu dữ liệu tham chiếu)

---

## 2. Primitive Data Types (Kiểu dữ liệu nguyên thủy)

### Đặc điểm:
- Lưu **trực tiếp giá trị thực tế** (stored value) trong stack memory.
- Có **kích thước cố định**, giá trị mặc định cụ thể và **không thể nhận giá trị `null`**.

| Kiểu dữ liệu | Kích thước | Phạm vi giá trị / Độ chính xác | Ví dụ & Trường hợp sử dụng |
| :--- | :--- | :--- | :--- |
| `byte` | 1 byte (8-bit) | -128 đến 127 | `byte age = 25;` (Tiết kiệm bộ nhớ trong mảng lớn) |
| `short` | 2 bytes (16-bit) | -32,768 đến 32,767 | `short temp = -5;` (Số nguyên nhỏ, nhiệt độ) |
| `int` | 4 bytes (32-bit) | -2^31 đến 2^31 - 1 (~2 tỷ) | `int population = 1000000;` (Số nguyên phổ biến nhất) |
| `long` | 8 bytes (64-bit) | -2^63 đến 2^63 - 1 | `long distance = 384400000L;` (Số nguyên rất lớn, có hậu tố `L`) |
| `float` | 4 bytes (32-bit) | Số thực, chính xác tới 6-7 chữ số thập phân | `float price = 19.99F;` (Giá tiền, đồ họa - có hậu tố `F`) |
| `double` | 8 bytes (64-bit) | Số thực, chính xác tới 15 chữ số thập phân | `double pi = 3.141592653589793;` (Số thực mặc định, độ chính xác cao) |
| `char` | 2 bytes (16-bit) | Ký tự đơn Unicode | `char initial = 'A';` (Ký tự đặt trong dấu nháy đơn `''`) |
| `boolean`| 1 bit | `true` hoặc `false` | `boolean loggedIn = true;` (Biểu thức điều kiện, cờ kiểm tra) |

---

## 3. Reference Data Types (Kiểu dữ liệu tham chiếu)

### Đặc điểm:
- Biến **không lưu trực tiếp giá trị** mà lưu **địa chỉ tham chiếu (memory address/pointer)** trỏ tới đối tượng trên Heap memory.
- Cho phép xử lý các cấu trúc dữ liệu phức tạp.
- **Có thể nhận giá trị `null`** khi chưa trỏ đến bất kỳ đối tượng nào.

### Các loại Reference Types phổ biến:
1. **String:**
   - Chuỗi các ký tự, chuỗi văn bản (ví dụ: `"Hello, World!"`).
2. **Array (Mảng):**
   - Tập hợp nhiều phần tử **cùng kiểu dữ liệu**, cố định kích thước, truy xuất qua chỉ mục (zero-based index, bắt đầu từ 0).
   - Ví dụ: `int[] scores = {90, 85, 78, 92};`.
3. **Class & Object:**
   - **Class:** Bản thiết kế (blueprint) định nghĩa thuộc tính (attributes) và phương thức (methods).
   - **Object:** Thể hiện cụ thể (instance) được tạo từ Class.
4. **Interface:**
   - Bản hợp đồng (contract) chỉ khai báo danh sách method mà class phải implement (mặc định không có code triển khai). Giúp code linh hoạt, module hóa và dễ bảo trì.
5. **Enum (Enumeration):**
   - Kiểu đặc biệt đại diện cho một danh sách các hằng số cố định (ví dụ: ngày trong tuần, các trạng thái, màu sắc).

---

## 4. Best Practices khi lựa chọn Data Types

- **Số nguyên thông thường:** Mặc định chọn `int`. Chỉ chọn `long` khi giá trị vượt quá ~2 tỷ, hoặc `byte`/`short` khi cần tối ưu bộ nhớ mảng lớn.
- **Số thực/thập phân:** Mặc định chọn `double` để đảm bảo độ chính xác tính toán.
- **Văn bản / Chuỗi:** Dùng `String`.
- **Trạng thái đúng/sai:** Dùng `boolean`.
- **Tính toán tiền tệ / Tài chính chính xác:** Thận trọng khi làm việc với số thực (`float`/`double`) do sai số làm tròn nhị phân (về sau trong sản phẩm thực tế thường dùng `BigDecimal`).
