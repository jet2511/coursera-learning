# Case Study: Leave Tracking System

> Case Study, 10 phút — Module 2: Advanced Object Oriented Programming Concepts in Java

## Tổng quan
Case study áp dụng đồng thời 4 khái niệm OOP nâng cao vào hệ thống **quản lý nghỉ phép (Leave Tracking System)**: **inheritance, polymorphism, interface/abstract class, inner class**. Mục tiêu là thiết kế hệ thống linh hoạt, dễ bảo trì theo phong cách phần mềm chuyên nghiệp (ví dụ: HR software).

## 1. Inheritance — phân cấp loại nghỉ phép
Class cha `LeaveRequest` chứa các field dùng chung (`requestId`, `employee`, `startDate`, `endDate`, `status`) ở mức `protected` để subclass truy cập; subclass dùng `super()` để gọi constructor cha.

```java
// Parent class
public class LeaveRequest {
    protected int requestId;
    protected Employee employee;
    protected String startDate;
    protected String endDate;
    protected String status;
    // Methods and constructors
}

// Child class
public class SickLeaveRequest extends LeaveRequest {
    private boolean medicalCertificateProvided;

    public SickLeaveRequest(int requestId, Employee employee,
                            String startDate, String endDate,
                            boolean medicalCertificateProvided) {
        super(requestId, employee, startDate, endDate, "Sick Leave");
        this.medicalCertificateProvided = medicalCertificateProvided;
    }

    public boolean isMedicalCertificateProvided() {
        return medicalCertificateProvided;
    }
}
```

**Công việc thực hành:**
- Tạo hệ phân cấp: `SickLeaveRequest`, `VacationLeaveRequest`, `MaternityLeaveRequest`.
- Thêm attribute/method riêng cho từng loại nghỉ.
- Gọi constructor cha bằng `super()` trong subclass.

> Ví dụ thực tế: xe (car/truck/motorcycle) dùng chung thuộc tính nhưng có phần riêng; tài khoản ngân hàng (savings/checking) dùng chung số tài khoản & số dư nhưng khác tính năng.

## 2. Polymorphism — xử lý đa dạng request
Mỗi subclass **override** `processRequest()` để áp policy riêng, còn code gọi chỉ làm việc với kiểu cha `LeaveRequest`.

```java
// Trong LeaveRequest
public boolean processRequest() {
    System.out.println("Processing generic leave request...");
    return true;
}

// Trong SickLeaveRequest
@Override
public boolean processRequest() {
    if (!medicalCertificateProvided && getDuration() > 2) {
        System.out.println("Sick leave longer than 2 days requires a medical certificate");
        return false;
    }
    System.out.println("Processing sick leave request...");
    return true;
}
```

**Công việc thực hành:**
- Override `processRequest()` ở **mỗi** subclass.
- Tạo array/list chứa nhiều loại leave request khác nhau.
- Dùng polymorphism để xử lý **tất cả** request qua cùng một vòng lặp.

> Ví dụ thực tế: nút remote TV hành vi khác nhau tùy thiết bị; hệ thống thanh toán xử lý credit card/PayPal/chuyển khoản qua một interface chung.

## 3. Interface & Abstract class — contract + implementation một phần
- `Applicable` → **`Approvable`**: định nghĩa *năng lực* phê duyệt mà không quy định cách làm (giống ổ cắm điện chuẩn cho nhiều thiết bị).
- `LeaveRequest` trở thành **abstract class implements Approvable**: vừa chứa field/method chung, vừa ép subclass implement `calculateLeaveDays()` (giống căn hộ nội thất một phần — đã có bàn gắn tường, còn lại tự bố trí).

```java
public interface Approvable {
    boolean approve(String approverName);
    boolean deny(String approverName, String reason);
}

public abstract class LeaveRequest implements Approvable {
    // Common fields and methods

    public abstract int calculateLeaveDays();  // subclass bắt buộc implement
}
```

**Công việc thực hành:**
- Tạo interface `Approvable` với method `approve()` / `deny()`.
- Biến `LeaveRequest` thành abstract class `implements Approvable`.
- Implement các method abstract trong concrete leave type classes.

> Lưu ý thiết kế: ở phần inheritance `LeaveRequest` là class cha cụ thể; ở phần này nó được nâng cấp thành abstract class — cùng một thực thể vừa là parent vừa là abstract base.

## 4. Inner class — lịch sử thay đổi trạng thái
Dùng **non-static inner class** `StatusChange` nằm trong `LeaveRequest`; mỗi lần `changeStatus()` được gọi thì ghi một bản ghi vào `statusHistory`.

```java
public class LeaveRequest {
    private ArrayList<StatusChange> statusHistory = new ArrayList<>();

    public class StatusChange {
        private String oldStatus;
        private String newStatus;
        private String changeDate;
        private String changedBy;

        public StatusChange(String oldStatus, String newStatus,
                            String changeDate, String changedBy) {
            this.oldStatus = oldStatus;
            this.newStatus = newStatus;
            this.changeDate = changeDate;
            this.changedBy = changedBy;
        }
        // Getters...
    }

    public void changeStatus(String newStatus, String changedBy) {
        String oldStatus = this.status;
        this.status = newStatus;
        statusHistory.add(new StatusChange(
            oldStatus, newStatus, getCurrentDate(), changedBy));
    }
}
```

**Công việc thực hành:**
- Tạo inner class cho status change trong `LeaveRequest`.
- Dùng inner class để theo dõi lịch sử thay đổi trạng thái.
- Hiển thị toàn bộ lịch sử trạng thái của một leave request.

> Ví dụ thực tế: inner class như các phòng ban trong công ty — tồn tại trong ngữ cảnh tổ chức lớn và có quyền truy cập tài nguyên của nó.

## Ứng dụng thực tế
HR software dùng:
- **Inheritance** cho các loại nhân viên khác nhau.
- **Polymorphism** để xử lý các policy nghỉ phép khác nhau.
- **Interface** để chuẩn hóa quy trình phê duyệt.
- **Inner class** để quản lý dữ liệu liên quan (lịch sử trạng thái).

**Nguyên tắc rút ra:**
- Thiết kế hệ phân cấp class theo quan hệ **"is-a"**.
- Dùng polymorphism để đơn giản hóa code xử lý nhiều kiểu object.
- Dùng interface để định nghĩa năng lực bắt buộc mà không áp implementation.
- Dùng abstract class khi cần **vừa code chung vừa hành vi chuyên biệt**.

## Kết luận
Case study minh họa cách kết hợp 4 công cụ OOP nâng cao: inheritance tái dùng field/constructor cha, polymorphism cho phép xử lý mọi loại nghỉ qua cùng một interface, interface/abstract class tách contract khỏi implementation, inner class gom dữ liệu liên quan (status history) vào đúng ngữ cảnh của nó. Kết quả là hệ thống HR linh hoạt, nhất quán và dễ mở rộng.

*Tác giả: Ramanujam Srinivasan — IBM*
