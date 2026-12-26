# Glossary: Working with Collections in Java

> Reading, ~3 min — Module 3: Working with Collections in Java

## Tóm tắt theo nhóm

- **Nền tảng (JCF & Collection)**: `Java Collections Framework (JCF)` cung cấp bộ class và interface chuẩn để lưu trữ, truy xuất và thao tác nhóm object (`Collection`).
- **List (Có thứ tự, cho phép trùng)**: `List` gồm `ArrayList` (mảng động — truy cập ngẫu nhiên nhanh, thêm/xoá giữa chậm) và `LinkedList` (danh sách liên kết đôi — thêm/xoá nhanh, truy cập theo index chậm).
- **Set (Không trùng lặp)**: `Set` gồm `HashSet` (không đảm bảo thứ tự, cho phép `null`) và `TreeSet` (duy trì thứ tự sắp xếp, **không** cho phép `null`).
- **Queue & Ứng dụng (FIFO)**: `Queue` hoạt động theo nguyên lý `First-In-First-Out (FIFO)` với hai thao tác chính là `Enqueue` (thêm vào cuối) và `Dequeue` (xoá từ đầu); ứng dụng thực tế gồm `Print spooling` và thuật toán `Breadth-First Search (BFS)`.
- **Map (Cặp key-value duy nhất)**: `Map` gồm `HashMap` (không đảm bảo thứ tự, cho phép `null`) và `TreeMap` (sắp xếp key theo thứ tự, cho phép giá trị `null`). Các thao tác thường dùng: `put()`, `get()`, `remove()`, `containsKey()`, `keySet()`.

---

## Bảng thuật ngữ (A–Z)

| Thuật ngữ | Định nghĩa |
|---|---|
| **`ArrayList`** | Dùng mảng động để lưu phần tử. Cho phép truy cập ngẫu nhiên nhanh nhưng thêm hoặc xoá phần tử ở giữa chậm hơn. |
| **`Breadth-First Search (BFS)`** | Thuật toán cơ bản trong khoa học máy tính dùng để duyệt hoặc tìm kiếm cây/đồ thị; khám phá các node theo từng tầng, từ node nguồn lan ra ngoài. |
| **`Collection`** | Nhóm các object trong Java dùng để lưu trữ, truy xuất, thao tác và trao đổi dữ liệu tổng hợp. |
| **`containsKey()`** | Kiểm tra xem một key có tồn tại trong `Map` hay không. |
| **`Dequeue`** | Thao tác xoá (và lấy) một phần tử khỏi đầu hàng đợi (`Queue`). |
| **`Enqueue`** | Thao tác thêm một phần tử vào cuối hàng đợi (`Queue`). |
| **`First-In-First-Out (FIFO) principle`** | Nguyên lý vào trước – ra trước: phần tử được thêm vào hàng đợi đầu tiên sẽ là phần tử đầu tiên được lấy ra. |
| **`get()` method** | Phương thức dùng để truy xuất giá trị (value) theo key (hoặc theo index). |
| **`HashMap`** | Cài đặt của `Map`, cho phép giá trị `null` và không đảm bảo thứ tự lưu trữ. |
| **`HashSet`** | Cài đặt của `Set`, không duy trì thứ tự phần tử và cho phép giá trị `null`. |
| **`Java Collections Framework (JCF)`** | Bộ công cụ mạnh mẽ của Java cung cấp tập hợp các class và interface để làm việc với các nhóm object theo nhu cầu của lập trình viên. |
| **`keySet()`** | Phương thức dùng để duyệt qua tập hợp các key trong `Map`. |
| **`LinkedList`** | Dùng danh sách liên kết đôi (doubly linked list) để lưu phần tử. Thêm và xoá hiệu quả nhưng truy cập phần tử theo index chậm. |
| **`List`** | Collection có thứ tự, duy trì thứ tự chèn và cho phép chứa các phần tử trùng lặp. |
| **`Map`** | Collection không theo thứ tự gồm các cặp key-value, trong đó mỗi key là duy nhất. |
| **`Print spooling`** | Quá trình đưa các tác vụ in vào hàng đợi (`Queue`) và xử lý lần lượt theo đúng thứ tự. |
| **`put()` method** | Phương thức dùng để thêm cặp key-value (entry) vào `Map`. |
| **`Queue`** | Collection hỗ trợ hai thao tác chính là `enqueue` (thêm vào cuối) và `dequeue` (lấy ra từ đầu). |
| **`remove()` method** | Phương thức dùng để xoá phần tử hoặc entry khỏi collection/`Map`. |
| **`Set`** | Collection không theo thứ tự và không cho phép chứa các phần tử trùng lặp. |
| **`TreeMap`** | Cài đặt của `Map`, cho phép giá trị `null` và duy trì các key theo thứ tự đã sắp xếp. |
| **`TreeSet`** | Cài đặt của `Set`, duy trì thứ tự đã sắp xếp của các phần tử và **không** cho phép giá trị `null`. |
