# Glossary: Introduction to Java Environment and Ecosystem (Module 1)

Bảng tra cứu thuật ngữ chuyên ngành Java chuẩn xác (Anh - Việt) được sử dụng trong Module 1:

| Thuật ngữ (English) | Định nghĩa & Ý nghĩa kỹ thuật |
| :--- | :--- |
| **Abstract class** | Lớp trừu tượng; không thể khởi tạo trực tiếp đối tượng (`new`), dùng làm lớp cha để các lớp con kế thừa và bắt buộc cài đặt các phương thức trừu tượng. |
| **Abstract method** | Phương thức trừu tượng; chỉ có phần khai báo tên/tham số/kiểu trả về mà không có thân hàm (body), lớp con phải override. |
| **Access modifier** | Từ khóa chỉ định phạm vi truy cập và tầm nhìn của class, method hoặc biến (`public`, `private`, `protected`, default/package-private). |
| **Annotation** | Thẻ siêu dữ liệu (metadata tag) bắt đầu bằng `@` (ví dụ `@Override`), cung cấp chỉ dẫn cho compiler hoặc JVM xử lý tại runtime. |
| **Application Programming Interface (API)** | Giao diện lập trình ứng dụng; tập hợp các quy tắc và công cụ cho phép các hệ thống phần mềm giao tiếp với nhau. |
| **Applet** | Ứng dụng Java nhỏ được thiết kế để nhúng và chạy trong trình duyệt web (công nghệ cũ). |
| **Argument** | Đối số; giá trị thực tế được truyền vào hàm/phương thức khi gọi hàm. |
| **Array** | Mảng; cấu trúc dữ liệu lưu trữ một tập hợp phần tử có cùng kiểu dữ liệu, kích thước cố định và nằm ở các ô nhớ liền kề. |
| **Autoboxing** | Cơ chế tự động chuyển đổi kiểu dữ liệu nguyên thủy (primitive) sang đối tượng Wrapper tương ứng (ví dụ: `int` $\rightarrow$ `Integer`). |
| **Boolean** | Kiểu dữ liệu logic chỉ nhận 1 trong 2 giá trị: `true` hoặc `false`. |
| **Break statement** | Câu lệnh điều khiển dùng để thoát ra khỏi vòng lặp hoặc cấu trúc `switch-case` ngay lập tức. |
| **Bytecode** | Mã nhị phân trung gian độc lập nền tảng được trình biên dịch `javac` sinh ra (`.class`), được thực thi bởi JVM. |
| **Casting / Type casting** | Ép kiểu; chuyển đổi kiểu dữ liệu này sang kiểu dữ liệu khác. |
| **Catch block** | Khối lệnh dùng để bắt và xử lý ngoại lệ trong cấu trúc `try-catch`. |
| **Checked exception** | Ngoại lệ phải được khai báo trong chữ ký phương thức (`throws`) hoặc xử lý trong khối `try-catch` tại thời điểm biên dịch. |
| **Class** | Khuôn mẫu/Bản thiết kế (blueprint) định nghĩa trạng thái (thuộc tính/fields) và hành vi (phương thức/methods) của đối tượng. |
| **ClassLoader** | Thành phần của JRE chịu trách nhiệm tải động các file bytecode `.class` vào bộ nhớ JVM khi cần. |
| **Constructor** | Hàm khởi tạo đặc biệt được gọi khi một đối tượng được tạo ra từ class, dùng để thiết lập giá trị ban đầu. |
| **Continue statement** | Câu lệnh bỏ qua lần lặp hiện tại và chuyển ngay sang lần lặp tiếp theo của vòng lặp. |
| **Data encapsulation** | Tính đóng gói; kỹ thuật bảo vệ dữ liệu bên trong bằng cách ẩn dữ liệu và chỉ cho phép thao tác thông qua phương thức (getter/setter). |
| **Data hiding** | Khái niệm ẩn dữ liệu bằng cách đặt biến là `private`, chỉ cho phép truy cập qua phương thức `public` để đảm bảo tính an toàn. |
| **Deque (Double-ended queue)** | Hàng đợi 2 đầu; cấu trúc dữ liệu cho phép thêm và xóa phần tử ở cả hai đầu. |
| **Do-while loop** | Vòng lặp luôn thực thi khối lệnh ít nhất một lần trước khi kiểm tra điều kiện lặp. |
| **Dynamic binding** | Cơ chế liên kết động; xác định phương thức nào được gọi tại thời điểm chạy (runtime) thay vì biên dịch. |
| **Enumeration (enum)** | Kiểu dữ liệu đặc biệt dùng để định nghĩa một tập hợp các hằng số có tên cố định. |
| **Exception** | Ngoại lệ; sự kiện bất thường làm gián đoạn luồng thực thi bình thường của chương trình. |
| **Exception handling** | Cơ chế lập trình (`try-catch-finally-throw-throws`) nhằm bắt và xử lý lỗi runtime, giúp chương trình không bị crash đột ngột. |
| **Explicit casting** | Ép kiểu tường minh; lập trình viên phải chủ động chỉ định kiểu dữ liệu đích (ví dụ: `(int) 3.14`). |
| **Extends keyword** | Từ khóa chỉ định mối quan hệ kế thừa trong Java, cho phép lớp con kế thừa lớp cha. |
| **Final class** | Lớp không thể bị kế thừa hoặc mở rộng bởi bất kỳ lớp nào khác (ví dụ: `java.lang.String`). |
| **Final keyword** | Từ khóa dùng để tạo hằng số (biến không đổi), ngăn chặn override method, hoặc ngăn kế thừa class. |
| **Finally block** | Khối lệnh luôn luôn được thực thi sau `try-catch`, bất kể có ngoại lệ xảy ra hay không (thường dùng dọn dẹp tài nguyên). |
| **Float** | Kiểu dữ liệu số thực dấu phẩy động độ chính xác đơn (32-bit). |
| **For loop** | Cấu trúc vòng lặp với điều kiện và bước nhảy xác định, thường dùng duyệt dải giá trị. |
| **Garbage collection (GC)** | Tiến trình tự động dọn dẹp và thu hồi các vùng nhớ của các đối tượng không còn được tham chiếu để tránh rò rỉ RAM. |
| **Generic class** | Lớp tổng quát; cho phép làm việc với nhiều kiểu dữ liệu khác nhau thông qua tham số kiểu (type parameters `<T>`). |
| **HashMap** | Cấu trúc dữ liệu lưu trữ theo cặp Key-Value, cho phép truy xuất dữ liệu cực nhanh dựa trên khóa (hashing). |
| **Heap memory** | Vùng nhớ lưu trữ các đối tượng (objects) được cấp phát động tại runtime. |
| **If-else statement** | Cấu trúc rẽ nhánh điều khiển thực thi khối mã dựa trên biểu thức điều kiện Boolean. |
| **Immutable object** | Đối tượng bất biến; trạng thái của đối tượng không thể bị thay đổi sau khi khởi tạo (ví dụ: `String`). |
| **Import statement** | Câu lệnh dùng để import các package hoặc class vào file mã nguồn Java. |
| **Inheritance** | Tính kế thừa; cơ chế cho phép class con tái sử dụng và mở rộng thuộc tính, phương thức của class cha. |
| **Interface** | Bản giao ước trừu tượng định nghĩa các phương thức mà các class triển khai (implement) bắt buộc phải viết mã cụ thể. |
| **Iterator** | Đối tượng dùng để duyệt tuần tự qua các phần tử của một Collection. |
| **Java Archive (JAR)** | Định dạng file nén chứa tập hợp các file bytecode `.class` và tài nguyên của ứng dụng Java. |
| **Java Development Kit (JDK)** | Bộ công cụ phát triển phần mềm Java hoàn chỉnh, gồm trình biên dịch `javac`, JRE và các công cụ tiện ích. |
| **Java Runtime Environment (JRE)** | Môi trường cung cấp JVM và các thư viện chuẩn để chạy các ứng dụng Java. |
| **Java Virtual Machine (JVM)** | Máy ảo đọc và thực thi bytecode Java, chịu trách nhiệm chính tạo nên tính độc lập nền tảng. |
| **List** | Collection duy trì thứ tự chèn của các phần tử và cho phép chứa các phần tử trùng lặp (duplicate). |
| **Local variable** | Biến cục bộ; khai báo bên trong hàm/khối lệnh và chỉ có phạm vi sử dụng bên trong khối đó. |
| **Loop** | Vòng lặp; cấu trúc lặp đi lặp lại một khối lệnh khi điều kiện còn thỏa mãn. |
| **Method** | Phương thức; khối lệnh thực hiện một tác vụ cụ thể khi được gọi. |
| **Method overloading** | Nạp chồng phương thức; nhiều phương thức trong cùng một class có cùng tên nhưng khác nhau về danh sách tham số. |
| **Method overriding** | Ghi đè phương thức; lớp con định nghĩa lại phần triển khai của phương thức đã có ở lớp cha. |
| **Multithreading** | Đa luồng; kỹ thuật cho phép nhiều luồng chạy đồng thời trong cùng một ứng dụng. |
| **Mutable object** | Đối tượng có thể thay đổi trạng thái/nội dung sau khi được tạo ra (ví dụ: `StringBuilder`). |
| **Nested class** | Lớp lồng; một class được định nghĩa bên trong phạm vi của một class khác. |
| **NullPointerException** | Ngoại lệ runtime kinh điển xảy ra khi chương trình cố gắng truy cập thành viên của một biến tham chiếu đang trỏ tới `null`. |
| **Object** | Thể hiện cụ thể (instance) của một class, đóng gói cả dữ liệu (fields) và hành vi (methods). |
| **Package** | Cơ chế phân nhóm (namespace) các class và interface có liên quan lại với nhau để dễ quản lý và tránh xung đột tên. |
| **Polymorphism** | Tính đa hình; khả năng một đối tượng có thể nhận nhiều hình thái khác nhau khi thực thi hành động. |
| **Primitive data type** | Kiểu dữ liệu nguyên thủy cơ bản trong Java: `byte`, `short`, `int`, `long`, `float`, `double`, `char`, `boolean`. |
| **Recursion** | Đệ quy; kỹ thuật một phương thức tự gọi lại chính nó để giải quyết bài toán nhỏ hơn. |
| **Reflection** | Khả năng của chương trình tự soi chiếu và thao tác với cấu trúc của chính nó tại runtime. |
| **Serialization** | Tuần tự hóa; chuyển đổi trạng thái của đối tượng thành luồng byte để lưu trữ hoặc truyền qua mạng. |
| **Stack memory** | Vùng nhớ lưu trữ các khung gọi hàm (stack frames), địa chỉ trả về và các biến cục bộ. |
| **Static method** | Phương thức tĩnh thuộc về class chứ không phụ thuộc vào bất kỳ đối tượng cụ thể nào, gọi trực tiếp qua tên class. |
| **String** | Chuỗi ký tự; được biểu diễn dưới dạng đối tượng bất biến (immutable object) trong Java. |
| **Super keyword** | Từ khóa tham chiếu trực tiếp đến lớp cha của đối tượng hiện tại. |
| **Synchronized block** | Khối đồng bộ hóa; đảm bảo tính an toàn đa luồng (thread safety) bằng cách chỉ cho phép 1 luồng thực thi tại một thời điểm. |
| **Thread** | Luồng thực thi; tiến trình con gọn nhẹ chạy đồng thời bên trong một chương trình. |
| **Try-catch block** | Cấu trúc bắt lỗi ngoại lệ để xử lý luồng thay thế, không làm dừng chương trình đột ngột. |
| **Variable** | Vùng nhớ được đặt tên để lưu trữ dữ liệu trong chương trình. |
| **Wrapper class** | Các class bao bọc (như `Integer`, `Double`, `Boolean`) để chuyển kiểu dữ liệu nguyên thủy thành đối tượng. |
| **While loop** | Vòng lặp kiểm tra điều kiện trước, tiếp tục chạy khối lệnh chừng nào điều kiện còn đúng (`true`). |
