# Using Encapsulation in Java

> Video, 5:18 — Module 1: Object Oriented Programming Basics in Java

## Mục tiêu sau video
- Mô tả được **encapsulation** và vai trò gom dữ liệu + method thành một đơn vị.
- Giải thích được vai trò của **private, public, protected, default** trong kiểm soát truy cập dữ liệu.
- Liệt kê được các ứng dụng của encapsulation trong phát triển phần mềm.

## Encapsulation là gì
Ẩn dụ **máy pha cà phê**: bạn chỉ cần thêm nước, bột cà phê, bấm nút và chờ — không cần biết bên trong đun nóng/xay thế nào. Nước, hạt cà phê, cài đặt là **attributes**; quá trình pha (đun, xay) là **functions**; người dùng chỉ tương tác qua nút bấm.

**Định nghĩa:** Encapsulation là gom **data (attributes)** và **methods (functions)** xử lý data đó vào **một đơn vị/class**, đồng thời hạn chế truy cập trực tiếp vào một số phần dữ liệu — dữ liệu chỉ truy cập được qua method cụ thể.

### Lợi ích
- **Kiểm soát** cách dữ liệu được truy cập/sửa đổi — dùng đúng cách.
- **Linh hoạt**: đổi bên trong class không ảnh hưởng phần khác → dễ update/maintain.
- **Bảo mật**: bảo vệ dữ liệu nhạy cảm, ngăn truy cập trái phép.

## Access Modifiers — cốt lõi của encapsulation
Quyết định visibility của class members (attributes, methods).

| Modifier | Phạm vi truy cập |
|---|---|
| **private** | Chỉ trong chính class — class khác không đọc/sửa trực tiếp được. |
| **public** | Từ mọi class khác (toàn chương trình). |
| **protected** | Trong cùng package + subclass (kể cả khác package) — truy cập có kiểm soát cho class dẫn xuất. |
| **default** (không ghi modifier) | Chỉ trong cùng package. |

## Ví dụ: lớp `Person`
- Dùng **private attributes** (`name`, `age`) để chặn truy cập trực tiếp.
- **Constructor** khởi tạo attributes lúc tạo object.
- **Getter** `getName()`, `getAge()` — cho phép class khác **đọc** giá trị.
- **Setter** `setName()`, `setAge()` — cho phép **sửa có validation** (vd: tuổi không được âm).

Cách dùng ở nơi khác:
1. Tạo object: `Person` với `name = "Alice"`, `age = 30`.
2. Gọi getter để lấy/in giá trị.
3. Gọi setter để thay đổi — input không hợp lệ (age âm) sẽ báo lỗi, ngăn dữ liệu sai.

## Ứng dụng thực tế
| Lĩnh vực | Cách encapsulation giúp ích |
|---|---|
| **Ngân hàng** | Data hiding bảo vệ thông tin nhạy cảm (chi tiết tài khoản), chặn truy cập trái phép. |
| **API development** | Chỉ expose method cần thiết, ẩn độ phức tạp bên trong → interface đơn giản, giảm rủi ro breaking change khi sửa nội bộ. |
| **Quản lý trạng thái** | Object như thermostat tự quản settings nội bộ, người dùng không cần hiểu bên trong (vd: điều hòa). |
| **Khả năng đọc/bảo trì** | Tách chức năng rõ ràng: task phức tạp (quản lý động cơ xe) được ẩn, user chỉ dùng method đơn giản (start engine, change gear). |
| **Public interface rõ ràng** | Object khác tương tác mượt mà: class `Player` và `Inventory` trong game, mỗi bên tự quản data mà không cần biết implementation của nhau. |

## Kết luận
Encapsulation gom data + method lại, cho phép update code dễ dàng mà không ảnh hưởng phần khác, đồng thời tăng bảo mật. Access modifiers — **private, protected, public, default** — kiểm soát visibility/accessibility của class members.
