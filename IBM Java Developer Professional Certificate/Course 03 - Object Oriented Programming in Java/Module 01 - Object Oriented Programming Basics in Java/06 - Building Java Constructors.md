# Building Java Constructors

> Video, 5:37 — Module 1: Object Oriented Programming Basics in Java

## Mục tiêu sau video
- Mô tả được **constructor** Java và các đặc điểm của nó.
- Liệt kê các **loại constructor**.
- Giải thích quy trình **implement constructor** trong Java.

## Constructor là gì
Ẩn dụ **lắp robot**: mỗi bộ phận phải được đặt đúng chỗ trước khi robot hoạt động — constructor làm điều đó cho object. Constructor là khái niệm nền tảng, đóng vai trò **tạo và khởi tạo object**: tự động thiết lập trạng thái ban đầu bằng cách gán giá trị cho attributes lúc object được tạo.

### Đặc điểm
- **Trùng tên với class** chứa nó.
- **Không có return type** — kể cả `void` cũng không.
- Được **gọi tự động** khi object của class được tạo.
- Có thể **overload** (nhiều constructor trong cùng class với danh sách tham số khác nhau) → linh hoạt khi tạo object.

## 3 loại constructor

| Loại | Định nghĩa | Ví dụ trong video |
|---|---|---|
| **Default constructor** | Do Java **tự động cung cấp** khi class không khai báo constructor nào. Không nhận tham số, gán giá trị mặc định cho attributes. | `Dog`: khi tạo object `name` được gán `"unknown"`. |
| **Parameterized constructor** | Nhận một hoặc nhiều tham số, cho phép truyền giá trị lúc tạo object → khởi tạo cụ thể theo input (thay vì giá trị cố định). | `Dog(String dogName)` — tạo `Dog` với tên `"Buddy"` → `name = "Buddy"`. |
| **No-Arg constructor** | Constructor **không nhận đối số**; tạo object mà không cần giá trị ban đầu, dùng giá trị mặc định/định trước. Java tự cung cấp nếu không có constructor nào; **nếu đã định nghĩa constructor nào đó thì phải tự viết rõ No-Arg nếu cần**. | `Car` có `model`, `year`: No-Arg gán `model = "default model"`, `year = 2020`. `new Car()` gọi tự động, sau đó `display()` in ra giá trị đã khởi tạo. |

## Tại sao dùng constructor
- **Khởi tạo đúng**: object được set attributes mong muốn trước khi dùng.
- **Linh hoạt**: parameterized constructor cho phép tạo object với trạng thái ban đầu khác nhau theo đối số truyền vào.
- **Code rõ ràng**: tách logic khởi tạo khỏi các method khác → dễ đọc, dễ maintain.
- **Overloading**: nhiều constructor với parameter list khác nhau → tạo object theo nhiều cách (vd: `Dog` có 3 constructor, constructor phù hợp được gọi tự động theo số lượng đối số). Cần kiểm tra cẩn thận — overloading quá mức không kiểm soát có thể gây lỗi.

## Best practices
- Giữ constructor **đơn giản**, dễ hiểu, dễ quản lý.
- **Ưu tiên parameterized constructor** để khởi tạo với giá trị có ý nghĩa ngay lúc tạo.
- **Tránh logic/calc phức tạp** trong constructor — tập trung vào việc khởi tạo.

## Kết luận
Constructor là method đặc biệt để khởi tạo object Java. Java tự cung cấp default constructor nếu không có constructor nào được định nghĩa; parameterized constructor truyền giá trị lúc tạo object; no-arg constructor tạo object với giá trị mặc định. Best practice: đơn giản, ưu tiên parameterized, tập trung vào initialization thay vì logic phức tạp.
