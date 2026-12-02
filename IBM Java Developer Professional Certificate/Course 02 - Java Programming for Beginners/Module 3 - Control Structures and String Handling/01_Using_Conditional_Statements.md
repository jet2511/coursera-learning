# Using Conditional Statements (Câu lệnh điều kiện trong Java)

## 1. Khái niệm & Mục đích
- **Conditional statements** (câu lệnh điều kiện) giúp chương trình đưa ra quyết định và điều hướng luồng thực thi dựa trên các điều kiện cụ thể (`true` hoặc `false`).

## 2. Các loại câu lệnh điều kiện trong Java

### `if`
- Kiểm tra một điều kiện cụ thể. Nếu điều kiện đúng (`true`), khối lệnh bên trong sẽ được thực thi.
```java
int number = 10;
if (number > 5) {
    System.out.println("The number is greater than 5");
}
```

### `if-else`
- Cung cấp hành động thay thế khi điều kiện `if` sai (`false`).
```java
int number = 3;
if (number > 5) {
    System.out.println("The number is greater than 5");
} else {
    System.out.println("The number is not greater than 5");
}
```

### `if - else if - else`
- Kiểm tra nhiều điều kiện tuần tự. Khi một điều kiện đúng, các điều kiện phía sau sẽ được bỏ qua.
```java
int number = 5;
if (number > 5) {
    System.out.println("The number is greater than 5");
} else if (number == 5) {
    System.out.println("The number equals 5");
} else {
    System.out.println("The number is less than 5");
}
```

### `switch`
- Kiểm tra một biến đơn lẻ với nhiều giá trị (`case`) khác nhau, giúp code gọn gàng hơn so với việc viết nhiều `if-else`.
- Nên có nhánh `default` làm phương án dự phòng khi không có `case` nào khớp.
```java
int day = 3;
switch (day) {
    case 1:
        System.out.println("Monday");
        break;
    case 2:
        System.out.println("Tuesday");
        break;
    case 3:
        System.out.println("Wednesday");
        break;
    default:
        System.out.println("Weekend");
}
```

### Nested Conditional Statements (Câu lệnh điều kiện lồng nhau)
- Lồng câu lệnh điều kiện bên trong một câu lệnh điều kiện khác để xử lý các quyết định phức tạp.
```java
int age = 20;
if (age >= 18) {
    System.out.println("You are an adult");
    if (age >= 65) {
        System.out.println("You are a senior citizen");
    }
} else {
    System.out.println("You are a minor");
}
// Output: You are an adult
```

## 3. Tóm tắt nhanh
- `if`: Thực thi nếu điều kiện đúng.
- `if-else`: Xử lý cả trường hợp đúng và sai.
- `else-if`: Kiểm tra nhiều điều kiện nối tiếp.
- `switch`: So khớp một biến với nhiều giá trị; luôn nên có `default`.
- Lồng điều kiện (`nested if`): Giải quyết logic phân nhánh nhiều tầng.
