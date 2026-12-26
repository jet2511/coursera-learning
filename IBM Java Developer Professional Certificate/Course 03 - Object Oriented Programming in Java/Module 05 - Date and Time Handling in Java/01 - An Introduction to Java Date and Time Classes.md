# An Introduction to Java Date and Time Classes

> Video, 4:02 — Module 5: Date and Time Handling in Java

## Mục tiêu sau video
- Mô tả được **vì sao cần quản lý ngày giờ** trong phát triển phần mềm.
- Xác định được **package** mà Java dùng để xử lý ngày và giờ (`java.time`).
- **So sánh 4 class** phổ biến: `LocalDate`, `LocalTime`, `LocalDateTime`, `ZonedDateTime`.
- **Triển khai** được cả 4 class trên bằng `now()` và `System.out.println`.

## Vì sao cần quản lý ngày/giờ?
Trong phát triển phần mềm, ngày và giờ xuất hiện ở hầu hết mọi loại ứng dụng:
- Ứng dụng lịch (calendar), ghi log sự kiện (logging events), hoặc đơn giản là hiển thị ngày/giờ hiện tại.
- Vì vậy cần nắm cách làm việc với ngày và giờ trong Java.

Java dùng package **`java.time`** — cách tiếp cận hiện đại để xử lý ngày và giờ.

## So sánh 4 class trong `java.time`

| Class | Thông tin lấy được | Múi giờ (Timezone) | Trường hợp sử dụng |
|---|---|---|---|
| **`LocalDate`** | Ngày theo định dạng **năm – tháng – ngày** | Không | Ngày sinh (chỉ cần ngày/tháng/năm) |
| **`LocalTime`** | Giờ theo định dạng **giờ – phút – giây** | Không | Đặt báo thức, tính giờ cuộc đua |
| **`LocalDateTime`** | Cả **ngày và giờ** | Không | Lịch hẹn họp địa phương (local meetings) |
| **`ZonedDateTime`** | **Ngày, giờ và múi giờ** | Có | Lịch chuyến bay, họp qua nhiều múi giờ |

## Cách triển khai (cấu trúc chung)
1. **Import** class cần dùng từ package `java.time`.
2. Gọi phương thức **`now()`** của class để lấy ngày/giờ hiện tại từ đồng hồ hệ thống (múi giờ mặc định).
3. Dùng **`System.out.println`** (video có nhắc `System.out.print` cho `LocalDate`) để in nhãn cùng với ngày, giờ, múi giờ hoặc cả ba.

### `LocalDate`
```java
import java.time.LocalDate;

LocalDate today = LocalDate.now();
System.out.println("Today's Date: " + today);
```
- `LocalDate.now()` lấy ngày hiện tại từ system clock theo múi giờ mặc định; kết quả dạng năm-tháng-ngày (`yyyy-MM-dd`).

### `LocalTime`
```java
import java.time.LocalTime;

LocalTime time = LocalTime.now();
System.out.println("Current Time: " + time);
```
- Lấy giờ hiện tại (giờ, phút, giây, nanosecond), không kèm múi giờ.

### `LocalDateTime`
```java
import java.time.LocalDateTime;

LocalDateTime dateTime = LocalDateTime.now();
System.out.println("Current Date and Time: " + dateTime);
```
- `LocalDateTime.now()` lấy cả ngày và giờ của hệ thống; hiển thị theo giờ, phút, giây và nanosecond.

### `ZonedDateTime`
```java
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

ZonedDateTime zonedDateTime = ZonedDateTime.now();
System.out.println("Current Date, Time and Zone: "
        + zonedDateTime.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss z")));
```
- `ZonedDateTime.now()` lấy ngày, giờ hiện tại **và múi giờ của hệ thống**.
- Có thể định dạng đầu ra theo mẫu `yyyy-MM-dd HH:mm:ss` kèm tên múi giờ.

## Tóm tắt (Recap)
- `java.time` cung cấp nhiều class/method để xử lý ngày và giờ.
- Dùng **`now()`** để gọi lấy giá trị hiện tại từ lớp ngày/giờ tương ứng.
- Dùng **`System.out.println`** + nhãn mô tả để hiển thị ngày, giờ, múi giờ hoặc kết hợp cả ba.
- `LocalDate`: ngày (năm/tháng/ngày), không có giờ và múi giờ.
- `LocalTime`: giờ trong ngày, không có múi giờ.
- `LocalDateTime`: ngày + giờ, không có múi giờ.
- `ZonedDateTime`: ngày + giờ + múi giờ.
