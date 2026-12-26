# Final Project: Grocery Shop Console Application

## Tóm tắt đề bài
Xây dựng ứng dụng console bằng Java cho một cửa hàng tạp hóa (Grocery Shop) để tính tổng hóa đơn dựa trên đơn giá, số lượng, quản lý tồn kho và áp dụng giảm giá.

### Danh sách 14 Task
1. **Task 1**: Tạo mảng `String[]` chứa tên các mặt hàng (từ 10 đến 25 món).
2. **Task 2**: Tạo mảng `float[]` chứa đơn giá tương ứng theo cùng chỉ số (index) với mảng mặt hàng.
3. **Task 3**: Import và khởi tạo đối tượng `Scanner` để đọc dữ liệu từ console.
4. **Task 4**: Tạo vòng lặp vô hạn ngoài (`while (true)`), thoát khi người dùng nhập `Exit` (không phân biệt hoa/thường).
5. **Task 5**: Tạo vòng lặp vô hạn trong (`while (true)`) cho việc mua hàng, thoát khi người dùng nhập `Complete` (không phân biệt hoa/thường).
6. **Task 6**: Nhập tên mặt hàng từ người dùng, kiểm tra trong mảng, lấy index và lưu tên mặt hàng.
7. **Task 7**: Lấy đơn giá từ mảng `prices` theo đúng index vừa tìm được.
8. **Task 8**: Nhập số lượng, tính thành tiền từng món (`unitPrice * quantity`) và cộng dồn vào tổng hóa đơn.
9. **Task 9**: In tổng hóa đơn khi người dùng hoàn tất chọn hàng.
10. **Task 10**: Viết phương thức `searchItem` để tìm kiếm mặt hàng trong mảng.
11. **Task 11**: Viết phương thức `calculateAveragePrice` tính giá trung bình của các mặt hàng.
12. **Task 12**: Viết phương thức `filterItemsBelowPrice` lọc các mặt hàng có giá thấp hơn mức chỉ định.
13. **Task 13**: Cập nhật chương trình để áp dụng giảm giá trên tổng hóa đơn theo điều kiện (ví dụ: giảm 10% nếu >= $50, giảm 5% nếu >= $20).
14. **Task 14**: Tạo hệ thống quản lý tồn kho (`stock[]`) để theo dõi số lượng còn lại và trừ kho khi mua.

## Cách biên dịch và chạy
Mở terminal tại thư mục chứa file `GroceryShop.java` và chạy:
```bash
javac GroceryShop.java
java GroceryShop
```
