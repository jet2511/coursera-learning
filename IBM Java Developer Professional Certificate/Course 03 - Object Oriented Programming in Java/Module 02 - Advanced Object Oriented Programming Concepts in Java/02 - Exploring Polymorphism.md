# Exploring Polymorphism

> Video, 5:05 — Module 2: Advanced Object Oriented Programming Concepts in Java

## Mục tiêu sau video
- Mô tả được **polymorphism (đa hình)** và liệt kê các use case.
- Giải thích được **compile-time polymorphism** và **runtime polymorphism**.

## Khái niệm cốt lõi
**Polymorphism** là quá trình cho phép các object dùng chung một interface nhưng thể hiện hành vi khác nhau tùy theo implementation cụ thể. Đây là yếu tố then chốt tạo ra **tính linh hoạt** và **khả năng tái sử dụng** trong OOP.

> Ví dụ trực quan: **vân tay** là một "chìa khóa" duy nhất nhưng tùy ngữ cảnh sử dụng mà nó mở khóa điện thoại, chấm công, hoặc xác thực thanh toán — cùng một interface, nhiều vai trò.

## Hai loại polymorphism

| Loại | Tên khác | Cơ chế | Thời điểm chọn method | Ví dụ |
|---|---|---|---|---|
| **Compile-time** | **Method overloading** | Nhiều method **cùng tên trong cùng class**, khác số lượng hoặc kiểu tham số. | Tại lúc **biên dịch (compile time)**. | `add(int, int)`, `add(int, int, int)`, `add(double, double)` trong `MathOperations`. |
| **Runtime** | **Method overriding** | Subclass cung cấp implementation riêng cho method đã định nghĩa ở superclass. | Tại lúc **chạy (runtime)**, dựa trên **kiểu object thực tế**, không phải kiểu reference. | `Dog`/`Cat` override `sound()` của `Animal`. |

### Compile-time polymorphism — Method overloading
```java
class MathOperations {
    int add(int a, int b) { return a + b; }
    int add(int a, int b, int c) { return a + b + c; }
    double add(double a, double b) { return a + b; }
}

MathOperations ops = new MathOperations();
ops.add(2, 3);       // 5   — 2 int
ops.add(2, 3, 4);    // 9   — 3 int
ops.add(2.5, 3.5);   // 6.0 — 2 double
```
→ Cùng tên `add` nhưng xử lý đúng input tương ứng; method được chọn ngay khi compile.

### Runtime polymorphism — Method overriding
```java
class Animal {
    void sound() { System.out.println("Animal makes a sound"); }
}

class Dog extends Animal {
    @Override
    void sound() { System.out.println("Dog barks"); }
}

class Cat extends Animal {
    @Override
    void sound() { System.out.println("Cat meows"); }
}

Animal myAnimal;
myAnimal = new Dog();
myAnimal.sound();   // Dog barks   — quyết định bởi kiểu object, không phải kiểu reference
myAnimal = new Cat();
myAnimal.sound();   // Cat meows
```

## Virtual method
- **Virtual method** là method có thể bị override trong subclass, cho phép **dynamic method resolution**.
- Theo mặc định, **mọi method không phải `static` trong Java đều là virtual**.
- Nếu subclass override method của superclass, phiên bản của subclass sẽ được thực thi lúc runtime **bất kể kiểu reference**.
- Ví dụ: `Animal myAnimal = new Dog(); myAnimal.sound();` → in `Dog barks` vì `sound()` là virtual và object thực tế là `Dog`.

## Use cases của polymorphism
- **Code reusability**: viết code generic xử lý nhiều kiểu object khác nhau mà không cần biết trước class cụ thể.
- **Decoupling (giảm liên kết)**: tách code *sử dụng interface* khỏi code *implement interface* → hệ thống loosely coupled, dễ maintain.
- **Dynamic method resolution**: hành vi có thể thay đổi lúc runtime, rất giá trị trong hệ thống phức tạp.
- **Framework development**: người dùng implement functionality riêng nhưng vẫn tuân theo cấu trúc của framework.
- **Code maintenance**: thay đổi trong hệ thống phân cấp class hoặc implementation ít phải sửa ở các nơi khác → hệ thống dễ quản lý hơn.

## Kết luận
Polymorphism cho phép object dùng chung interface nhưng hành vi khác nhau. Gồm compile-time polymorphism (overloading — cùng tên, khác tham số, chọn lúc compile) và runtime polymorphism (overriding — subclass tự định nghĩa, chọn lúc runtime theo kiểu object). Nhờ virtual method, Java tự động gọi đúng implementation. Polymorphism được dùng để tái dùng code, giảm coupling, hỗ trợ dynamic resolution, phát triển framework và đơn giản hóa bảo trì.
