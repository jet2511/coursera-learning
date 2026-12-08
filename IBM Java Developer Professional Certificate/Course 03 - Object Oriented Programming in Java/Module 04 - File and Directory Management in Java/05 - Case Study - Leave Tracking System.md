# Case Study: Leave Tracking System (File and Directory Management)

> Ungraded Plugin, 15 phút (Estimated time: 10 minutes) — Module 4: File and Directory Management in Java

## Mục tiêu
Áp dụng các kỹ thuật quản lý file và thư mục trong Java (`File`, byte streams, character streams, CRUD file và cấu trúc thư mục) để lưu trữ bền vững (**data persistence**) dữ liệu nhân viên, ảnh đại diện và yêu cầu nghỉ phép trong hệ thống **Leave Tracking System**.

## 1. Khởi tạo File cho dữ liệu bền vững (`java.io.File`)
- Dùng đối tượng `File` để tham chiếu tới các file lưu dữ liệu nhân viên và yêu cầu nghỉ phép (tương tự cách ứng dụng ngân hàng lưu giao dịch hay trình soạn thảo lưu bản nháp).

```java
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class LeaveTrackingSystem {
    private File employeeDataFile = new File("employees.csv");
    private File leaveRequestsFile = new File("leave_requests.csv");
    // Methods for saving and loading data...
}
```

**Công việc cần làm:** tạo đối tượng `File` cho dữ liệu nhân viên & nghỉ phép; kiểm tra sự tồn tại của file; tạo cấu trúc thư mục lưu dữ liệu ứng dụng.

## 2. Byte Streams — Lưu ảnh đại diện nhân viên
- Dùng `FileInputStream` và `FileOutputStream` với bộ đệm `byte[1024]` trong `try-with-resources` để sao chép dữ liệu nhị phân thô (ảnh hồ sơ nhân viên).

```java
public void saveEmployeeImage(Employee employee, File imageFile) {
    try (FileInputStream in = new FileInputStream(imageFile);
         FileOutputStream out = new FileOutputStream(
             "images/" + employee.getEmployeeId() + ".jpg")) {
        byte[] buffer = new byte[1024];
        int length;
        while ((length = in.read(buffer)) > 0) {
            out.write(buffer, 0, length);
        }
        System.out.println("Employee image saved successfully");
    } catch (IOException e) {
        System.out.println("Error saving employee image: " + e.getMessage());
    }
}
```

**Công việc cần làm:** viết method lưu và tải ảnh đại diện nhân viên bằng byte streams; xử lý lỗi `IOException`.

## 3. Character Streams — Lưu và tải dữ liệu nhân viên (CSV)
- Dùng `FileWriter` để ghi danh sách nhân viên ra CSV và `BufferedReader(new FileReader(...))` để đọc lại từng dòng (bỏ qua dòng header, tách chuỗi bằng `split(",")`), kết hợp `try-with-resources`.

```java
public void saveEmployeeData() {
    try (FileWriter writer = new FileWriter(employeeDataFile)) {
        writer.write("ID,Name,Department,Email,LeaveBalance\n");
        for (Employee employee : employeeDirectory.values()) {
            writer.write(employee.getEmployeeId() + "," + employee.getName() + "," +
                employee.getDepartment() + "," + employee.getEmail() + "," +
                employee.getLeaveBalance() + "\n");
        }
        System.out.println("Employee data saved successfully");
    } catch (IOException e) {
        System.out.println("Error saving employee data: " + e.getMessage());
    }
}

public void loadEmployeeData() {
    if (!employeeDataFile.exists()) {
        System.out.println("No employee data file found");
        return;
    }
    try (BufferedReader reader = new BufferedReader(new FileReader(employeeDataFile))) {
        String line = reader.readLine(); // Skip header
        while ((line = reader.readLine()) != null) {
            String[] parts = line.split(",");
            if (parts.length == 5) {
                int id = Integer.parseInt(parts[0]);
                Employee emp = new Employee(id, parts[1], parts[2], parts[3]);
                emp.setLeaveBalance(Integer.parseInt(parts[4]));
                employeeDirectory.put(id, emp);
            }
        }
        System.out.println("Employee data loaded successfully");
    } catch (IOException | NumberFormatException e) {
        System.out.println("Error loading employee data: " + e.getMessage());
    }
}
```

