# Introduction to Object-Oriented Programming

> Video, 5:03 — Module 1: Object Oriented Programming Basics in Java

## Mục tiêu sau video
- Định nghĩa được **class** và **object** trong lập trình hướng đối tượng.
- Mô tả được **properties** và **methods**.
- Giải thích được **inheritance**, **encapsulation**, **polymorphism**.

## Các khái niệm cốt lõi

| Khái niệm | Định nghĩa | Ví dụ trong video |
|---|---|---|
| **Object (Đối tượng)** | Thực thể cụ thể với đặc điểm riêng và hành động cụ thể. | Chiếc xe thể thao màu đỏ — có màu, tốc độ; có thể lái, bóp còi. |
| **Class (Lớp)** | Bản thiết kế (blueprint/template) để tạo object, định nghĩa đặc điểm và hành động chung. | Lớp `Car` định nghĩa màu, tốc độ, phương thức lái/bóp còi cho mọi xe. |
| **Properties (Thuộc tính)** | Đặc điểm / attributes của object; mỗi object có giá trị riêng. | `color` (đỏ/xanh/đen), `speed` (nhanh/trung bình/chậm), `model` (sedan/SUV/sports car). |
| **Methods (Phương thức)** | Hành động mà object thực hiện. | `drive`, `honk`, `park`. |
| **Inheritance (Kế thừa)** | Tạo class mới dựa trên class cha (giống cây gia phả); subclass kế thừa properties/methods và có thể thêm thuộc tính riêng. | `Car` → `ElectricCar` (thêm `battery life`), `SportsCar` (thêm method `boost` tăng tốc nhanh hơn). |
| **Encapsulation (Đóng gói)** | Gom dữ liệu và method xử lý dữ liệu vào một đơn vị (class), ẩn chi tiết bên trong, chỉ exposing những gì cần thiết ra ngoài. | TV: dùng remote để bật/tắt, đổi kênh, chỉnh volume mà không cần biết bên trong xử lý tín hiệu/hiển thị hình ảnh thế nào. |
| **Polymorphism (Đa hình)** | Object được xem như instance của class cha; cùng một interface/method nhưng hành vi khác nhau theo từng kiểu object. | `fly()`: helicopter dùng cánh quạt cất cánh, rocket dùng động cơ phóng vào vũ trụ. |

## Ví dụ tổng hợp — Online Bookstore
- `Book` (blueprint): properties `title`, `author`, `price`; methods `displayInfo()` (hiện chi tiết), `applyDiscount()` (giảm giá theo %). Object cụ thể: *The Great Gatsby* với title/author/price riêng.
- `Customer`: properties `name`, `email`, `address`; methods tạo tài khoản (`create account`), xử lý đơn hàng (`process book order`).
- **Inheritance**: `Ebook` extends `Book`, thêm property `file format`.
- **Encapsulation**: bảo vệ thông tin nhạy cảm như password bằng property `private` + method truy cập có kiểm soát (getter/setter).
- **Polymorphism**: interface thanh toán `Payment` được implement bởi `CreditPayment` và `PayPal`, khách chọn phương thức thanh toán tùy ý.

## Kết luận
Object là instance cụ thể với properties/behaviors riêng; class là blueprint định nghĩa properties/methods chung. Inheritance cho phép class con kế thừa từ class cha; Encapsulation ẩn chi tiết bên trong; Polymorphism cho phép dùng chung interface nhưng hành vi khác nhau.
