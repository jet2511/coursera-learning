# Using Queues in Java

> Video, 4:39 — Module 3: Working with Collections in Java

## Mục tiêu sau video
- Định nghĩa được **queue** và liệt kê các đặc điểm của nó.
- Mô tả chi tiết hoạt động của queue.
- Nêu được các trường hợp sử dụng queue.

## Queue trong Java
- **Queue** là collection các phần tử với hai thao tác chính:
  - **Enqueue**: thêm item vào **cuối** queue (dùng `offer()`).
  - **Dequeue**: xoá item ở **đầu** queue (dùng `poll()`).
- Hoạt động theo nguyên tắc **FIFO — First In First Out**: phần tử thêm vào đầu tiên được lấy ra đầu tiên.
- Queue **tự co giãn** khi thêm/xoá phần tử.
- Khác với array: **chỉ truy cập được phần tử ở đầu**, không truy cập ngẫu nhiên theo index.
- `Queue` là **interface** thuộc **Java Collections Framework**.

## Các thao tác cơ bản

| Thao tác | Method | Mô tả |
|---|---|---|
| Enqueue | `queue.offer(item)` | Thêm phần tử vào cuối queue |
| Dequeue | `queue.poll()` | Lấy và xoá phần tử đầu queue |
| Xem đầu | `queue.peek()` | Xem phần tử đầu mà không xoá |
| In queue | `System.out.println(queue)` | Hiển thị trạng thái hiện tại |

## Ví dụ code trong video — hàng đợi trái cây

```java
import java.util.LinkedList;
import java.util.Queue;

public class QueueExample {
    public static void main(String[] args) {
        Queue<String> queue = new LinkedList<>();

        queue.offer("Apple");   // enqueue
        queue.offer("Banana");
        queue.offer("Cherry");
        System.out.println("Queue: " + queue);

        queue.poll();           // dequeue — bỏ "Apple"
        System.out.println("Queue after dequeue: " + queue);
    }
}
```

## Ví dụ thực tế — hàng đợi khách hàng

```java
import java.util.LinkedList;
import java.util.Queue;

public class CustomerQueueExample {
    public static void main(String[] args) {
        Queue<String> customerQueue = new LinkedList<>();

        customerQueue.offer("Customer1");
        customerQueue.offer("Customer2");
        customerQueue.offer("Customer3");
        System.out.println("Current customer queue: " + customerQueue);

        customerQueue.poll();   // phục vụ Customer1
        System.out.println("Customer queue after serving one: " + customerQueue);

        customerQueue.poll();   // phục vụ Customer2
        System.out.println("Final customer queue: " + customerQueue); // Customer3
    }
}
```

> Khách đến trước được phục vụ trước — đúng nguyên tắc FIFO.

## Trường hợp sử dụng
- **Scheduling tác vụ** trong hệ điều hành: xử lý theo thứ tự đến.
- **Print spooling**: công việc in được xếp hàng và xử lý lần lượt.
- **Breadth-First Search (BFS)**: duyệt node theo từng tầng trong thuật toán đồ thị.
- **Xử lý dữ liệu thời gian thực**: luồng dữ liệu trong chat server, sàn giao dịch chứng khoán.

## Kết luận
Queue là collection trong JCF hoạt động theo FIFO: `offer()` thêm vào cuối, `poll()` lấy và xoá ở đầu. Queue co giãn động, chỉ truy cập được phần tử đầu (không truy cập ngẫu nhiên như array). Dùng queue cho xếp lịch tác vụ, print spooling, BFS và xử lý dữ liệu thời gian thực.