**Công việc cần làm:** viết method lưu/tải dữ liệu nhân viên với file CSV; dùng `try-with-resources`; bắt lỗi `IOException` và `NumberFormatException`.

## 4. Quản lý thư mục — Khởi tạo cấu trúc phân cấp
- Tổ chức thư mục gốc `leavetracker_data` cùng các thư mục con `employees`, `requests`, `reports`, `backups` bằng `exists()` và `mkdir()`.

```java
public void initializeFileStructure() {
    File dataDir = new File("leavetracker_data");
    if (!dataDir.exists() && !dataDir.mkdir()) {
        System.out.println("Failed to create data directory");
        return;
    }
    File[] subdirs = {
        new File(dataDir, "employees"), new File(dataDir, "requests"),
        new File(dataDir, "reports"),   new File(dataDir, "backups")
    };
    for (File dir : subdirs) {
        if (!dir.exists()) {
            System.out.println((dir.mkdir() ? "Created: " : "Failed: ") + dir.getName());
        }
    }
}
```

**Công việc cần làm:** viết method khởi tạo cấu trúc thư mục; cài đặt tính năng sao lưu sang thư mục `backups`; liệt kê các file yêu cầu nghỉ phép của một nhân viên cụ thể.

## 5. Quản lý CRUD cho file yêu cầu nghỉ phép
- Lưu từng yêu cầu nghỉ phép thành file `.txt` riêng bằng `PrintWriter(new FileWriter(requestFile))`, phân biệt `SickLeaveRequest` (`instanceof`) với nghỉ phép thông thường.

```java
public void saveLeaveRequest(LeaveRequest request) {
    File requestFile = new File("leavetracker_data/requests/" + request.getRequestId() + ".txt");
    try (PrintWriter writer = new PrintWriter(new FileWriter(requestFile))) {
        writer.println("RequestID: " + request.getRequestId());
        writer.println("EmployeeID: " + request.getEmployee().getEmployeeId());
        writer.println("StartDate: " + request.getStartDate());
        writer.println("EndDate: " + request.getEndDate());
        writer.println("Status: " + request.getStatus());
        writer.println("Reason: " + request.getReason());
        if (request instanceof SickLeaveRequest) {
            SickLeaveRequest slr = (SickLeaveRequest) request;
            writer.println("Type: Sick");
            writer.println("MedicalCertificate: " + slr.isMedicalCertificateProvided());
        } else {
            writer.println("Type: Regular");
        }
    } catch (IOException e) {
        System.out.println("Error saving leave request: " + e.getMessage());
    }
}
```

**Công việc cần làm:** cài đặt đủ CRUD (lưu, đọc, cập nhật, xoá) cho file leave request; tìm kiếm theo ngày hoặc trạng thái; xây dựng cơ chế backup cho các file quan trọng.

## Ứng dụng thực tế & Kết luận
- **Ứng dụng kỹ thuật**: Thiết kế định dạng file phù hợp (text, binary, CSV, JSON...), tổ chức cây thư mục rõ ràng, xử lý ngoại lệ an toàn (`try-with-resources`) và lưu trạng thái ứng dụng giữa các phiên làm việc.
- **Kết luận**: Quản lý file và thư mục hiệu quả là nền tảng lưu trữ dữ liệu bền vững cho các hệ thống HR thực tế — phục vụ lưu hồ sơ nhân sự, số dư ngày phép, lịch sử nghỉ phép cho báo cáo và tuân thủ (compliance).

*Tác giả: Ramanujam Srinivasan*
