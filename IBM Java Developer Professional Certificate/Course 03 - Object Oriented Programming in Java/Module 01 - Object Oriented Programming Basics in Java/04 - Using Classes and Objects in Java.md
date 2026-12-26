# Using Classes and Objects in Java

> Video, 5:50 — Module 1: Object Oriented Programming Basics in Java

## Mục tiêu sau video
- Định nghĩa được **class** và **object** cùng vai trò của chúng trong OOP.
- Mô tả được **access modifiers** và **non-access modifiers**.

## Class và Object

| Khái niệm | Định nghĩa | Ví dụ trong video |
|---|---|---|
| **Class (Lớp)** | Blueprint/template để tạo object; định nghĩa **attributes (properties)** và **behaviors (methods)** mà object sẽ có. | Thiết kế xe: bánh xe, hệ thống lái, động cơ, ghế → class `Car` với attributes `color`, `model`, `year` và method `displayInfo()` để in chi tiết xe. Từ blueprint có thể tạo nhiều object (hatchback, sedan) — cùng behavior nhưng attributes riêng. |
| **Subclass / Superclass** | Subclass kế thừa properties/methods từ superclass, có thể thêm hoặc sửa features. Dùng từ khóa `extends`. | `Dog extends Animal` và thêm method `bark()`. |
| **Object (Đối tượng)** | Instance của class, được tạo khi cấp phát bộ nhớ theo định nghĩa class; mỗi object có giá trị riêng cho các attributes. | Một chiếc xe cụ thể được đóng từ blueprint `Car`. |

### Các bước tạo và dùng object
1. **Khai báo (declaration)**: `Car myCar` — biến tham chiếu kiểu `Car`.
2. **Khởi tạo (instantiation)**: `new Car()` — tạo object mới của class `Car`.
3. **Gán giá trị (initialization)**: set các attributes `color`, `model`, `year`.
4. **Gọi method**: `myCar.displayInfo()` — in ra chi tiết xe.

## Access Modifiers (4 loại)
Từ khóa kiểm soát **visibility/accessibility** của class, method, variable — hỗ trợ encapsulation.

| Modifier | Phạm vi truy cập | Ví dụ trong video |
|---|---|---|
| **public** | Từ mọi class, mọi package (toàn chương trình). | `public String model` — model có thể đọc/sửa từ bất kỳ class nào. |
| **private** | Chỉ trong chính class khai báo. | `private color` trong `Car` — ẩn color, chỉ `Car` truy cập được. |
| **protected** | Cùng package + subclass (kể cả khác package). | `protected year` — dùng được trong package và subclass ở package khác. |
| **default** (không ghi modifier) | Chỉ trong cùng package. | Không dùng modifier cho `model` nếu chỉ muốn truy cập trong package. |

## Non-Access Modifiers
Bổ sung thông tin/hành vi cho class, method, variable **mà không đổi mức truy cập**.

| Modifier | Ý nghĩa | Ví dụ trong video |
|---|---|---|
| **static** | Thuộc về class, không thuộc instance; truy cập không cần tạo object; biến static được chia sẻ giữa mọi instance. | Đếm tổng số xe đã tạo — dùng chung cho mọi `Car`, hiển thị tổng mà không cần tạo object mới. |
| **final** | Biến không đổi giá trị; method không bị override; class không bị kế thừa (subclass). | `maxSpeed` của xe không đổi, method không override → class `Vehicle` khai báo `final`. |
| **abstract** | Abstract class không thể instantiate, phải được extend; abstract method phải được implement ở subclass. | `abstract class Shape` có abstract method `draw()`; `Circle extends Shape` implement `draw()` in ra `DrawingCircle`. |

## Kết luận
- Class là blueprint định nghĩa attributes/methods; object là instance được tạo từ class definition.
- Access modifiers gồm **public, private, protected, default** — kiểm soát khả năng nhìn/thấy và truy cập.
- Non-access modifiers gồm **static, final, abstract** — bổ sung hành vi, không ảnh hưởng visibility.
