# Working with Strings in Java

## 1. Khái niệm String
- **String** là một chuỗi các ký tự (sequence of characters), bao gồm cả khoảng trắng (spaces) và dấu câu (punctuation).
  - Ví dụ: `"Hello, World!"` là một chuỗi có 13 ký tự.
- **Tính bất biến (Immutability)**: Trong Java, `String` là **immutable** — một khi đã được tạo, nội dung của nó không thể bị thay đổi. Mọi thao tác chỉnh sửa (như nối chuỗi, đổi chữ hoa/thường) đều tạo ra một `String` mới thay vì sửa trực tiếp chuỗi ban đầu.

## 2. Cách tạo String
1. **String Literal** (khuyến nghị): Đặt văn bản trong dấu ngoặc kép `""`.
   ```java
   String greeting = "Hello, World!";
   ```
2. **Sử dụng từ khóa `new`**: Tạo tường minh một đối tượng `String`.
   ```java
   String greeting = new String("Hello, World!");
   ```

## 3. Các thao tác và phương thức phổ biến trên String

| Phương thức / Toán tử | Mô tả | Ví dụ |
| :--- | :--- | :--- |
| `length()` | Trả về tổng số ký tự trong chuỗi (tính cả khoảng trắng). | `"Java Programming".length()` -> `16` *(lưu ý: tính cả khoảng trắng)* |
| `charAt(index)` | Lấy ký tự tại vị trí `index` (bắt đầu từ `0`). | `"Java".charAt(0)` -> `'J'` |
| `+` hoặc `concat()` | Nối chuỗi (Concatenation). | `"Hello " + "World"` hoặc `"Hello ".concat("World")` -> `"Hello World"` |
| `equals(str)` | So sánh nội dung hai chuỗi (có phân biệt chữ hoa/thường - case-sensitive). | `"Hello".equals("Hello")` -> `true`<br>`"Hello".equals("World")` -> `false` |
| `substring(start, end)` | Trích xuất chuỗi con từ vị trí `start` đến `end - 1` (không bao gồm `end`). | `"Java Programming".substring(5, 16)` -> `"Programming"` |
| `split(delimiter)` | Tách chuỗi thành mảng các chuỗi con dựa trên ký tự phân cách. | `"apple,banana,cherry".split(",")` -> `["apple", "banana", "cherry"]` |
| `String.join(delimiter, elements)` | Ghép nhiều chuỗi hoặc mảng chuỗi thành một chuỗi duy nhất với ký tự phân cách. | `String.join(", ", "Red", "Green", "Blue")` -> `"Red, Green, Blue"` |
| `toUpperCase()` | Chuyển toàn bộ ký tự sang chữ in hoa. | `"java".toUpperCase()` -> `"JAVA"` |
| `toLowerCase()` | Chuyển toàn bộ ký tự sang chữ in thường. | `"JAVA".toLowerCase()` -> `"java"` |
| `trim()` | Xóa các khoảng trắng thừa ở đầu và cuối chuỗi. | `"  hello  ".trim()` -> `"hello"` |
| `replace(old, new)` | Thay thế tất cả các ký tự hoặc chuỗi con khớp với `old` thành `new`. | `"Hello".replace('l', 'x')` -> `"Hexxo"` |

## 4. Tóm tắt nhanh
- `String` là chuỗi ký tự bất biến (**immutable**).
- Dùng `equals()` để so sánh nội dung chuỗi thay vì `==`.
- Chỉ số (`index`) trong chuỗi luôn bắt đầu từ `0`.
- Các phương thức xử lý phổ biến: `length()`, `charAt()`, `concat()`, `equals()`, `substring()`, `split()`, `String.join()`, `toUpperCase()`, `toLowerCase()`, `trim()`, `replace()`.
