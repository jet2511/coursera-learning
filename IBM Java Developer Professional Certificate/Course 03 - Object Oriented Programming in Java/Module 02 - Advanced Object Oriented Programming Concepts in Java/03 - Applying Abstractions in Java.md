# Applying Abstractions in Java

> Video, 6:01 — Module 2: Advanced Object Oriented Programming Concepts in Java

## Mục tiêu sau video
- Giải thích được khái niệm **abstraction (trừu tượng)**.
- Định nghĩa được **interface** và **abstract class**, mô tả sự khác biệt giữa chúng.
- Liệt kê được các lợi ích của abstraction.

## Khái niệm cốt lõi
**Abstraction** đơn giản hóa hệ thống phức tạp bằng cách **ẩn các chi tiết không cần thiết** và chỉ **expose các tính thiết yếu** — người dùng/developer tập trung vào cái gì quan trọng thay vì bị ngợp bởi cơ chế bên trong.

> Ví dụ trực quan: dùng app Android — chỉ cần chạm vào icon là app mở và làm việc; không cần biết nó xử lý cú chạm hay lấy dữ liệu từ cloud thế nào.

Trong Java, abstraction đạt được qua **interface** và **abstract class**:
- **Interface**: chỉ định object *phải thực hiện hành động gì* (what).
- **Abstract class**: có thể cung cấp implementation một phần / chức năng dùng chung (how).

## Interface
Interface là **reference type** định nghĩa một **contract** cho class tuân theo:
- Chứa được: method signature, **default method**, **static method**, nested type, constants.
- **Không** chứa: instance field, constructor.
- Method mặc định là **abstract**, **không có body** → class implement phải tự cài đặt.
- Mọi method mặc định là **`public`**.
- Hỗ trợ **multiple inheritance**: một class có thể `implements` nhiều interface.

```java
interface Animal {
    void sound();
}

class Dog implements Animal {
    @Override
    public void sound() { System.out.println("Dog barks"); }
}

class Cat implements Animal {
    @Override
    public void sound() { System.out.println("Cat meows"); }
}

Animal a = new Dog();
a.sound();   // Dog barks

Animal b = new Cat();
b.sound();   // Cat meows — cùng tên method, hành vi khác nhau (polymorphism)
```

**Use case**: contract thanh toán (`processPayment()` cho `CreditCardPayment`, `PayPalPayment`); xử lý sự kiện trong đồ họa (action cho click nút, event handling nhất quán và modular).

## Abstract class
Abstract class **không thể khởi tạo trực tiếp**:
- Chứa được **abstract method** (subclass bắt buộc implement) và **concrete method** (dùng lại hoặc override được).
- Có thể có **field**.
- Hỗ trợ **single inheritance**: một class chỉ `extends` **một** abstract class.

```java
abstract class Shape {
    abstract void draw();               // subclass bắt buộc implement

    void display() {                    // concrete method — dùng chung
        System.out.println("Displaying shape");
    }
}

class Circle extends Shape {
    @Override
    void draw() { System.out.println("Drawing circle"); }
}

Shape s = new Circle();
s.draw();      // Drawing circle
s.display();   // Displaying shape — kế thừa behavior từ abstract class
```

**Use case**: base chung cho các class liên quan — `Vehicle` với method dùng chung `start()`/`stop()` nhưng ép mỗi xe tự implement `fuelType()`; cung cấp implementation một phần (default behavior) trong khi subclass vẫn tùy biến method cụ thể.

## Interface vs Abstract class

| Tiêu chí | Interface | Abstract class |
|---|---|---|
| Method | Abstract (mặc định), có thể có default/static | Abstract + concrete |
| Field | Chỉ constants | Có field (instance state) |
| Constructor | Không có | Có thể có |
| Kế thừa | **Multiple** — `implements` nhiều interface | **Single** — `extends` một class |
| Mục đích | Định nghĩa **contract**, không áp implementation | **Chia sẻ behavior chung** + default implementation, ép subclass implement method riêng |
| Ví dụ | `Animal { sound() }` | `Shape { draw(); display() }` |

## Lợi ích của abstraction
- **Đơn giản hóa hệ thống**: ẩn chi tiết phức tạp → dễ hiểu, dễ dùng.
- **Code reusability**: abstract class chia sẻ code chung; interface cho phép nhiều class dùng chung method signature.
- **Linh hoạt & dễ bảo trì**: thay đổi implementation không ảnh hưởng người dùng miễn interface không đổi.
- **Hỗ trợ polymorphism**: object được xem như instance của parent type → code linh hoạt, thích ứng tốt hơn.

## Kết luận
Abstraction ẩn chi tiết, expose tính năng thiết yếu. Interface định nghĩa contract (nhiều interface/class implement được); abstract class là base chung (một class, có abstract + concrete method). Lợi ích: đơn giản hóa, tái sử dụng code, tăng linh hoạt/dễ bảo trì và hỗ trợ polymorphism.
