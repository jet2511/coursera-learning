# Introduction to the Java Collections Framework

> Video, 9:22 — Module 3: Working with Collections in Java

## Mục tiêu sau video
- Định nghĩa được **collection** và mục đích của nó.
- Giải thích được **Java Collections Framework (JCF)**.
- So sánh được các loại collection chính: **List**, **Set**, **Map**.
- Sử dụng được **ArrayList** và **LinkedList**.
- Sử dụng được **Set** và **Map** collection.

## Các khái niệm cốt lõi

| Khái niệm | Định nghĩa | Đặc điểm chính |
|---|---|---|
| **Collection** | Nhóm các object. Trong Java dùng để lưu trữ, truy xuất, xử lý và truyền dữ liệu dạng tập hợp (aggregate data). | Là nền tảng của JCF. |
| **Java Collections Framework (JCF)** | Tập hợp các **class** và **interface** giúp làm việc với nhóm object theo từng nhu cầu cụ thể. | `Collection` là **root interface** cho mọi loại collection. |
| **List** | Collection **có thứ tự**, **cho phép phần tử trùng**. | Cài đặt phổ biến: `ArrayList`, `LinkedList`. |
| **Set** | Collection **không có thứ tự**, **không cho phép phần tử trùng**. | Cài đặt phổ biến: `HashSet`, `TreeSet`. |
| **Map** | Collection **cặp key-value**, **mỗi key là duy nhất**. | Cài đặt phổ biến: `HashMap`, `TreeMap`. |

## So sánh các cài đặt (implementations)

| Cài đặt | Cấu trúc bên trong | Truy xuất | Thêm/xoá | Khác biệt |
|---|---|---|---|---|
| **ArrayList** | Dynamic array (mảng động) | Truy xuất ngẫu nhiên **nhanh** | Thêm/xoá ở giữa **chậm** | Cho phép truy cập theo index. |
| **LinkedList** | Doubly linked list (danh sách liên kết kép) | Truy xuất theo index **chậm** | Thêm/xoá phần tử **hiệu quả** | Duyệt tuần tự tốt. |
| **HashSet** | Bảng băm | — | — | **Không** duy trì thứ tự, **cho phép** giá trị `null`. |
| **TreeSet** | Cây (sorted) | — | — | **Duy trì thứ tự sắp xếp**, **không cho phép** `null`. |
| **HashMap** | Bảng băm | Nhanh theo key | — | **Cho phép** `null`; dữ liệu **không có thứ tự đảm bảo**. |
| **TreeMap** | Cây (sorted) | — | — | **Cho phép** `null`; **duy trì key theo thứ tự sắp xếp**. |

> Lưu ý: cả `HashMap` và `TreeMap` đều cho phép giá trị `null`; điểm khác biệt nằm ở thứ tự (HashMap không đảm bảo, TreeMap sắp xếp theo key).

## Ví dụ code trong video

### List — ArrayList
```java
List<String> fruits = new ArrayList<>();
fruits.add("Apple");
fruits.add("Banana");
fruits.add("Cherry");
System.out.println("Fruits: " + fruits);
String firstFruit = fruits.get(0);           // "Apple"
System.out.println("First fruit: " + firstFruit);
```

### List — LinkedList
```java
LinkedList<String> animals = new LinkedList<>();
animals.add("Dog");
animals.add("Cat");
animals.add("Elephant");
System.out.println("Animals: " + animals);
```

### Set — HashSet (loại bỏ trùng lặp)
```java
HashSet<String> colors = new HashSet<>();
colors.add("Red");
colors.add("Green");
colors.add("Blue");
colors.add("Red");                            // không tạo bản trùng
System.out.println("Colors: " + colors);
```

### Map — HashMap (truy xuất theo key)
```java
HashMap<String, Integer> ageMap = new HashMap<>();
ageMap.put("Alice", 30);
ageMap.put("Bob", 25);
ageMap.put("Charlie", 35);
System.out.println("Age Map: " + ageMap);
int aliceAge = ageMap.get("Alice");           // 30
System.out.println("Alice's Age: " + aliceAge);
```

## Kết luận
Java collections lưu trữ, truy xuất, xử lý và truyền dữ liệu tập hợp; JCF cung cấp các class/interface để làm việc với nhóm object. **List** có thứ tự và cho phép trùng; **Set** không thứ tự và không trùng; **Map** là cặp key-value với key duy nhất. `ArrayList` truy xuất nhanh nhưng thêm/xoá giữa chậm; `LinkedList` thêm/xoá tốt nhưng truy xuất theo index chậm. `HashSet` không giữ thứ tự và cho phép `null`; `TreeSet` sắp xếp và không cho phép `null`. `HashMap` không đảm bảo thứ tự còn `TreeMap` giữ key theo thứ tự sắp xếp — cả hai đều cho phép `null`.
