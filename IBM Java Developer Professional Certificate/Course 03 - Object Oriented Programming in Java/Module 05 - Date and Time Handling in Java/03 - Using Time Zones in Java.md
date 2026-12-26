# Using Time Zones in Java

> Video, 4:41 — Module 5: Date and Time Handling in Java

## Mục tiêu sau video
- Mô tả được các **class Java liên quan đến múi giờ** và trường hợp sử dụng của từng class.
- Giải thích được **quy trình chuyển đổi múi giờ** trong một tình huống thực tế.

## Vì sao cần múi giờ?
- **Múi giờ (time zone)** là vùng trên Trái Đất dùng chung một giờ chuẩn, xác định bằng **độ lệch so với UTC (Coordinated Universal Time)**. Ví dụ: `UTC-5` nghĩa là giờ địa phương chậm hơn UTC 5 tiếng.
- Tình huống thực tế: người tổ chức quên tính múi giờ khi lên lịch họp online → đồng nghiệp tham gia vào giữa đêm.
- Múi giờ quan trọng cho:
  - **Ứng dụng toàn cầu**: người ở các khu vực khác nhau xem đúng giờ địa phương.
  - **Lập lịch (scheduling)**: điều chỉnh thời gian họp theo múi giờ người tham gia.
  - **Nhất quán dữ liệu**: duy trì timestamp theo định dạng thống nhất, tránh nhầm lẫn/sai sót.

## 4 class chính xử lý múi giờ trong `java.time`

| Class | Vai trò | Trường hợp sử dụng | Ví dụ |
|---|---|---|---|
| **`ZoneId`** | Định danh múi giờ (region ID) | Làm việc với một khu vực cụ thể | `ZoneId.of("America/New_York")`, `ZoneId.of("Europe/London")` |
| **`ZonedDateTime`** | Kết hợp **ngày + giờ + múi giờ**, đại diện một thời điểm cụ thể trong vùng | Lịch họp, thời điểm có ý nghĩa theo khu vực | `ZonedDateTime.now(zoneId)` lấy ngày giờ hiện tại ở New York kèm thông tin múi giờ |
| **`ZoneOffset`** | **Độ lệch cố định** so với UTC | Hệ thống cần tính toán chính xác, không phụ thuộc luật múi giờ (DST, vùng) | `UTC-5`, `UTC+05:30` |
| **`OffsetDateTime`** | Ngày + giờ + **offset so với UTC**, không có đầy đủ thông tin múi giờ | Lưu vào database khi chỉ cần độ lệch UTC, không cần tên vùng | Lưu trữ timestamp chuẩn hóa |

## Ví dụ thực tế: Lịch họp hội nghị trực tuyến
Bài toán: có thời điểm cuộc họp tính theo **UTC**, cần chuyển sang **giờ địa phương** của người tham gia ở nhiều múi giờ (New York, London, Kolkata, Sydney).

Các bước triển khai:
1. **Import** `ZonedDateTime`, `ZoneId`, `DateTimeFormatter`.
2. **Xác định thời điểm họp** bằng `ZonedDateTime.parse(...)` với múi giờ UTC.
3. **Tạo mảng chuỗi** chứa các định danh múi giờ của người tham gia (`America/New_York`, `Europe/London`, `Asia/Kolkata`, `Australia/Sydney`).
4. **Định nghĩa `DateTimeFormatter`** với pattern hiển thị ngày, giờ và viết tắt múi giờ.
5. **In thời điểm gốc theo UTC**.
6. **Duyệt từng múi giờ**, chuyển đổi bằng **`withZoneSameInstant()`**: method này điều chỉnh giờ theo vùng mới nhưng **giữ nguyên thời điểm thực tế (instant)** — tức cùng một khoảnh khắc, chỉ khác cách hiển thị theo địa phương.
7. **In giờ địa phương** kèm viết tắt múi giờ để người đọc rõ ràng.

```java
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

ZonedDateTime utcMeeting = ZonedDateTime.parse("2026-05-15T14:00:00Z[UTC]");
String[] participantZones = {
        "America/New_York", "Europe/London", "Asia/Kolkata", "Australia/Sydney"
};
DateTimeFormatter formatter =
        DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss z");

System.out.println("UTC: " + utcMeeting.format(formatter));
for (String zone : participantZones) {
    ZonedDateTime localTime = utcMeeting.withZoneSameInstant(ZoneId.of(zone));
    System.out.println(zone + ": " + localTime.format(formatter));
}
```

## Tóm tắt (Recap)
- Múi giờ thiết yếu cho ứng dụng toàn cầu, lập lịch sự kiện và đảm bảo dữ liệu chính xác, nhất quán qua các vị trí địa lý.
- 4 class chính: **`ZoneId`** (định danh vùng), **`ZonedDateTime`** (ngày giờ + vùng), **`ZoneOffset`** (độ lệch cố định so với UTC), **`OffsetDateTime`** (ngày giờ + offset, dùng trong lưu trữ).
- Chuyển đổi giữ nguyên thời điểm sang vùng khác dùng **`withZoneSameInstant(ZoneId.of(...))`**.
- Duy trì định dạng timestamp thống nhất để tránh sai sót và nhầm lẫn khi hệ thống làm việc qua nhiều múi giờ.
