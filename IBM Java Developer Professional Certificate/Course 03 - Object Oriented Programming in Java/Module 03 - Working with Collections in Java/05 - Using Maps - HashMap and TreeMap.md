# Using Maps: HashMap and TreeMap

> Video, 4:34 — Module 3: Working with Collections in Java

## Mục tiêu sau video
- Mô tả được **HashMap** và **TreeMap**.
- Nhận biết được ứng dụng của từng loại.
- So sánh được chúng theo trường hợp sử dụng.

## Map trong Java
- **Map** lưu các cặp **key-value**: nhiều key có thể trỏ đến cùng một value (giống sổ địa chỉ: nhiều biệt danh cùng một số điện thoại).
- Map được phân loại thành **HashMap** và **TreeMap**.

## So sánh HashMap và TreeMap

| Tiêu chí | **HashMap** | **TreeMap** |
|---|---|---|
| Cấu trúc | Hash table (key được hash thành index) | Red-black tree |
| Thứ tự | **Không đảm bảo** thứ tự | Luôn **sắp xếp theo key** (natural ordering hoặc comparator) |
| Độ phức tạp truy xuất | **O(1)** trung bình | **O(log n)** |
| `null key` | Cho phép **một** null key | **Không** cho phép null key |
| `null value` | Cho phép **nhiều** null value | Cho phép null value |
| Bộ nhớ | **Ít hơn** | **Nhiều hơn** |
| Đặc điểm khác | — | **Navigable**: truy cập phần tử theo thứ tự, range query, tìm key nhỏ nhất/lớn nhất |
| Chọn khi | Cần truy xuất nhanh, thứ tự không quan trọng | Cần dữ liệu sắp xếp, range query, priority queue |

## Thao tác cơ bản (giống nhau ở cả hai)

| Thao tác | Method |
|---|---|
| Thêm entry | `put(key, value)` |
| Lấy value | `get(key)` |
| Duyệt key | `keySet()` |
| Kiểm tra key | `containsKey(key)` |
| Xoá entry | `remove(key)` |

## Ví dụ code trong video

### HashMap — đếm tần suất từ
```java
import java.util.HashMap;

HashMap<String, Integer> wordCount = new HashMap<>();
wordCount.put("apple", 1);
wordCount.put("banana", 1);
wordCount.put("apple", wordCount.get("apple") + 1);

for (String key : wordCount.keySet()) {
    System.out.println(key + ": " + wordCount.get(key));
}
if (wordCount.containsKey("apple")) {
    System.out.println("apple count: " + wordCount.get("apple"));
}
wordCount.remove("banana");
```

### TreeMap — bảng xếp hạng (descending)
```java
import java.util.TreeMap;
import java.util.Collections;

TreeMap<Integer, String> leaderboard = new TreeMap<>(Collections.reverseOrder());
leaderboard.put(100, "Alice");
leaderboard.put(250, "Bob");
leaderboard.put(150, "Charlie");

for (Integer score : leaderboard.keySet()) {
    System.out.println(score + ": " + leaderboard.get(score));
}
// 250: Bob → 150: Charlie → 100: Alice
```

## Trường hợp sử dụng

**HashMap**
- Lưu/truy xuất dữ liệu nhanh (quick lookup).
- Đếm số lần xuất hiện — ví dụ tần suất từ trong văn bản lớn.
- Cài đặt dictionary / associative array.
- Xử lý tập dữ liệu lớn cần hiệu năng, không cần thứ tự, cần lưu null value hoặc một null key.

**TreeMap**
- Duyệt danh sách đã sắp xếp, hiển thị thông tin theo thứ tự.
- Cài đặt **priority queue** khi thứ tự quan trọng.
- Truy vấn theo khoảng (range query) và lấy view đã sắp xếp.
- Tìm key nhỏ nhất / lớn nhất; bảng xếp hạng điểm theo thứ tự giảm dần.

## Kết luận
Map lưu cặp key-value. **HashMap** dùng hash table → O(1), không đảm bảo thứ tự, cho phép một null key và nhiều null value, tốn ít bộ nhớ; phù hợp tra cứu nhanh, đếm từ, dictionary. **TreeMap** dùng cây đỏ-đen → O(log n), luôn sắp theo key, không cho phép null key, tốn nhiều bộ nhớ hơn nhưng navigable; phù hợp danh sách có thứ tự, priority queue, range query và bảng xếp hạng.
