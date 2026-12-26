# Understanding Inheritance in Java

> Video, 5:06 — Module 2: Advanced Object Oriented Programming Concepts in Java

## Mục tiêu sau video
- Giải thích được khái niệm **inheritance (kế thừa)** và liệt kê các loại kế thừa.
- Mô tả được **method overriding (ghi đè phương thức)**.
- Minh họa được các ứng dụng của kế thừa trong Java.

## Khái niệm cốt lõi

| Khái niệm | Định nghĩa | Ghi chú |
|---|---|---|
| **Inheritance** | Class con (child/subclass) kế thừa properties và methods từ class cha (parent/superclass). | Thúc đẩy **code reusability** — không phải viết lại code; cho phép class con tùy biến hành vi của class cha. |
| **Superclass** | Class có properties/methods được class khác kế thừa. | Còn gọi là parent class. |
| **Subclass** | Class kế thừa properties/methods từ superclass. | Dùng từ khóa `extends` để khai báo. |
| **`extends`** | Từ khóa định nghĩa quan hệ kế thừa giữa subclass và superclass. | Ví dụ: `class Dog extends Animal`. |
| **Method overriding** | Subclass cung cấp implementation riêng cho method đã định nghĩa ở superclass. | Làm hành vi linh hoạt, động hơn; gọi qua tham chiếu superclass vẫn chạy implementation của subclass. |

> Ví dụ trực quan: **Smartphone** kế thừa các chức năng cơ bản (gọi, nhắn tin) từ **Phone**, đồng thời bổ sung cảm biến, app, màn hình cảm ứng.

## Cơ chế kế thừa trong Java
- Subclass **kế thừa toàn bộ member `public` và `protected`** (fields + methods) của superclass.
- Subclass **không kế thừa member `private`**.
- Subclass có thể **thêm method/property riêng** để mở rộng chức năng.

```java
class Animal {
    String name;
    void eat() {
        System.out.println(name + " is eating");
    }
    void sound() {
        System.out.println("Animal makes a sound");
    }
}

class Dog extends Animal {
    void bark() {
        System.out.println("Dog is barking");
    }

    @Override
    void sound() {
        System.out.println("Dog barks");
    }
}

// Cách dùng
Dog myDog = new Dog();
myDog.name = "Buddy";
myDog.eat();    // kế thừa từ Animal → Buddy is eating
myDog.bark();   // method riêng của Dog → Dog is barking

Animal a = new Dog();
a.sound();      // overriding → Dog barks (dù khai báo kiểu Animal)
```

## Các loại kế thừa

| Loại | Mô tả | Ví dụ |
|---|---|---|
| **Single (đơn)** | Một class chỉ kế thừa từ **một** superclass, giúp cấu trúc đơn giản. | `Dog extends Animal` |
| **Multilevel (nhiều cấp)** | Subclass lại làm superclass cho subclass khác (chuỗi kế thừa). | `Puppy extends Dog extends Animal` |
| **Hierarchical (phân cấp)** | Nhiều subclass cùng kế thừa từ **một** superclass chung → dùng chung functionality. | `Dog extends Animal`, `Cat extends Animal` |
| **Multiple (đa)** | Một subclass kế thừa từ nhiều superclass — **Java không hỗ trợ trực tiếp** (do ambiguity), nhưng có thể triển khai qua **interface**. | `class X implements A, B` |

## Ứng dụng của kế thừa
- **Code reuse**: dùng lại properties/methods chung, giảm redundancy.
- **Hierarchical classification**: tổ chức class theo hệ thống phân cấp, dễ hiểu và mở rộng.
- **Method overriding**: subclass tự định nghĩa cách thực hiện riêng cho method của cha.
- **Game development**: các nhân vật chia sẻ thuộc tính chung nhưng có kỹ năng riêng.
- **UI components**: button, text box, label cùng kế thừa behavior chung nhưng action riêng.
- **Data models**: đảm bảo tính nhất quán giữa các entity, mỗi entity vẫn có field riêng.

## Kết luận
Kế thừa cho phép subclass kế thừa properties/methods từ superclass; gồm 4 loại: single, multilevel, hierarchical, multiple (dùng interface trong Java). Kế thừa hỗ trợ tái sử dụng code, phân loại phân cấp và ghi đè method, được dùng rộng rãi trong game, UI và data models.
