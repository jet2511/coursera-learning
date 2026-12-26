# Using Inner Classes in Java

> Video, 5:48 — Module 2: Advanced Object Oriented Programming Concepts in Java

## Mục tiêu sau video
- Định nghĩa được **inner class** trong Java và giải thích cách dùng.
- Mô tả được các **loại inner class** khác nhau.

## Khái niệm cốt lõi
**Inner class** là class được định nghĩa **bên trong một class khác** (outer class). Inner class có thể **truy cập trực tiếp các member (biến, method) của outer class**.

Lợi ích: nhóm các class chỉ dùng ở một nơi lại với nhau → code dễ đọc, dễ bảo trì hơn.

```java
class OuterClass {
    int outerVariable = 10;

    class InnerClass {
        void display() {
            System.out.println(outerVariable);   // truy cập trực tiếp
        }
    }
}

// Cách dùng: phải tạo instance outer trước, rồi mới tới inner
OuterClass outer = new OuterClass();
OuterClass.InnerClass inner = outer.new InnerClass();
inner.display();   // 10
```

## Các loại inner class

| Loại | Đặc điểm | Cách tạo instance | Truy cập member outer |
|---|---|---|---|
| **Non-static inner class** (phổ biến nhất) | Không có `static`; gắn với instance của outer. | `outer.new InnerClass()` | Cả **static và non-static** |
| **Static nested class** | Khai báo với `static`; thuộc về **class**, không phải instance. | `new OuterClass.NestedClass()` — **không cần** instance outer | Chỉ **static**; **không** truy cập trực tiếp non-static |
| **Method-local inner class** | Định nghĩa **bên trong method** của outer. | Tạo và dùng ngay trong method đó | Chỉ dùng được **trong method đó** |
| **Anonymous inner class** | **Không có tên**; tạo subclass/implement interface "tại chỗ", thường không dùng lại. | `new InterfaceOrClass() { ... }` | Tùy ngữ cảnh khai báo |

### Static nested class
```java
class OuterClass {
    static int staticVariable = 20;

    static class StaticNestedClass {
        void show() {
            System.out.println(staticVariable);   // chỉ truy cập static
        }
    }
}

OuterClass.StaticNestedClass nested = new OuterClass.StaticNestedClass();
nested.show();   // 20 — không cần new OuterClass()
```

### Method-local inner class
```java
class OuterClass {
    void myMethod() {
        class MethodLocalInner {
            void display() {
                System.out.println("Inside Method Local Inner Class");
            }
        }
        MethodLocalInner local = new MethodLocalInner();
        local.display();
    }
}
```

### Anonymous inner class
```java
interface Greeting {
    void greet();
}

Greeting greeting = new Greeting() {
    @Override
    public void greet() {
        System.out.println("Hello from Anonymous Inner Class!");
    }
};
greeting.greet();   // Hello from Anonymous Inner Class!
```
→ Không cần tạo class riêng để implement `Greeting`; định nghĩa ngay trong `main`.

## Ví dụ tổng hợp — Library & Book
```java
class Library {
    String libraryName;

    Library(String libraryName) {
        this.libraryName = libraryName;
    }

    class Book {
        String title;
        String author;

        Book(String title, String author) {
            this.title = title;
            this.author = author;
        }

        void displayBookInfo() {
            System.out.println("Library: " + libraryName);   // dùng biến outer
            System.out.println("Book Title: " + title);
            System.out.println("Author: " + author);
        }
    }
}

Library lib = new Library("City Library");
Library.Book book = lib.new Book("1984", "George Orwell");
book.displayBookInfo();
// Library: City Library / Book Title: 1984 / Author: George Orwell
```

## Use cases của inner class
- **Encapsulation**: ẩn implementation details của outer class → code sạch, có tổ chức.
- **Logical grouping**: nhóm class chỉ có ý nghĩa trong ngữ cảnh của outer class.
- **Truy cập member outer**: không cần truyền các giá trị đó qua tham số.
- **Event handling (GUI)**: anonymous inner class định nghĩa event listener ngay tại chỗ, không cần class riêng.
- **Cấu trúc dữ liệu phức tạp**: dùng inner class làm node/element cho tree, linked list.

## Kết luận
Inner class là class nằm trong class khác, truy cập trực tiếp member của outer; muốn dùng phải tạo instance outer trước rồi tới instance inner. Bốn loại: non-static (static + non-static), static nested (chỉ static, không cần instance outer), method-local (chỉ trong method), anonymous (không tên, tạo tại chỗ). Dùng để đóng gói, nhóm logic, truy cập outer, xử lý sự kiện và cài đặt cấu trúc dữ liệu.
