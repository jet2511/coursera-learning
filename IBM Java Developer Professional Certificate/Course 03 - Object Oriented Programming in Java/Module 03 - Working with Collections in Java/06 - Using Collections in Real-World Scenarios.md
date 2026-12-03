# Using Collections in Real-World Scenarios

> Video, 4:05 — Module 3: Working with Collections in Java

## Mục tiêu sau video
- Mô tả được các ứng dụng thực tế của collections.

## Collections trong thực tế
- **Collections** là framework dùng để lưu trữ và thao tác động với nhóm object.
- Gồm các interface như **List**, **Set**, **Map**, cung cấp method thêm, xoá, tìm kiếm, sắp xếp dữ liệu.
- Giống như hệ thống tổ chức tự động cho hàng ngàn tập tin: dữ liệu luôn được sắp xếp và truy xuất nhanh khi tập hợp phát triển.

## Các tình huống sử dụng

| Tình huống | Collection dùng | Lý do |
|---|---|---|
| **Quản lý thư viện** (sách) | `ArrayList` | Tự co giãn, sắp xếp sách động, không cần quản lý kích thước mảng. |
| **E-commerce** (đơn hàng) | `HashMap` | Truy xuất nhanh chi tiết đơn hàng theo `order ID` (key). |
| **Quản lý nhân viên** | `HashSet` | Đảm bảo tên nhân viên **không trùng**, hồ sơ chính xác. |
| **Quản lý công việc** (task) | `LinkedList` | Thêm/xoá task ở cả hai đầu hiệu quả khi thay đổi thường xuyên. |
| **Mạng xã hội** (người theo dõi) | `HashMap` + `HashSet` | Map user → danh sách follower; Set tra cứu nhanh, chặn follower trùng. |

## Chi tiết các ví dụ trong video

**Thư viện — ArrayList**
- `addBook()` thêm sách; `displayBooks()` in tất cả sách đang lưu.

**E-commerce — HashMap**
- Key = `order ID`, value = tên khách hàng.
- `addOrder()` thêm đơn theo ID; `displayOrders()` in toàn bộ đơn kèm ID.

**Nhân sự — HashSet**
- `addEmployee()` thêm tên (tự động chặn trùng); `displayEmployees()` liệt kê nhân viên duy nhất.

**Task management — LinkedList**
- `addTask()` thêm task vào cuối; `completeTask()` lấy và xoá task đầu (mô phỏng hoàn thành); `displayTasks()` liệt kê task hiện tại.

**Mạng xã hội — HashMap<user, HashSet<follower>>**
- `addFollower()` thêm follower cho user; `displayFollowers()` hiển thị follower của user chỉ định.

## Kết luận
Collections lưu và thao tác nhóm object động qua List/Set/Map. Chọn đúng cài đặt theo nhu cầu: `ArrayList` cho danh sách sách co giãn, `HashMap` cho tra cứu đơn hàng theo ID, `HashSet` cho bản ghi không trùng, `LinkedList` cho task thêm/xoá thường xuyên, và kết hợp `HashMap` + `HashSet` cho follower mạng xã hội — giúp dữ liệu có tổ chức và truy xuất nhanh.
