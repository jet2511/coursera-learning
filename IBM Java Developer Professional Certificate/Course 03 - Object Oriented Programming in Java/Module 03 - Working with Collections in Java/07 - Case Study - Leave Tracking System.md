# Case Study: Leave Tracking System

> Ungraded Plugin, 15 phút — Module 3: Working with Collections in Java

## Mục tiêu
Áp dụng các loại collection khác nhau để lưu trữ và quản lý yêu cầu nghỉ phép (leave requests), dữ liệu nhân viên và các dữ liệu liên quan trong hệ thống **Leave Tracking System**.

## Ba bước chuẩn bị khi dùng collection
1. **Xác định** dữ liệu nào trong hệ thống cần lưu trong collection.
2. **Quyết định** loại collection phù hợp cho từng tập dữ liệu.
3. **Import** các class collection cần thiết:

```java
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
```

## 1. List — ArrayList cho lịch sử nghỉ phép
- Dùng `ArrayList<LeaveRequest>` trong class `Employee` để lưu yêu cầu theo thứ tự (cho phép trùng).
- Method: `add()` thêm yêu cầu; vòng lặp `for` để tìm theo `requestId`; trả `null` nếu không tìm thấy.

```java
public class Employee {
    private ArrayList<LeaveRequest> leaveHistory = new ArrayList<>();

    public void addLeaveRequest(LeaveRequest request) {
        leaveHistory.add(request);
    }

    public ArrayList<LeaveRequest> getLeaveHistory() {
        return leaveHistory;
    }

    public LeaveRequest getLeaveRequestById(int requestId) {
        for (LeaveRequest request : leaveHistory) {
            if (request.getRequestId() == requestId) {
                return request;
            }
        }
        return null; // Request not found
    }
}
```

**Công việc cần làm:** tạo ArrayList lưu leave request của từng nhân viên; implement thêm/truy xuất/tìm kiếm; hiển thị tất cả yêu cầu của một nhân viên.

## 2. Set — HashSet cho phòng ban có yêu cầu chờ
- Dùng `HashSet<String>` để lưu **duy nhất** tên phòng ban có yêu cầu ở trạng thái `Pending`.
- `clear()` rồi duyệt toàn bộ request, thêm `department` nếu status = `Pending`; `contains()` kiểm tra nhanh.

```java
public class LeaveTrackingSystem {
    private HashSet<String> departmentsWithPendingRequests = new HashSet<>();

    public void updateDepartmentsWithPendingRequests() {
        departmentsWithPendingRequests.clear();
        for (LeaveRequest request : allLeaveRequests) {
            if (request.getStatus().equals("Pending")) {
                departmentsWithPendingRequests.add(
                    request.getEmployee().getDepartment());
            }
        }
    }

    public boolean hasPendingRequests(String department) {
        return departmentsWithPendingRequests.contains(department);
    }
}
```

**Công việc cần làm:** tạo HashSet theo dõi phòng ban có yêu cầu chờ; thêm/xoá theo trạng thái; kiểm tra nhanh bằng set.

## 3. Map — HashMap tra cứu nhân viên theo ID
- Dùng `HashMap<Integer, Employee>` với key là `employeeId` → truy xuất O(1).
- `put()` thêm, `get()` lấy, `containsKey()` + `remove()` xoá có kiểm tra.

```java
public class LeaveTrackingSystem {
    private HashMap<Integer, Employee> employeeDirectory = new HashMap<>();

    public void addEmployee(Employee employee) {
        employeeDirectory.put(employee.getEmployeeId(), employee);
    }

    public Employee getEmployeeById(int employeeId) {
        return employeeDirectory.get(employeeId);
    }

    public boolean removeEmployee(int employeeId) {
        if (employeeDirectory.containsKey(employeeId)) {
            employeeDirectory.remove(employeeId);
            return true;
        }
        return false;
    }
}
```

**Công việc cần làm:** tạo HashMap lưu nhân viên theo ID; implement thêm/lấy/xoá; tra cứu nhanh thông tin nhân viên.

## 4. Queue — xử lý yêu cầu theo thứ tự đến
- Dùng `Queue<LeaveRequest>` cài đặt bằng `LinkedList`; thêm bằng `add()`, lấy và xoá đầu bằng `poll()` (FIFO).

```java
import java.util.LinkedList;
import java.util.Queue;

public class LeaveApprovalSystem {
    private Queue<LeaveRequest> pendingRequests = new LinkedList<>();

    public void addPendingRequest(LeaveRequest request) {
        pendingRequests.add(request);
    }

    public LeaveRequest getNextPendingRequest() {
        return pendingRequests.poll(); // lấy và xoá phần tử đầu
    }

    public int getPendingRequestCount() {
        return pendingRequests.size();
    }

    public boolean hasPendingRequests() {
        return !pendingRequests.isEmpty();
    }
}
```

**Công việc cần làm:** tạo queue cho yêu cầu chờ; implement thêm yêu cầu; xử lý theo đúng thứ tự nhận được.

## 5. Kết hợp nhiều collection trong một hệ thống hoàn chỉnh
```java
public class LeaveTrackingSystem {
    // Maps cho tra cứu nhanh
    private HashMap<Integer, Employee> employeeById = new HashMap<>();
    private HashMap<Integer, LeaveRequest> requestById = new HashMap<>();

    // Lists cho truy cập có thứ tự
    private ArrayList<LeaveRequest> allRequests = new ArrayList<>();

    // Sets cho tập hợp duy nhất
    private HashSet<String> leaveTypes = new HashSet<>();

    // Queues cho xử lý theo thứ tự
    private Queue<LeaveRequest> pendingApprovals = new LinkedList<>();
}
```

**Công việc cần làm:** chọn loại collection phù hợp cho từng phần; kết hợp nhiều collection thành hệ thống hoàn chỉnh; implement method duy trì **tính nhất quán** giữa các collection.

## Nguyên tắc chọn collection
| Nhu cầu | Collection |
|---|---|
| Thứ tự quan trọng, cho phép trùng | `List` (ArrayList / LinkedList) |
| Theo dõi phần tử **duy nhất** | `Set` (HashSet / TreeSet) |
| Tra cứu **nhanh theo key** | `Map` (HashMap / TreeMap) |
| Xử lý theo **thứ tự cụ thể** (FIFO) | `Queue` |

## Kết luận
Collection là công cụ thiết yếu trong phát triển phần mềm chuyên nghiệp: hệ thống nhân sự dùng để lưu hồ sơ, theo dõi số dư ngày phép và quản lý luồng phê duyệt. Với Leave Tracking System: ArrayList lưu lịch sử nghỉ, HashSet theo dõi phòng ban duy nhất có yêu cầu chờ, HashMap tra cứu nhân viên theo ID, Queue xử lý yêu cầu FIFO — kết hợp lại thành hệ thống hoàn chỉnh và nhất quán.

*Tác giả: Ramanujam Srinivasan*
