# Glossary: Date and Time Handling in Java

> Ungraded Plugin, ~3 min — Module 5: Date and Time Handling in Java

## Tóm tắt theo nhóm

- **Nền tảng & API**: `Java 8 Time API` (`java.time`) thay thế cách xử lý cũ; dùng `import` để nạp class, `get current date` qua `LocalDate.now()`; `ISO-8601` là chuẩn quốc tế; `Epoch` / `epoch time` mốc bắt đầu tính thời gian (1/1/1970); `Instant` là một điểm trên trục thời gian UTC.
- **Các class ngày – giờ**: `LocalDate` (ngày), `LocalTime` (giờ), `LocalDateTime` (ngày + giờ), `ZonedDateTime` (ngày + giờ + múi giờ), `OffsetDateTime` (ngày + giờ + độ lệch UTC), cùng `Year`, `YearMonth`, `MonthDay`, `Duration` (khoảng thời gian theo giờ/phút). Phương thức tạo: `LocalDate.of()`, `LocalDate.now()`, `LocalDate.parse()`.
- **Formatting & Parsing**: `date format` / `Format Style` (`SHORT`, `MEDIUM`, `LONG`, `FULL`), `defining format` tạo `DateTimeFormatter`, `formatting` chuyển object → String, còn parsing chuyển String → object; `full weekday name` (Monday, Tuesday…), `database storage` lưu ngày theo định dạng DB yêu cầu; lỗi parse ném `DateTimeParseException` kèm `error message`.
- **Xử lý dữ liệu & Múi giờ**: `date manipulation` (cộng/trừ ngày, tháng, năm), `date validation` (kiểm tra ngày hợp lệ), `delimiters` và `extraction` để tách/lấy ngày từ văn bản; `UTC` (giờ chuẩn toàn cầu), `ZoneId` (định danh vùng), `ZoneOffset` (độ lệch so với UTC), `daylight saving time (DST)` (giờ mùa hè).

---

## Bảng thuật ngữ (A–Z)

| Thuật ngữ | Định nghĩa |
|---|---|
| **`database storage`** | Cách lưu trữ ngày theo định dạng cụ thể mà database yêu cầu. |
| **`date format`** | Pattern biểu diễn ngày dưới dạng chuỗi, ví dụ `dd/MM/yyyy` hoặc `yyyy-MM-dd`. |
| **`date manipulation`** | Quá trình thay đổi ngày bằng cách cộng hoặc trừ ngày, tháng, năm. |
| **`date validation`** | Quá trình kiểm tra một ngày có hợp lệ theo định dạng quy định hay không. |
| **`DateTimeFormatter`** | Class Java dùng để định nghĩa pattern cho việc parse và format ngày/giờ. |
| **`DateTimeParseException`** | Ngoại lệ được ném khi không thể parse chuỗi ngày/giờ thành đối tượng hợp lệ (thuộc `java.time.format`). |
| **`daylight saving time (DST)`** | Thực tiễn chuyển đồng hồ về trước vào mùa ấm để kéo dài ánh sáng buổi tối. |
| **`defining format`** | Quá trình tạo `DateTimeFormatter` với pattern mong muốn. |
| **`delimiters`** | Ký tự hoặc chuỗi ký tự dùng để tách chuỗi thành các phần, ví dụ dấu phẩy hoặc khoảng trắng. |
| **`Duration`** | Class biểu diễn một khoảng thời gian theo đơn vị thời gian, ví dụ giờ hoặc phút. |
| **`Epoch`** | Điểm bắt đầu của thời gian trong máy tính, thường là 1 tháng 1 năm 1970. |
| **`epoch time`** | Số giây hoặc mili-giây kể từ 1/1/1970 (Unix epoch). |
| **`error message`** | Thông báo hiển thị khi một thao tác (như parsing) thất bại. |
| **`extraction`** | Quá trình trích xuất thông tin cụ thể (ví dụ ngày) từ một đoạn văn bản lớn hơn. |
| **`Format Style`** | Các style định sẵn trong `DateTimeFormatter` để format ngày/giờ: `SHORT`, `MEDIUM`, `LONG`, `FULL`. |
| **`formatting`** | Hành động chuyển đối tượng ngày/giờ sang chuỗi dễ đọc theo định dạng chỉ định. |
| **`full weekday name`** | Biểu diễn đầy đủ tên ngày trong tuần, ví dụ Monday, Tuesday. |
| **`get current date`** | Dùng `LocalDate.now()` để lấy ngày hiện tại. |
| **`import`** | Câu lệnh trong Java để đưa class/package ngoài vào chương trình. |
| **`Instant`** | Class biểu diễn một thời điểm trên trục thời gian theo UTC. |
| **`ISO-8601`** | Chuẩn quốc tế biểu diễn ngày và giờ. |
| **`Java 8 Time API`** | Bộ class giới thiệu từ Java 8 trong package `java.time` để xử lý ngày/giờ. |
| **`LocalDate`** | Class Java biểu diễn ngày, **không** kèm thông tin múi giờ. |
| **`LocalDate.now()`** | Phương thức lấy ngày hiện tại từ đồng hồ hệ thống. |
| **`LocalDate.of()`** | Phương thức tạo đối tượng `LocalDate` với năm, tháng, ngày cụ thể. |
| **`LocalDate.parse()`** | Phương thức chuyển chuỗi thành đối tượng `LocalDate` theo pattern xác định. |
| **`LocalDateTime`** | Class biểu diễn cả ngày và giờ, **không** kèm thông tin múi giờ. |
| **`LocalTime`** | Class biểu diễn giờ (giờ, phút, giây), **không** kèm ngày. |
| **`MonthDay`** | Class biểu diễn tổ hợp tháng và ngày, **không** kèm năm. |
| **`OffsetDateTime`** | Ngày-giờ kèm độ lệch so với UTC/Greenwich. |
| **`UTC`** | Chuẩn Giờ phối hợp quốc tế (Coordinated Universal Time) dùng toàn cầu. |
| **`Year`** | Class biểu diễn một năm, ví dụ 2025. |
| **`YearMonth`** | Class biểu diễn tổ hợp năm và tháng, **không** kèm ngày. |
| **`ZonedDateTime`** | Class biểu diễn ngày và giờ kèm múi giờ. |
| **`ZoneId`** | Định danh của một múi giờ, ví dụ `"Asia/Kolkata"`. |
| **`ZoneOffset`** | Lượng thời gian cộng/trừ vào UTC để có giờ địa phương. |
