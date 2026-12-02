# Glossary: Building Blocks of Java Programming

Bảng thuật ngữ chuyên ngành (A–Z) thuộc **Module 2: Building Blocks of Java Programming**.

| Thuật ngữ (Term) | Định nghĩa (Definition) |
| :--- | :--- |
| **Abstract class** | Lớp trừu tượng — lớp không thể khởi tạo trực tiếp thành đối tượng (instantiate), chỉ dùng để các lớp con kế thừa (subclass). |
| **Abstraction** | Tính trừu tượng — khái niệm ẩn đi chi tiết triển khai bên trong và chỉ phơi bày các tính năng cốt lõi cần thiết. |
| **ArrayList** | Lớp triển khai của giao diện `List` trong Java, cho phép thay đổi kích thước linh hoạt (resizable). |
| **break statement** | Câu lệnh dùng để thoát ngay lập tức khỏi vòng lặp (`for`, `while`, `do-while`) hoặc câu lệnh `switch`. |
| **catch block** | Khối code dùng để bắt và xử lý các ngoại lệ (exceptions) được ném ra từ khối `try`. |
| **charAt method** | Phương thức của `String` trả về ký tự tại một vị trí chỉ mục (index) cụ thể. |
| **Checked exception** | Ngoại lệ bắt buộc phải được xử lý bằng `try-catch` hoặc khai báo ném tiếp bằng từ khóa `throws` tại thời điểm biên dịch. |
| **Child class** | Lớp con — lớp kế thừa thuộc tính và phương thức từ một lớp khác (Parent class). |
| **Clarity** | Tính rõ ràng — lợi ích của comment giúp làm sáng tỏ các đoạn logic phức tạp, giúp người đọc dễ hiểu code hơn. |
| **Class** | Bản thiết kế (blueprint) để tạo đối tượng, chứa các thuộc tính (attributes) và phương thức (methods) định nghĩa hành vi. |
| **Class attribute** | Biến được khai báo bên trong một class, dùng để lưu trữ dữ liệu của đối tượng. |
| **Collaboration** | Cộng tác nhóm — lợi ích của comment giúp các thành viên trong nhóm hiểu rõ công việc và mã nguồn của nhau. |
| **Comment** | Ghi chú trong mã nguồn không được chương trình thực thi, dùng để giải thích, làm rõ hoặc chú thích code cho lập trình viên. |
| **Constructor** | Phương thức đặc biệt trong class dùng để khởi tạo các đối tượng mới. |
| **continue statement** | Câu lệnh bỏ qua phần còn lại của lần lặp hiện tại và chuyển sang lần lặp tiếp theo của vòng lặp. |
| **Documentation comment** | Comment tài liệu (`/** ... */`), dùng để sinh tài liệu API tự động thông qua các công cụ như Javadoc. |
| **do-while loop** | Vòng lặp thực thi khối code **ít nhất một lần** trước khi kiểm tra điều kiện lặp. |
| **Encapsulation** | Tính đóng gói — nguyên lý giới hạn quyền truy cập vào các chi tiết bên trong của class và chỉ cung cấp những phần cần thiết ra ngoài. |
| **Entry point** | Điểm khởi đầu của một ứng dụng Java, thường là phương thức `main`. |
| **equals method** | Phương thức dùng để so sánh giá trị bằng nhau giữa hai chuỗi (`String`) hoặc hai đối tượng. |
| **Exception** | Ngoại lệ — sự kiện xảy ra làm gián đoạn luồng thực thi bình thường của chương trình. |
| **extends keyword** | Từ khóa được một class sử dụng để khai báo kế thừa từ một class khác. |
| **final keyword** | Từ khóa dùng để khai báo hằng số, ngăn không cho ghi đè phương thức (method overriding) hoặc ngăn kế thừa (inheritance). |
| **Folder structure for packages** | Cấu trúc thư mục trên hệ thống tệp tin bắt buộc phải khớp với khai báo `package` trong mã nguồn. |
| **for loop** | Vòng lặp thực thi một khối code với số lần lặp xác định trước. |
| **Garbage collection** | Bộ thu gom rác — tiến trình tự động giải phóng bộ nhớ của Java bằng cách thu hồi các đối tượng không còn được sử dụng. |
| **implements keyword** | Từ khóa được một class sử dụng để khai báo việc triển khai một hoặc nhiều `interface`. |
| **Import statement** | Câu lệnh `import` dùng để đưa các class từ package khác vào sử dụng trong file mã nguồn Java hiện tại. |
| **Inheritance** | Tính kế thừa — cơ chế cho phép một class tiếp nhận các thuộc tính và phương thức từ một class khác. |
| **Interface** | Giao diện — tập hợp các phương thức trừu tượng (bản hợp đồng) mà một class có thể triển khai (`implements`). |
| **length method** | Phương thức trả về độ dài (số lượng ký tự) của một chuỗi (`length()`) hoặc số phần tử của mảng (`length`). |
| **List** | Một tập hợp (collection) có thứ tự, cho phép chứa phần tử trùng lặp và hỗ trợ truy xuất theo chỉ mục (index). |
| **main class** | Lớp trong ứng dụng Java chứa phương thức `main`, đóng vai trò là điểm khởi chạy (entry point). |
| **Maintenance** | Bảo trì — lợi ích của comment giúp cung cấp ngữ cảnh, hỗ trợ hiểu lại mã nguồn dễ dàng khi cần sửa đổi/nâng cấp sau này. |
| **Math class** | Lớp tích hợp sẵn trong Java cung cấp các hàm toán học như `sqrt`, `pow`, `abs`. |
| **Method** | Phương thức (hàm) được định nghĩa bên trong một class để thực hiện một hành động cụ thể. |
| **Method signature** | Chữ ký phương thức — định danh duy nhất của một method, bao gồm **tên method** và **danh sách tham số**. |
| **Multi-line comment** | Ghi chú trải dài trên nhiều dòng (`/* ... */`). |
| **nextInt method** | Phương thức của lớp `Scanner` dùng để đọc dữ liệu đầu vào kiểu số nguyên (`int`). |
| **nextLine method** | Phương thức của lớp `Scanner` dùng để đọc toàn bộ một dòng văn bản đầu vào. |
| **null keyword** | Từ khóa biểu thị sự vắng mặt của giá trị (chưa trỏ tới đối tượng nào) trong một biến tham chiếu. |
| **Object** | Đối tượng — một thể hiện (instance) cụ thể của class, đại diện cho thực thể có thuộc tính và hành vi riêng. |
| **Object instantiation** | Quá trình khởi tạo một thể hiện (instance) của class bằng từ khóa `new`. |
| **Overloading** | Nạp chồng phương thức — định nghĩa nhiều phương thức có **cùng tên** nhưng **khác danh sách tham số**. |
| **Override** | Ghi đè phương thức — định nghĩa lại một phương thức ở lớp con để thay thế hành vi phương thức tương ứng của lớp cha. |
| **Package** | Cơ chế gom nhóm các class và interface liên quan với nhau nhằm tránh xung đột tên và dễ quản lý dự án lớn. |
| **Package declaration** | Câu lệnh sử dụng từ khóa `package` ở dòng đầu tiên của file mã nguồn Java để định nghĩa package cho file đó. |
| **Parameter** | Tham số — biến được truyền vào method để cung cấp giá trị đầu vào. |
| **Parent class** | Lớp cha — lớp được một lớp khác mở rộng/kế thừa (`extends`). |
| **parseDouble method** | Phương thức chuyển đổi một chuỗi (`String`) sang số thực `double`. |
| **parseInt method** | Phương thức chuyển đổi một chuỗi (`String`) sang số nguyên `int`. |
| **Polymorphism** | Tính đa hình — khái niệm cho phép một đối tượng có thể thể hiện dưới nhiều hình thái khác nhau, thường thông qua method overriding và overloading. |
| **Private access modifier** | Bổ từ truy cập `private` — giới hạn quyền truy cập thành phần (biến/hàm) chỉ trong nội bộ chính class đó. |
| **Public access modifier** | Bổ từ truy cập `public` — cho phép class, method hoặc biến có thể được truy cập từ bất kỳ đâu trong ứng dụng. |
| **Random class** | Lớp dùng để sinh ra các số ngẫu nhiên. |
| **replace method** | Phương thức thay thế các chuỗi con xuất hiện trong một `String` bằng chuỗi khác. |
| **return type** | Kiểu dữ liệu của giá trị mà một method trả về sau khi thực thi. |
| **Scanner class** | Lớp dùng để nhận và đọc dữ liệu đầu vào từ người dùng (bàn phím, file...). |
| **Single-line comment** | Ghi chú trên một dòng (`//`), chỉ áp dụng cho phần văn bản đứng sau nó trên cùng dòng đó. |
| **Source file naming** | Quy tắc đặt tên file mã nguồn: mỗi `public class` phải nằm trong file riêng có tên trùng khớp chính xác với tên class kèm đuôi `.java`. |
| **split method** | Phương thức tách một chuỗi thành mảng các chuỗi con dựa trên một ký tự/chuỗi phân cách (delimiter). |
| **Static method** | Phương thức tĩnh thuộc về chính class thay vì một đối tượng cụ thể, có thể gọi trực tiếp mà không cần khởi tạo đối tượng. |
| **Static variable** | Biến tĩnh thuộc về class (dùng chung cho mọi thể hiện của class) thay vì thuộc về từng đối tượng riêng lẻ. |
| **String** | Chuỗi các ký tự đại diện cho dữ liệu dạng văn bản. |
| **substring method** | Phương thức trích xuất một phần của chuỗi dựa trên các chỉ mục (index) chỉ định. |
| **super keyword** | Từ khóa dùng để tham chiếu trực tiếp đến lớp cha (parent class) của đối tượng hiện tại. |
| **System.out.println** | Phương thức dùng để in dữ liệu đầu ra ra màn hình console kèm ký tự xuống dòng. |
| **this keyword** | Từ khóa dùng để tham chiếu đến chính thể hiện (instance) hiện tại của class. |
| **throw keyword** | Từ khóa dùng để chủ động (thủ công) ném ra một ngoại lệ (exception). |
| **throws keyword** | Từ khóa đặt trong chữ ký phương thức để khai báo rằng phương thức đó có thể ném ra các ngoại lệ. |
| **toLowerCase method** | Phương thức chuyển đổi toàn bộ các ký tự trong chuỗi thành chữ thường. |
| **toUpperCase method** | Phương thức chuyển đổi toàn bộ các ký tự trong chuỗi thành chữ hoa. |
| **try block** | Khối code bao bọc các đoạn lệnh có nguy cơ phát sinh ngoại lệ để kiểm tra và bắt lỗi. |
| **Unchecked exception** | Ngoại lệ không bắt buộc phải xử lý tường minh bằng `try-catch` hay khai báo `throws` (thường xảy ra lúc runtime). |
| **while loop** | Vòng lặp tiếp tục thực thi khối lệnh miễn là điều kiện kiểm tra vẫn đúng (`true`). |
