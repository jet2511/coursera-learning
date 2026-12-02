# Introduction to Loops in Java (Giới thiệu về Vòng lặp trong Java)

## 1. Khái niệm & Mục đích
- **Loops** (vòng lặp) cho phép thực thi một khối lệnh lặp đi lặp lại dựa trên một điều kiện.
- Giúp xử lý các tác vụ lặp hiệu quả, làm code ngắn gọn, sạch sẽ và dễ quản lý hơn.

## 2. Ba loại vòng lặp chính

### `for` loop
- Dùng khi **biết trước số lần lặp**.
- Gồm 3 phần:
  1. **Initialization**: Khởi tạo biến đếm (`int i = 1`).
  2. **Condition**: Điều kiện tiếp tục lặp (`i <= 5`).
  3. **Increment/Decrement**: Cập nhật biến đếm sau mỗi lần lặp (`i++`).
```java
for (int i = 1; i <= 5; i++) {
    System.out.println(i);
}
```

### `while` loop
- Dùng khi **không biết trước số lần lặp**.
- Kiểm tra điều kiện **trước** khi chạy khối lệnh; lặp cho đến khi điều kiện sai (`false`).
```java
int i = 1;
while (i <= 5) {
    System.out.println(i);
    i++;
}
```

### `do-while` loop
- Tương tự `while`, nhưng **đảm bảo khối lệnh chạy ít nhất 1 lần** vì điều kiện được kiểm tra **sau** khi thực thi.
```java
int i = 1;
do {
    System.out.println(i);
    i++;
} while (i <= 5);
```

## 3. Nested Loops (Vòng lặp lồng nhau)
- Vòng lặp đặt bên trong vòng lặp khác, hữu ích khi làm việc với cấu trúc dữ liệu nhiều chiều (mảng 2 chiều, ma trận, bảng cửu chương...).
```java
for (int i = 1; i <= 10; i++) {
    for (int j = 1; j <= 10; j++) {
        System.out.print((i * j) + "\t");
    }
    System.out.println();
}
```

## 4. Điều khiển luồng vòng lặp: `break` và `continue`

### `break`
- Thoát khỏi vòng lặp **ngay lập tức**, bất kể điều kiện lặp còn đúng hay không.
```java
for (int num : numbers) {
    if (num > 5) {
        System.out.println(num);
        break; // Dừng vòng lặp ngay khi tìm thấy số > 5
    }
}
```

### `continue`
- **Bỏ qua lần lặp hiện tại** và chuyển sang lần lặp tiếp theo.
```java
for (int i = 1; i <= 10; i++) {
    if (i == 5) {
        continue; // Bỏ qua không in số 5
    }
    System.out.println(i);
}
```

## 5. Tóm tắt nhanh
- `for`: Biết trước số lần lặp.
- `while`: Không biết trước số lần lặp; kiểm tra điều kiện trước.
- `do-while`: Chạy ít nhất 1 lần; kiểm tra điều kiện sau.
- `nested loops`: Xử lý dữ liệu nhiều chiều.
- `break`: Thoát vòng lặp sớm.
- `continue`: Bỏ qua bước lặp hiện tại.
