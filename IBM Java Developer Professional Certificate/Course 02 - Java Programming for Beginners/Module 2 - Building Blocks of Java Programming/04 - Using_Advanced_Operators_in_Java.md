# Using Advanced Operators in Java

Tài liệu tóm tắt nội dung bài học về các toán tử nâng cao trong Java (Assignment, Compound Assignment, Unary, Ternary, Bitwise & Shift Operators).

---

## 1. Giới thiệu Advanced Operators

Bên cạnh các toán tử cơ bản (số học, so sánh, logic), Java hỗ trợ các toán tử nâng cao giúp:
- Viết code ngắn gọn, súc tích hơn (Compound Assignment, Ternary).
- Xử lý trực tiếp trên một toán hạng duy nhất (Unary).
- Thao tác lập trình cấp thấp, tối ưu hiệu năng phần cứng, đồ họa máy tính, mã hóa mật mã (Bitwise & Shift Operators).

---

## 2. Các nhóm toán tử nâng cao

### 2.1. Assignment & Compound Assignment Operators (Toán tử gán & gán phức hợp)
Kết hợp phép toán số học với thao tác gán giá trị trực tiếp để cập nhật biến:

| Toán tử | Cú pháp | Tương đương với | Giải thích / Ví dụ (`a = 10`) | Kết quả `a` |
| :--- | :--- | :--- | :--- | :--- |
| `=` | `a = 10` | `a = 10` | Gán giá trị 10 cho biến `a` | `10` |
| `+=` | `a += 5` | `a = a + 5` | Cộng thêm 5 rồi cập nhật lại `a` | `15` |
| `-=` | `a -= 2` | `a = a - 2` | Trừ đi 2 rồi cập nhật lại `a` | `8` |
| `*=` | `a *= 3` | `a = a * 3` | Nhân với 3 rồi cập nhật lại `a` | `30` |
| `/=` | `a /= 2` | `a = a / 2` | Chia cho 2 rồi cập nhật lại `a` | `5` |
| `%=` | `a %= 4` | `a = a % 4` | Lấy phần dư khi chia cho 4 rồi cập nhật `a` | `2` |

---

### 2.2. Unary Operators (Toán tử một ngôi)
Chỉ tác động lên **duy nhất một toán hạng** (single operand):

| Toán tử | Tên gọi | Chức năng & Ví dụ (`a = 10`) | Kết quả |
| :--- | :--- | :--- | :--- |
| `+` | Unary Plus | Không đổi giá trị, dùng tăng tính tường minh (`+a`) | `10` |
| `-` | Unary Minus | Đảo dấu của giá trị (`-a`) | `-10` |
| `++` | Increment | Tăng giá trị của biến lên 1 (`a++` hoặc `++a`) | `11` |
| `--` | Decrement | Giảm giá trị của biến đi 1 (`a--` hoặc `--a`) | `9` |

---

### 2.3. Ternary Operator (Toán tử ba ngôi - `? :`)
Dạng viết tắt ngắn gọn thay thế cho cấu trúc rẽ nhánh `if-else` đơn giản.

- **Cú pháp:**
  ```java
  condition ? expression1 : expression2;
  ```
  - Nếu `condition` là `true`: Trả về kết quả của `expression1`.
  - Nếu `condition` là `false`: Trả về kết quả của `expression2`.

- **Ví dụ tìm số lớn nhất giữa hai số:**
  ```java
  int a = 10;
  int b = 20;

  // Nếu a > b thì lấy a, ngược lại lấy b
  int max = (a > b) ? a : b; // max = 20
  ```

---

### 2.4. Khái quát Bitwise & Shift Operators (Toán tử mức bit và dịch bit)
- **Bitwise Operators:** Thao tác trực tiếp trên từng bit nhị phân của dữ liệu (`&`, `|`, `^`, `~`).
- **Shift Operators:** Dịch chuyển các bit nhị phân sang trái hoặc phải (`<<`, `>>`, `>>>`).
- **Ứng dụng:** Thường dùng trong lập trình nhúng, đồ họa, nén dữ liệu và mật mã học.

---

## 3. Tổng kết nhanh
- **Gán phức hợp (`+=`, `-=`, `*=`, `/=`, `%=`)**: Tối ưu dòng lệnh khi vừa tính toán vừa gán lại vào cùng một biến.
- **Một ngôi (`++`, `--`, `-`)**: Thao tác tăng/giảm đếm vòng lặp hoặc đảo dấu nhanh.
- **Ba ngôi (`? :`)**: Viết biểu thức điều kiện trả về giá trị gọn gàng chỉ trên 1 dòng code.
