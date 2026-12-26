# Parsing Dates from Strings

> Video, 3:31 — Module 5: Date and Time Handling in Java

## Mục tiêu sau video
- Giải thích được **quy trình parse chuỗi thành đối tượng date/time** bằng `DateTimeFormatter`.
- **Tùy biến pattern** ngày/giờ cho các định dạng khác nhau.

## Parsing là gì?
- Khi nhập một ngày như `21 02 2030` lên website/app, hệ thống ban đầu chỉ thấy **văn bản/số ngẫu nhiên**. **Parsing** giúp máy hiểu đó là một ngày cụ thể (ngày, tháng, năm).
- Parsing là quá trình phân tích chuỗi văn bản để **trích xuất thông tin có ý nghĩa**, chuyển dữ liệu thô sang **cấu trúc dữ liệu có thể xử lý** được.
- Trong Java, **`DateTimeFormatter`** định nghĩa pattern cho cả **formatting** (date → String) và **parsing** (String → date/time object).

## Parse chuỗi ngày cơ bản
Quy trình:
1. Import `LocalDate` và `DateTimeFormatter` từ `java.time`.
2. Khai báo chuỗi ngày đầu vào.
3. Tạo `DateTimeFormatter` với **pattern khớp đúng định dạng chuỗi**.
4. Gọi **`LocalDate.parse(dateString, formatter)`** → nhận đối tượng `LocalDate`.
5. In kết quả ra console.

```java
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

String dateString = "2030-02-21";
DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
LocalDate date = LocalDate.parse(dateString, formatter);
System.out.println(date);
```

### Tùy biến pattern
Có thể đổi pattern theo định dạng đầu vào, ví dụ `21/02/2030` dùng `dd/MM/yyyy`:

```java
String dateString = "21/02/2030";
DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
LocalDate date = LocalDate.parse(dateString, formatter);
```

> Nếu cần parse **cả ngày và giờ**, dùng **`LocalDateTime.parse(...)`** với pattern tương ứng (ví dụ `yyyy-MM-dd HH:mm:ss`).

## Trích xuất ngày từ văn bản
Các kỹ thuật được trình bày trong video:

| Tình huống | Cách làm |
|---|---|
| **Một ngày trong câu** | Dùng `substring` để cắt đoạn chứa ngày (ví dụ tìm từ khóa `"on"` đến dấu chấm `.`), rồi parse bằng `LocalDate.parse(..., formatter)`; in ngày hoặc thông báo lỗi nếu parse thất bại. |
| **Nhiều ngày trong một chuỗi** | Tách chuỗi theo dấu phân cách (`,` và từ `"and"`), `trim()` từng phần rồi parse riêng; phần hợp lệ thì in ra, phần không hợp lệ thì báo lỗi. |
| **Nhiều ngày trong nội dung hỗn hợp** | Tách chuỗi thành từng từ, dùng **regex** kiểm tra từ nào khớp mẫu `yyyy-MM-dd`, rồi parse các từ khớp thành `LocalDate` và in kết quả. |

Ví dụ trích xuất ngày bằng regex:

```java
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.regex.Pattern;

String text = "Kickoff 2030-02-21 and review 2030-03-15";
DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
Pattern datePattern = Pattern.compile("\\d{4}-\\d{2}-\\d{2}");

for (String word : text.split("\\s+")) {
    if (datePattern.matcher(word).matches()) {
        System.out.println(LocalDate.parse(word, formatter));
    }
}
```

## Tóm tắt (Recap)
- **Parsing** chuyển dữ liệu thô (chuỗi) thành cấu trúc có ý nghĩa (đối tượng ngày/giờ).
- **`DateTimeFormatter`** định nghĩa pattern, làm việc cùng `LocalDate` và `LocalDateTime`.
- **`LocalDate.parse(String, DateTimeFormatter)`** chuyển chuỗi thành `LocalDate` khi pattern khớp định dạng đầu vào.
- Trích xuất ngày trong câu: dùng **từ khóa + `substring`**; nhiều ngày: **tách theo delimiter**; nội dung hỗn hợp: **regex** để tìm mẫu ngày rồi parse.
