# Working with Arrays in Java

Tài liệu tóm tắt nội dung bài học về cấu trúc mảng (Arrays) trong Java: Khai báo, khởi tạo, truy xuất, duyệt mảng và mảng đa chiều (2D Array).

---

## 1. Khái niệm Mảng (Array)

- **Định nghĩa:** Mảng là một cấu trúc dữ liệu lưu trữ một tập hợp các phần tử có **cùng kiểu dữ liệu**, được cấp phát trong các **vùng nhớ liên tiếp (contiguous memory locations)**.
- **Đặc điểm:**
  - Kích thước mảng là **cố định** sau khi đã khởi tạo.
  - Có thể chứa kiểu dữ liệu nguyên thủy (`int`, `char`, `boolean`...) hoặc kiểu dữ liệu tham chiếu (các `Object`).
  - Mỗi phần tử được định danh và truy xuất thông qua **chỉ mục (index)** dạng số nguyên, bắt đầu từ `0` (Zero-based indexing).

---

## 2. Khai báo & Khởi tạo Mảng (1D Array)

### 2.1. Cú pháp khai báo
```java
dataType[] arrayName;
// Ví dụ:
int[] numbers;
String[] names;
```

### 2.2. Khởi tạo mảng
1. **Dùng từ khóa `new` (Cấp phát bộ nhớ với kích thước cố định):**
   ```java
   numbers = new int[5]; // Tạo mảng chứa 5 số nguyên (mặc định giá trị là 0)
   
   // Viết gộp khai báo và khởi tạo trên một dòng:
   int[] numbers = new int[5];
   ```

2. **Khởi tạo trực tiếp kèm giá trị (Array Literal):**
   ```java
   int[] numbers = {1, 2, 3, 4, 5};
   ```

---

## 3. Truy xuất & Thao tác trên Mảng

### 3.1. Đọc và ghi phần tử qua Index
```java
int[] numbers = {10, 20, 30, 40, 50};

// Đọc giá trị
int firstElement = numbers[0]; // 10
int lastElement = numbers[4];  // 50

// Thay đổi giá trị phần tử
numbers[2] = 99; // Cập nhật phần tử thứ 3 (index 2) thành 99
```

### 3.2. Lấy độ dài mảng
- Dùng thuộc tính `.length`:
  ```java
  int size = numbers.length; // 5
  ```

---

## 4. Duyệt Mảng (Iterating Arrays)

### 4.1. Vòng lặp `for` truyền thống
Duyệt qua chỉ mục từ `0` đến `length - 1`:
```java
for (int i = 0; i < numbers.length; i++) {
    System.out.println("Element at index " + i + ": " + numbers[i]);
}
```

### 4.2. Vòng lặp `for-each` (Enhanced for loop)
Cú pháp ngắn gọn, trực quan khi chỉ cần đọc từng phần tử:
```java
for (int num : numbers) {
    System.out.println(num);
}
```

---

## 5. Mảng đa chiều (Multidimensional Arrays - 2D Array)

Trong Java, mảng 2 chiều bản chất là "mảng của các mảng" (array of arrays), thường dùng để biểu diễn ma trận hoặc bảng dữ liệu dạng lưới (grid).

### 5.1. Khai báo và khởi tạo
```java
// Khởi tạo ma trận 3x3 kèm giá trị
int[][] matrix = {
    {1, 2, 3}, // Hàng 0 (Row 0)
    {4, 5, 6}, // Hàng 1 (Row 1)
    {7, 8, 9}  // Hàng 2 (Row 2)
};
```

### 5.2. Truy xuất phần tử ma trận
Chỉ định tọa độ `[row][column]`:
```java
int val = matrix[0][1]; // Hàng 0, Cột 1 -> giá trị: 2
```

### 5.3. Duyệt mảng 2 chiều bằng Nested Loops (Vòng lặp lồng nhau)
```java
for (int i = 0; i < matrix.length; i++) {           // Duyệt từng hàng
    for (int j = 0; j < matrix[i].length; j++) {    // Duyệt từng cột trong hàng i
        System.out.print(matrix[i][j] + " ");
    }
    System.out.println(); // Xuống dòng sau khi in xong một hàng
}
```

---

## 6. Tóm tắt nhanh
- **Array:** Tập hợp phần tử cùng kiểu, bộ nhớ liên tiếp, kích thước cố định, index từ `0`.
- **Độ dài mảng:** Truy xuất qua thuộc tính `.length` (không có dấu ngoặc tròn).
- **Duyệt mảng:** Dùng `for` chuẩn (khi cần index) hoặc `for-each` (khi chỉ cần lấy giá trị).
- **Mảng 2D:** Biểu diễn lưới/ma trận qua tọa độ `[hàng][cột]`, duyệt bằng 2 vòng lặp lồng nhau.
