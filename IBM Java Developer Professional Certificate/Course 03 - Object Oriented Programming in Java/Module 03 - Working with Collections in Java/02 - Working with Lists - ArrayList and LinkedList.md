# Working with Lists: ArrayList and LinkedList

> Video, 3:53 — Module 3: Working with Collections in Java

## Mục tiêu sau video
- Định nghĩa được **List** và mô tả các đặc điểm của nó.
- Nhận biết được đặc điểm và trường hợp sử dụng của **ArrayList** và **LinkedList**.

## List trong Java
- List giống như **một dãy các ô được đánh số**: lưu phần tử **có thứ tự**, **cho phép trùng**, truy cập phần tử **theo vị trí (index)**.
- Trong Java, List gồm hai cài đặt chính: **ArrayList** và **LinkedList**.

| Cài đặt | Cấu trúc lưu trữ | Truy xuất theo index | Thêm / xoá | Kích thước ban đầu | Phù hợp khi |
|---|---|---|---|---|---|
| **ArrayList** | Dynamic array trong **bộ nhớ liên tục**, tự resize | **Nhanh** (truy cập ngẫu nhiên) | **Chậm** (phải resize/dịch chuyển phần tử) | Dung lượng mặc định **10**, tăng dần khi cần | Cần truy cập nhanh, kích thước danh sách **ít thay đổi** |
| **LinkedList** | Doubly linked list — mỗi node liên kết node trước & sau | **Chậm** (phải duyệt tuần tự) | **Nhanh** (không cần dịch chuyển) | Bắt đầu **rỗng** | Cần thêm/xoá **thường xuyên**, cài đặt stack/queue |

## Thao tác cơ bản (giống nhau ở cả hai)

```java
import java.util.ArrayList;
import java.util.LinkedList;

ArrayList<String> list1 = new ArrayList<>();
LinkedList<String> list2 = new LinkedList<>();

list1.add("item");        // thêm phần tử
String value = list1.get(0); // truy xuất theo index
list1.remove(0);          // xoá theo index
System.out.println(list1); // in danh sách
```

> Cả hai đều import từ `java.util`, dùng các method `add()`, `get()`, `remove()`.

## Trường hợp sử dụng

**ArrayList**
- Lưu danh sách mua sắm, danh sách liên lạc.
- Mô phỏng hành vi stack với thêm/xoá động.
- Tạo mảng động tự phát triển theo nhu cầu.

**LinkedList**
- Cài đặt **queue**, thêm/xoá ở cả hai đầu.
- Lưu các trạng thái trước đó cho chức năng **undo**.
- Xử lý hiệu quả các trường hợp thêm/xoá phần tử thường xuyên.

## Kết luận
List lưu phần tử có thứ tự, cho phép trùng và truy cập theo vị trí. **ArrayList** dùng mảng động → truy cập nhanh nhưng thêm/xoá chậm do resize/dịch chuyển; phù hợp khi kích thước ổn định. **LinkedList** dùng danh sách liên kết kép → thêm/xoá nhanh nhưng truy xuất chậm do duyệt tuần tự; phù hợp cho thao tác động và cấu trúc stack/queue. Chọn đúng loại list ảnh hưởng trực tiếp đến hiệu năng chương trình.
