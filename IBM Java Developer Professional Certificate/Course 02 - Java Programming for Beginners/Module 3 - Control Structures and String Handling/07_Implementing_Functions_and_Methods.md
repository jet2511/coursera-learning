# Implementing Functions and Methods

## 1. Khái niệm Function và Method
- **Function (Hàm)**: Là một khối code độc lập thực hiện một tác vụ cụ thể, giúp tổ chức, tái sử dụng và tăng tính dễ đọc cho code (trong Java ít dùng khái niệm function độc lập vì mọi thứ thường nằm trong class).
- **Method (Phương thức)**: Là một function gắn liền với một **class** (hoặc object của class đó). Method định nghĩa hành vi/hành động của đối tượng và có thể truy cập các biến instance (instance variables) cũng như các method khác trong cùng class.

### Cấu trúc cơ bản
Gồm 4 phần chính:
1. **Return type**: Kiểu dữ liệu trả về (`int`, `double`, `String`, hoặc `void` nếu không trả về giá trị).
2. **Name**: Tên của function/method (mô tả mục đích).
3. **Parameters** *(tùy chọn)*: Các tham số đầu vào.
4. **Code block**: Thân hàm chứa logic thực thi và câu lệnh `return` (nếu có kiểu trả về khác `void`).

```java
// Ví dụ Method trong class Calculator
public class Calculator {
    public int multiply(int a, int b) {
        return a * b;
    }
}
```

## 2. Tham số (Parameters) & Giá trị trả về (Return Value)
- **Parameters vs. Arguments**:
  - **Parameter**: Biến được khai báo trong định nghĩa method để xác định kiểu dữ liệu đầu vào (ví dụ: `String name, int age`).
  - **Argument**: Giá trị thực tế được truyền vào khi gọi method (ví dụ: `"Alice", 30`).
- **Return Value**: Kết quả trả về sau khi thực hiện tác vụ thông qua từ khóa `return`.
- **`void` Method**: Method thực thi hành động nhưng không trả về giá trị nào (ví dụ: chỉ in ra màn hình).

## 3. Method Overloading (Nạp chồng phương thức)
- Cho phép định nghĩa **nhiều method cùng tên** trong cùng một class, nhưng **khác nhau về danh sách tham số** (số lượng hoặc kiểu dữ liệu).
- Java sẽ tự động chọn đúng method dựa trên đối số (arguments) được truyền vào lúc gọi.

```java
public class Display {
    public void show(int number) {
        System.out.println(number);
    }

    public void show(String text) {
        System.out.println(text);
    }
}
```

## 4. Phạm vi của định danh (Identifier Scope)
- **Identifier**: Tên đặt cho biến, method, class hoặc thực thể trong Java.
- **Scope**: Phạm vi trong chương trình nơi identifier có thể được truy cập:
  - **Local scope**: Biến khai báo bên trong một method hoặc khối lệnh, chỉ truy cập được trong phạm vi đó.
  - **Class / Instance scope**: Biến khai báo trong class nhưng ngoài các method, có thể truy cập trong toàn bộ class.
  - **Static scope**: Biến `static` thuộc về bản thân class (không phải object riêng lẻ) và có thể truy cập xuyên suốt class.

## 5. Điểm khác biệt cốt lõi giữa Function và Method
| Tiêu chí | Function | Method |
| :--- | :--- | :--- |
| **Tính độc lập** | Độc lập, không gắn với class/object nào | Gắn liền với một class/object |
| **Truy cập dữ liệu** | Chỉ thao tác trên tham số truyền vào | Có thể truy cập instance variables và các method khác của class |
| **Vai trò trong Java** | Ít phổ biến | Cốt lõi trong lập trình hướng đối tượng (OOP) |
