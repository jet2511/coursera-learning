# Case Study: Date and Time Handling — Leave Tracking System

> (Optional) Lab / Case Study, 15 min — Module 5: Date and Time Handling in Java

## Bối cảnh
Xử lý ngày giờ là nền tảng cho lập lịch, lưu trữ hồ sơ và điều phối hoạt động (lịch, đặt lịch hẹn, đặt vé máy bay). Với **Leave Tracking System**, cần xử lý ngày giờ để:
- Ghi nhận **ngày bắt đầu / kết thúc** đơn xin nghỉ.
- Tính **thời lượng nghỉ**.
- Theo dõi **thời điểm phê duyệt** (approval timestamps).
- Quản lý **số dư phép** theo thời gian.

Import cần thiết: `java.time.LocalDate`, `java.time.LocalDateTime`, `java.time.Period`.

## 1. Hiển thị ngày giờ hiện tại
Dùng để ghi nhận thời điểm nhân viên **tạo đơn xin nghỉ** (tương tự đồng hồ số, app thời tiết, hệ thống log).

```java
private LocalDateTime createdAt;

public LeaveRequest(...) {
    this.createdAt = LocalDateTime.now();
}

public String getCreationTimestamp() {
    DateTimeFormatter formatter =
        DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    return createdAt.format(formatter);
}
```

**Tasks**: thêm timestamp khi tạo đơn · hiển thị giờ tạo thân thiện · ghi nhận thời điểm duyệt/từ chối.

## 2. Định dạng ngày theo ngữ cảnh
Khu vực/tổ chức khác nhau cần định dạng khác nhau (giao diện người dùng, báo cáo tài chính, lưu trữ DB, tuân thủ quy định).

| Ngữ cảnh | Pattern / Formatter | Ví dụ |
|---|---|---|
| UI (hiển thị) | `MMMM d, yyyy` | `April 15, 2023` |
| Database (lưu trữ) | `DateTimeFormatter.ISO_LOCAL_DATE` | `2023-04-15` |
| Báo cáo | `dd/MM/yyyy` | `15/04/2023` |

**Tasks**: tạo method format riêng cho từng ngữ cảnh · dùng format phù hợp cho UI · chuẩn hóa format lưu trữ.

## 3. Làm việc với `LocalDate` / `LocalTime`
Đổi các trường ngày dạng `String` sang **`LocalDate`**, thêm validation `endDate` không được trước `startDate`, và tính thời lượng nghỉ bằng `Period`:

```java
public int getLeaveDuration() {
    return Period.between(startDate, endDate).getDays() + 1;
}
```

> Lưu ý: `Period.between(...).getDays()` chỉ trả phần **ngày** của khoảng (không cộng tháng/năm), nên với khoảng qua nhiều tháng cần dùng `ChronoUnit.DAYS.between(startDate, endDate) + 1` để chính xác.

**Tasks**: thay `String` bằng `LocalDate` · tính duration · validate ngày kết thúc.

## 4. Múi giờ (Time Zones)
Công ty có văn phòng ở nhiều quốc gia: **lưu timestamp chuẩn ở UTC**, khi hiển thị thì chuyển sang múi giờ địa phương của người dùng.

```java
ZonedDateTime utcTime = request.getApprovalTimestamp();
ZonedDateTime localTime = utcTime.withZoneSameInstant(ZoneId.of(timeZone));
DateTimeFormatter formatter =
    DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss z");
return localTime.format(formatter);
```

- `withZoneSameInstant()` giữ nguyên **thời điểm thực tế**, chỉ đổi cách hiển thị theo vùng.
- Áp dụng cho hệ thống hàng không, logistics, họp online, đội ngũ phân bố toàn cầu.

**Tasks**: lưu timestamp theo UTC · chuyển sang giờ địa phương khi hiển thị · hỗ trợ nhân viên ở nhiều múi giờ.

## 5. Tính hiệu giữa hai ngày
Dùng cho ngày đến hạn dự án, chu kỳ đăng ký, số dư phép và báo cáo sử dụng phép.

```java
// Ngày làm việc (loại trừ cuối tuần)
public static int calculateBusinessDays(LocalDate startDate, LocalDate endDate) {
    int businessDays = 0;
    LocalDate currentDate = startDate;
    while (!currentDate.isAfter(endDate)) {
        if (currentDate.getDayOfWeek().getValue() < 6) {
            businessDays++;
        }
        currentDate = currentDate.plusDays(1);
    }
    return businessDays;
}

// Số ngày còn lại đến hạn hết phép
public static long daysUntilExpiration(LocalDate leaveDate, int expirationDays) {
    LocalDate expirationDate = leaveDate.plusDays(expirationDays);
    return ChronoUnit.DAYS.between(LocalDate.now(), expirationDate);
}
```

**Tasks**: tính ngày làm việc · tính hạn hết phép · báo cáo usage theo kỳ.

## 6. Parse ngày từ chuỗi
Xử lý input người dùng, import CSV, bộ lọc tìm kiếm — cần **bắt `DateTimeParseException`** để không crash chương trình.

```java
// Parse có validation cho input MM/dd/yyyy
try {
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
    return LocalDate.parse(dateString, formatter);
} catch (DateTimeParseException e) {
    System.out.println("Invalid date format. Please use MM/DD/YYYY.");
    return null;
}
```

Với CSV: thử lần lượt các format `yyyy-MM-dd`, `MM/dd/yyyy`, `dd-MM-yyyy`; nếu không khớp thì ném `DateTimeParseException` và báo lỗi.

**Tasks**: parse an toàn nhiều định dạng · xử lý lỗi parse · hỗ trợ định dạng khu vực khác nhau.

## What you can do in real life
- Chọn **class ngày/giờ phù hợp** với nhu cầu của ứng dụng (`LocalDate`, `LocalDateTime`, `ZonedDateTime`, ...).
- **Format ngày** theo sở thích người dùng, chuẩn khu vực và yêu cầu pháp lý.
- Tính **chênh lệch giữa các ngày** chính xác cho quyền phép, tích lũy và kỳ báo cáo.
- Xử lý **múi giờ đúng** cho ứng dụng toàn cầu (lưu UTC, hiển thị local).
- **Parse an toàn** dữ liệu ngày từ input kèm validation.

*Author: Ramanujam Srinivasan (IBM)*
