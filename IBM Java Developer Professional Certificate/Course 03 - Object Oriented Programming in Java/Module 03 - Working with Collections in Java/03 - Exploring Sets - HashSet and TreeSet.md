# Exploring Sets: HashSet and TreeSet

> Video, 4:57 — Module 3: Working with Collections in Java

## Mục tiêu sau video
- Mô tả được **HashSet** và **TreeSet**, liệt kê đặc điểm và ứng dụng của chúng.
- So sánh được HashSet và TreeSet, giải thích được tiêu chí chọn loại Set.

## Set trong Java
- **Set** là kiểu collection / cấu trúc dữ liệu lưu **các phần tử duy nhất**, không cho phép trùng.
- Mục đích chính: duy trì một tập hợp các item **không bị lặp**.

## So sánh HashSet và TreeSet

| Tiêu chí | **HashSet** | **TreeSet** |
|---|---|---|
| Cấu trúc lưu trữ | Hash table | Red-black tree (cây đỏ-đen, balanced tree) |
| Thứ tự phần tử | **Không** duy trì thứ tự cụ thể | **Sắp xếp** theo natural ordering hoặc comparator |
| Độ phức tạp | **O(1)** cho `add`, `remove`, `contains` | **O(log n)** cho các thao tác cơ bản |
| Phần tử trùng | Không cho phép | Không cho phép |
| Giá trị `null` | Cho phép **một** phần tử `null` | **Không** cho phép `null` |
| Tốc độ | **Nhanh** — phù hợp khi ưu tiên tốc độ | **Chậm hơn** do duy trì cây cân bằng |
| Chọn khi | Thứ tự **không quan trọng**, cần truy xuất nhanh | Cần dữ liệu **sắp xếp** hoặc truy vấn theo khoảng (range query) |

## Ví dụ code trong video

### HashSet — tên trái cây duy nhất
```java
import java.util.HashSet;

HashSet<String> fruits = new HashSet<>();
fruits.add("Apple");
fruits.add("Banana");
fruits.add("Banana");   // bản trùng bị tự động bỏ qua
System.out.println(fruits); // thứ tự không đảm bảo

if (fruits.contains("Apple")) {
    System.out.println("Apple is in the set");
}
fruits.remove("Cherry");
```

### TreeSet — số nguyên được sắp xếp
```java
import java.util.TreeSet;

TreeSet<Integer> numbers = new TreeSet<>();
numbers.add(3);
numbers.add(1);
numbers.add(3);         // chỉ xuất hiện một lần
System.out.println(numbers); // [1, 3] — tăng dần

if (numbers.contains(5)) {
    System.out.println("5 is in the set");
}
numbers.remove(8);
```

## Trường hợp sử dụng

**HashSet**
- Lưu **user ID** duy nhất trong ứng dụng.
- Theo dõi item duy nhất trong hệ thống tồn kho (inventory).
- Loại bỏ phần tử trùng khỏi một danh sách.
- Kiểm tra nhanh người chơi đã thu thập item chưa (trong game).

**TreeSet**
- Lưu danh sách dữ liệu cần sắp xếp: tên, ngày tháng.
- Truy vấn theo khoảng (range query) hiệu quả.
- Quản lý điểm số / xếp hạng (leaderboard) tự động sắp xếp.
- Sắp xếp điểm của học sinh theo thứ tự tăng dần.

## Tiêu chí chọn Set
- Cần **thứ tự sắp xếp** → `TreeSet` (ví dụ: điểm học sinh, bảng xếp hạng).
- **Không cần thứ tự**, ưu tiên tốc độ → `HashSet` (ví dụ: user ID duy nhất).
- Có thể chấp nhận chậm hơn nhưng **bắt buộc sắp xếp** → `TreeSet`.
- Cả hai đều loại bỏ trùng lặp — dùng cho mọi trường hợp cần loại bỏ duplicate.

## Kết luận
Set lưu phần tử duy nhất, không cho phép trùng. **HashSet** dùng hash table → thao tác O(1), không giữ thứ tự, cho phép một `null`; phù hợp khi ưu tiên tốc độ và không cần sắp xếp. **TreeSet** dùng cây đỏ-đen → thao tác O(log n), giữ phần tử theo thứ tự sắp xếp, không cho phép `null`; phù hợp cho dữ liệu có thứ tự, truy vấn khoảng và bảng xếp hạng.
