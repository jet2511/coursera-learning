# Formatting Dates in Java

> Video, 5:15 — Module 5: Date and Time Handling in Java

## Mục tiêu sau video
- Giải thích được **cách định dạng ngày (format dates)** trong Java.
- Mô tả được các **trường hợp sử dụng** khác nhau của việc định dạng ngày.

## Vì sao cần định dạng ngày?
- Ngày giờ là phần thiết yếu khi làm việc với dữ liệu phụ thuộc thời gian (**time-sensitive data**).
- Định dạng giúp hiển thị ngày theo cách **dễ hiểu, có ý nghĩa** với người dùng và phù hợp với từng khu vực/hệ thống.
- Trước Java 8, Java dùng `java.util.Date` và `java.util.Calendar`; **từ Java 8**, package **`java.time`** cung cấp cách xử lý ngày/giờ toàn diện và linh hoạt hơn.

## Định dạng ngày là gì?
**Formatting dates** = chuyển một đối tượng ngày (**date object**) thành **chuỗi (String)** theo một mẫu (pattern) xác định. Trong Java, dùng class **`DateTimeFormatter`**.

Các mẫu thường gặp:

| Mẫu | Ví dụ kết quả | Diễn giải |
|---|---|---|
| `dd-MM-yyyy` | `15-05-1990` | Ngày – tháng – năm |
| `yyyy-MM-dd` | `1990-05-15` | Năm – tháng – ngày |
| `MM-dd-yyyy` | `05-15-1990` | Tháng – ngày – năm |
| `EEEE, MMM d, yyyy` | `Tuesday, May 15, 1990` | Tên thứ đầy đủ, tên tháng viết tắt, ngày, năm đầy đủ |

> Mỗi định dạng phù hợp với một khu vực hoặc ứng dụng khác nhau.

## Các bước format với `LocalDate`
1. **Import** các class cần thiết từ `java.time` (ví dụ `LocalDate`, `DateTimeFormatter`).
2. **Lấy ngày hiện tại**: `LocalDate.now()`.
3. **Định nghĩa mẫu**: tạo `DateTimeFormatter.ofPattern("...")` với pattern mong muốn.
4. **Format**: gọi phương thức `format(...)` trên đối tượng ngày để nhận chuỗi kết quả.
5. **In ra**: `System.out.println(...)`.

```java
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

LocalDate today = LocalDate.now();
DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
String formattedDate = today.format(formatter);
System.out.println(formattedDate);
```

## Trường hợp sử dụng
- **Giao diện người dùng (UI)**: hiển thị ngày dễ đọc cho người dùng.
- **Cơ sở dữ liệu (Database)**: nhiều DB yêu cầu ngày theo định dạng cụ thể; format đúng giúp lưu trữ chính xác.
- **Ghi log sự kiện (Logging)**: timestamp được định dạng giúp truy vết các hành động trong ứng dụng dễ dàng.

## Ví dụ thực tế: Đăng ký người dùng với ngày sinh
Yêu cầu: nhập tên và ngày sinh từ console, sau đó hiển thị lại ngày sinh ở dạng thân thiện — vừa để lưu trữ, vừa để hiển thị.

Các bước:
1. Nhắc người dùng nhập **tên** và **ngày sinh**.
2. Chuyển chuỗi ngày nhập vào thành **đối tượng `LocalDate`** (`LocalDate.parse(...)`), nhờ đó có thể thao tác/xử lý được dữ liệu ngày.
3. Đổi đối tượng ngày sang **định dạng dễ đọc** với `DateTimeFormatter`.
4. In lời chào kèm ngày sinh đã định dạng, rồi **đóng `Scanner`** để giải phóng tài nguyên.

```java
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

Scanner scanner = new Scanner(System.in);

System.out.print("Enter your name: ");
String name = scanner.nextLine();

System.out.print("Enter your birthdate (yyyy-MM-dd): ");
String birthdateInput = scanner.nextLine();
LocalDate birthdate = LocalDate.parse(birthdateInput);

DateTimeFormatter formatter =
        DateTimeFormatter.ofPattern("EEEE, MMM d, yyyy");
String formattedBirthdate = birthdate.format(formatter);

System.out.println("Hello " + name + ", your birthdate is " + formattedBirthdate);
scanner.close();
```

**Ví dụ chạy:**
- Input: `John Doe`, `1990-05-15`
- Output: `Hello John Doe, your birthdate is Tuesday, May 15th, 1990.`

## So sánh nhanh các class ngày/giờ trong `java.time`

| Class | Dùng khi nào |
|---|---|
| `LocalDate` | Chỉ cần **ngày**, không cần giờ |
| `LocalTime` | Chỉ cần **giờ**, không cần ngày |
| `LocalDateTime` | Cần **cả ngày và giờ** |
| `ZonedDateTime` | Cần **ngày, giờ và múi giờ** (xử lý khác khu vực) |

## Tóm tắt (Recap)
- Định dạng ngày giúp hiển thị ngày có ý nghĩa và dễ hiểu; dùng **`DateTimeFormatter`** để chuyển date object → String theo pattern.
- Package **`java.time`** (`LocalDate`, `LocalTime`, `LocalDateTime`, `ZonedDateTime`) là cách tiếp cận hiện đại thay cho `java.util.Date` / `Calendar`.
- Ứng dụng chính: hiển thị thân thiện trên UI, lưu đúng định dạng vào database, và ghi log sự kiện.
- Chọn class theo nhu cầu: chỉ ngày, chỉ giờ, cả ngày + giờ, hoặc kèm múi giờ.
