# Summary: Date and Time Handling in Java

> Reading / Video, 2:25 — Module 5: Date and Time Handling in Java

Chúc mừng hoàn thành module. Những gì đã nắm được:

## Cơ sở về `java.time`
- **Formatting dates** giúp hiển thị ngày theo cách có ý nghĩa, dễ hiểu; về bản chất là chuyển **date object → chuỗi (String)** theo một pattern xác định.
- Package **`java.time`** cung cấp nhiều class/method để xử lý ngày và giờ.
- Gọi class xử lý ngày/giờ bằng phương thức **`now()`**; hiển thị kết quả bằng **`System.out.println`** kèm nhãn và ngày / giờ / múi giờ hoặc kết hợp cả ba.

## 4 class ngày – giờ cơ bản
| Class | Nội dung | Múi giờ |
|---|---|---|
| **`LocalDate`** | Ngày theo năm – tháng – ngày | Không |
| **`LocalTime`** | Giờ trong ngày | Không |
| **`LocalDateTime`** | Cả ngày và giờ | Không |
| **`ZonedDateTime`** | Ngày, giờ và múi giờ | Có |

→ Chọn class theo nhu cầu: chỉ ngày, chỉ giờ, cả ngày + giờ, hoặc có múi giờ.

## `DateTimeFormatter` — Formatting & Parsing
- Dùng **`DateTimeFormatter`** để **format** date object thành String theo pattern tùy biến.
- **Use case của formatting**:
  - Hiển thị ngày thân thiện với người dùng (UI).
  - Lưu trữ dates trong database theo định dạng yêu cầu.
  - Ghi log sự kiện (logging events) với timestamp có định dạng.
- Dùng **`DateTimeFormatter`** để **parse** chuỗi → đối tượng ngày/giờ; có thể tùy biến pattern theo định dạng đầu vào.
- Parse **cả ngày và giờ** thì dùng **`LocalDateTime`**.
- Parsing là tác vụ phổ biến với **input người dùng, log, dữ liệu từ nguồn ngoài**.

## Múi giờ (Time Zones)
- Múi giờ thiết yếu cho **ứng dụng toàn cầu, lập lịch sự kiện**, đảm bảo dữ liệu nhất quán và chính xác qua các vị trí địa lý.
- 4 class chính:
  - **`ZoneId`**: định danh múi giờ, làm việc với vùng cụ thể (`America/New_York`, `Europe/London`).
  - **`ZonedDateTime`**: ngày-giờ + múi giờ, đại diện một thời điểm trong vùng đó.
  - **`ZoneOffset`**: độ lệch cố định so với UTC.
  - **`OffsetDateTime`**: ngày-giờ + độ lệch so với UTC (không có đầy đủ thông tin vùng).
- **Định dạng timestamp nhất quán** giúp tránh sai sót/nhầm lẫn, nhất là khi hệ thống làm việc qua nhiều múi giờ.

> Ghi chú: bản transcript có một câu lạc lỏng *"File classes provide methods to create, delete, and check file properties."* — đây là nội dung còn sót từ Module 4 (File Handling), không thuộc phạm vi ngày/giờ.
