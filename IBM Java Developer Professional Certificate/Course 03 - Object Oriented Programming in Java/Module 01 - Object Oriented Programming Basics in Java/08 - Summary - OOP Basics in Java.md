# Summary: Object Oriented Programming Basics in Java

> Reading, 1:55 — Module 1: Object Oriented Programming Basics in Java

Chúc mừng hoàn thành module. Những gì đã nắm được:

## OOP cơ bản
- **Object** là instance cụ thể với properties và behaviors riêng.
- **Class** là blueprint định nghĩa properties/methods chung để tạo object.
- **Properties** là attributes của object; **methods** định nghĩa hành động của object.
- **Inheritance**: class mới kế thừa properties/methods từ class hiện có.
- **Encapsulation**: ẩn chi tiết bên trong object, chỉ expose thông tin cần thiết.
- **Polymorphism**: object dùng chung interface nhưng hành vi khác nhau.

## Class, Object & Modifiers
- Class là blueprint tạo object, định nghĩa attributes và methods.
- Object là instance của class, được tạo dựa trên class definition.
- **Access modifiers** kiểm soát visibility/accessibility của class, method, variable:
  - 4 loại: **public, private, protected, default**.
- **Non-access modifiers** bổ sung thông tin, ảnh hưởng hành vi nhưng **không đổi visibility**:
  - 3 loại: **static, final, abstract**.

## Encapsulation & Constructors
- Encapsulation gom data + methods lại → dễ update code mà không ảnh hưởng phần khác, tăng bảo mật.
- **Constructor** là method đặc biệt để khởi tạo object Java.
- Java **tự động tạo default constructor** nếu không có constructor nào được định nghĩa.
- **Parameterized constructor** truyền giá trị lúc tạo object → linh hoạt khi khởi tạo.
- **No-arg constructor** không nhận tham số, tạo object với giá trị mặc định/định trước cho attributes.
- **Best practices**: giữ constructor đơn giản, dùng parameterized constructor để khởi tạo có ý nghĩa, tập trung vào initialization thay vì logic phức tạp.
