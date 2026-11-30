# Introduction to Operators in Java

Tài liệu tóm tắt nội dung bài học về các toán tử cơ bản trong Java (Arithmetic, Relational, Logical Operators).

---

## 1. Khái niệm Operators (Toán tử)

- **Định nghĩa:** Toán tử là các ký hiệu đặc biệt dùng để thực hiện các thao tác (phép toán) trên biến (variables), hằng số (constants) và biểu thức (expressions).
- **Mục đích:** Yêu cầu trình biên dịch Java thực thi các thao tác tính toán số học hoặc xử lý logic cụ thể để trả về kết quả mong đợi.
- **Ví dụ:**
  ```java
  int a = 10;
  int b = 5;
  int sum = a + b; // '+' là toán tử số học thực hiện phép cộng -> sum = 15
  ```

---

## 2. Các nhóm toán tử cơ bản

### 2.1. Arithmetic Operators (Toán tử số học)
Dùng để thực hiện các phép toán số học nền tảng giữa các toán hạng:

| Toán tử | Tên gọi | Chức năng | Ví dụ (`a = 10`, `b = 5`) | Kết quả |
| :--- | :--- | :--- | :--- | :--- |
| `+` | Addition | Cộng hai giá trị | `a + b` | `15` |
| `-` | Subtraction | Trừ giá trị thứ hai khỏi giá trị thứ nhất | `a - b` | `5` |
| `*` | Multiplication | Nhân hai giá trị | `a * b` | `50` |
| `/` | Division | Chia lấy phần nguyên (nếu 2 toán hạng là số nguyên) | `a / b` | `2` |
| `%` | Modulus | Chia lấy phần dư (remainder) | `a % b` | `0` |

---

### 2.2. Relational Operators (Toán tử so sánh / quan hệ)
Dùng để so sánh hai giá trị, luôn trả về kết quả kiểu `boolean` (`true` hoặc `false`):

| Toán tử | Ý nghĩa | Điều kiện trả về `true` | Ví dụ (`a = 10`, `b = 5`) | Kết quả |
| :--- | :--- | :--- | :--- | :--- |
| `==` | Equal to | Hai giá trị bằng nhau | `a == b` | `false` |
| `!=` | Not equal to | Hai giá trị khác nhau | `a != b` | `true` |
| `>` | Greater than | Giá trị bên trái lớn hơn bên phải | `a > b` | `true` |
| `<` | Less than | Giá trị bên trái nhỏ hơn bên phải | `a < b` | `false` |
| `>=` | Greater than or equal to | Lớn hơn hoặc bằng | `a >= b` | `true` |
| `<=` | Less than or equal to | Nhỏ hơn hoặc bằng | `a <= b` | `false` |

---

### 2.3. Logical Operators (Toán tử logic)
Dùng để kết hợp hoặc phủ định một hoặc nhiều biểu thức điều kiện `boolean`:

| Toán tử | Tên gọi | Quy tắc đánh giá | Ví dụ (`x = true`, `y = false`) | Kết quả |
| :--- | :--- | :--- | :--- | :--- |
| `&&` | Logical AND | Trả về `true` **chỉ khi cả hai điều kiện đều `true`** | `x && y` | `false` |
| `\|\|` | Logical OR | Trả về `true` **nếu có ít nhất một điều kiện `true`** | `x \|\| y` | `true` |
| `!` | Logical NOT | Đảo ngược giá trị logic (`true` thành `false` và ngược lại) | `!x` | `false` |

---

## 3. Tổng kết nhanh
- **Toán tử số học (`+`, `-`, `*`, `/`, `%`)**: Nền tảng cho mọi phép tính toán dữ liệu số.
- **Toán tử so sánh (`==`, `!=`, `>`, `<`, `>=`, `<=` )**: Dùng để so sánh giá trị trong các câu lệnh rẽ nhánh và điều kiện.
- **Toán tử logic (`&&`, `||`, `!`)**: Dùng kết hợp nhiều mệnh đề điều kiện trong logic nghiệp vụ.
