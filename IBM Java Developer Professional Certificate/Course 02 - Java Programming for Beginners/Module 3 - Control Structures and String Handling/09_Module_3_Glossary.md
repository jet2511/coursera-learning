# Glossary: Control Structures and String Handling

| Term | Definition (English) | Giải thích (Tiếng Việt) |
| :--- | :--- | :--- |
| **Abstract class** | A class that cannot be instantiated and can have abstract methods. | Lớp trừu tượng, không thể khởi tạo trực tiếp và có thể chứa phương thức trừu tượng. |
| **Abstraction** | The concept of hiding implementation details and exposing functionality. | Tính trừu tượng: ẩn chi tiết cài đặt, chỉ hiển thị chức năng ra ngoài. |
| **Access modifiers** | Keywords that control the visibility of methods and variables. | Từ khóa kiểm soát phạm vi truy cập của biến và phương thức (`public`, `private`, `protected`). |
| **Annotation** | A special type of metadata that provides information about code. | Siêu dữ liệu (metadata) cung cấp thông tin bổ sung cho code (vd: `@Override`). |
| **API** | A set of functions and protocols for building and integrating applications. | Giao diện lập trình ứng dụng gồm các hàm và giao thức để xây dựng/tích hợp phần mềm. |
| **Arguments** | The actual values passed to a function or method. | Đối số: giá trị thực tế truyền vào khi gọi hàm/phương thức. |
| **Array** | A fixed-size collection of elements of the same type. | Mảng: tập hợp các phần tử cùng kiểu dữ liệu với kích thước cố định. |
| **ArrayList** | A resizable array implementation in the `java.util` package. | Mảng động có thể thay đổi kích thước trong package `java.util`. |
| **break** | A keyword that exits a loop or switch statement. | Từ khóa dùng để thoát ngay lập tức khỏi vòng lặp hoặc `switch`. |
| **BufferedReader** | A class used for efficient reading of text from input streams. | Lớp hỗ trợ đọc văn bản hiệu quả từ luồng đầu vào. |
| **charAt** | A method used to access a character at a specific index in a string. | Phương thức lấy ký tự tại một vị trí `index` cụ thể trong chuỗi. |
| **class** | A blueprint for creating objects in Java. | Bản thiết kế (khuôn mẫu) để tạo ra các đối tượng trong Java. |
| **Comparable** | An interface that allows objects to be sorted based on natural ordering. | Interface cho phép sắp xếp đối tượng theo thứ tự tự nhiên. |
| **Comparator** | An interface used for defining custom sorting logic. | Interface dùng để định nghĩa logic sắp xếp tùy chỉnh. |
| **concat** | A method that joins two strings together. | Phương thức nối hai chuỗi lại với nhau. |
| **Concatenation** | The process of combining two or more strings. | Quá trình nối hai hay nhiều chuỗi thành một chuỗi. |
| **Constructor** | A special method used to initialize objects. | Hàm tạo: phương thức đặc biệt dùng để khởi tạo đối tượng. |
| **continue** | A keyword that skips the current iteration of a loop. | Từ khóa bỏ qua lần lặp hiện tại và chuyển sang lần lặp tiếp theo. |
| **Deserialization** | The process of converting a byte stream back into an object. | Quá trình chuyển đổi luồng byte ngược lại thành đối tượng. |
| **Encapsulation** | The practice of keeping data private and providing controlled access. | Tính đóng gói: giữ dữ liệu ở trạng thái `private` và kiểm soát quyền truy cập qua getter/setter. |
| **enum** | A special class representing a fixed set of constants. | Kiểu liệt kê: lớp đặc biệt đại diện cho một tập hợp hằng số cố định. |
| **equals** | A method that checks if two strings have the same content. | Phương thức kiểm tra xem hai chuỗi có nội dung giống hệt nhau không. |
| **Exception** | An error that occurs during program execution. | Ngoại lệ: lỗi xảy ra trong quá trình chương trình đang chạy (runtime). |
| **File** | A class representing file and directory paths in Java. | Lớp đại diện cho đường dẫn tệp và thư mục trong Java. |
| **final** | A keyword used to declare constants or prevent inheritance. | Từ khóa khai báo hằng số, ngăn ghi đè phương thức hoặc ngăn kế thừa lớp. |
| **finally** | A block of code that executes after `try-catch`, whether an exception occurs or not. | Khối lệnh luôn được thực thi sau `try-catch` bất kể có ngoại lệ xảy ra hay không. |
| **Garbage collection** | The automatic process of reclaiming unused memory. | Cơ chế tự động thu hồi vùng nhớ không còn được sử dụng. |
| **Generics** | A feature enabling type-safe operations on collections and classes. | Tính năng cho phép kiểm tra kiểu dữ liệu an toàn (type-safe) trên collection và class. |
| **HashMap** | A key-value pair collection in Java. | Cấu trúc dữ liệu lưu trữ theo cặp khóa - giá trị (key-value). |
| **if-else** | A conditional statement that executes different code based on conditions. | Câu lệnh điều kiện rẽ nhánh thực thi code dựa trên tính đúng/sai của điều kiện. |
| **Immutable** | A property of `String`, meaning it cannot be modified after creation. | Tính bất biến: không thể thay đổi giá trị sau khi đã khởi tạo. |
| **import** | A statement used to bring external classes or packages into a program. | Câu lệnh đưa các class hoặc package bên ngoài vào chương trình hiện tại. |
| **Inheritance** | The mechanism of acquiring properties from a parent class. | Tính kế thừa: cơ chế lớp con thừa hưởng thuộc tính và phương thức từ lớp cha. |
| **InputStream** | A class used for reading byte streams. | Lớp dùng để đọc dữ liệu dạng luồng byte. |
| **Instance method** | A method associated with an instance of a class, requiring an object to be invoked. | Phương thức gắn với đối tượng cụ thể, cần tạo object để gọi. |
| **interface** | A contract that a class can implement, defining method signatures. | Giao diện (bản hợp đồng) định nghĩa các chữ ký phương thức để class triển khai. |
| **java.io** | A package that handles input and output operations. | Package xử lý các thao tác nhập/xuất (file, stream). |
| **java.lang** | A built-in package that contains fundamental Java classes. | Package cốt lõi mặc định chứa các lớp cơ bản (`String`, `Math`, `System`). |
| **java.net** | A package that provides networking capabilities. | Package cung cấp các tính năng lập trình mạng. |
| **java.sql** | A package used for database connectivity. | Package dùng để kết nối và thao tác với cơ sở dữ liệu. |
| **java.time** | A package introduced in Java 8 for modern date and time handling. | Package (từ Java 8) xử lý ngày và giờ hiện đại. |
| **java.util** | A package that provides utility classes for data structures and algorithms. | Package cung cấp các lớp tiện ích cho cấu trúc dữ liệu và thuật toán. |
| **JDBC** | An API for database interaction. | API chuẩn của Java để tương tác với cơ sở dữ liệu. |
| **join** | A method that combines elements of an array into a single string. | Phương thức ghép các phần tử của mảng thành một chuỗi duy nhất. |
| **Lambda** | A concise way to represent anonymous functions introduced in Java 8. | Biểu thức ngắn gọn đại diện cho hàm ẩn danh (từ Java 8). |
| **length** | A method that returns the number of characters in a string. | Phương thức trả về tổng số ký tự trong chuỗi. |
| **Loop** | A control structure that repeats a block of code. | Cấu trúc điều khiển lặp lại một khối lệnh nhiều lần. |
| **Method** | A block of code that performs a specific task in a class. | Phương thức: khối code thực hiện một tác vụ cụ thể bên trong một class. |
| **Method signature** | The combination of a method name and parameter list that defines a method. | Chữ ký phương thức: gồm tên phương thức và danh sách tham số. |
| **Module** | A feature introduced in Java 9 for better dependency management. | Tính năng (từ Java 9) giúp quản lý các thành phần phụ thuộc tốt hơn. |
| **new** | A keyword used to create a new object explicitly. | Từ khóa dùng để khởi tạo một đối tượng mới. |
| **Object** | An instance of a class containing state and behavior. | Đối tượng: một thể hiện cụ thể của class chứa trạng thái và hành vi. |
| **Optional** | A container object introduced in Java 8 to handle null values safely. | Lớp bao bọc (từ Java 8) giúp xử lý giá trị `null` an toàn. |
| **OutputStream** | A class used for writing byte streams. | Lớp dùng để ghi dữ liệu dạng luồng byte. |
| **Overloading** | The process of defining multiple methods with the same name but different parameters. | Nạp chồng: định nghĩa nhiều phương thức cùng tên nhưng khác tham số. |
| **Package** | A namespace that groups related classes together. | Không gian tên (namespace) dùng để nhóm các class liên quan lại với nhau. |
| **Parameters** | The inputs provided to a function or method. | Tham số: biến đầu vào được khai báo trong định nghĩa hàm/phương thức. |
| **Polymorphism** | The ability of different classes to be treated as instances of the same class. | Tính đa hình: khả năng các đối tượng khác nhau có thể được xử lý qua cùng một kiểu cha. |
| **Record** | A compact class type introduced in Java 14 for immutable data storage. | Kiểu lớp rút gọn (từ Java 14) dùng để lưu trữ dữ liệu bất biến. |
| **Recursion** | A technique where a method calls itself. | Đệ quy: kỹ thuật một phương thức tự gọi lại chính nó. |
| **Reflection** | A feature allowing inspection and modification of classes at runtime. | Tính năng cho phép kiểm tra và chỉnh sửa cấu trúc class trong lúc chạy (runtime). |
| **replace** | A method that replaces a character or substring with another value. | Phương thức thay thế ký tự hoặc chuỗi con bằng giá trị mới. |
| **REST** | A web service architecture that uses HTTP requests for communication. | Kiến trúc dịch vụ web sử dụng các yêu cầu HTTP để giao tiếp. |
| **Return type** | The data type of the value returned by a function or method. | Kiểu dữ liệu của giá trị trả về từ hàm/phương thức. |
| **Scope** | The accessibility of a variable or method within a program. | Phạm vi truy cập hợp lệ của biến hoặc phương thức trong chương trình. |
| **Serialization** | The process of converting an object into a byte stream. | Quá trình chuyển đổi đối tượng thành luồng byte để lưu trữ/truyền tải. |
| **split** | A method that divides a string into parts based on a delimiter. | Phương thức tách chuỗi thành mảng các chuỗi con dựa trên ký tự phân cách. |
| **static** | A keyword used to define class-level methods and variables. | Từ khóa khai báo biến hoặc phương thức thuộc về cấp độ lớp (class-level). |
| **Static method** | A method that belongs to a class rather than an instance and can be called without creating an object. | Phương thức tĩnh thuộc về class, có thể gọi trực tiếp không cần tạo object. |
| **Stream** | A sequence of elements supporting functional-style operations. | Luồng phần tử hỗ trợ các thao tác xử lý theo phong cách lập trình hàm. |
| **String** | A sequence of characters used to represent text in Java. | Chuỗi ký tự dùng để biểu diễn văn bản trong Java. |
| **String literal** | A way to create a string by enclosing text in double quotes. | Cách tạo chuỗi trực tiếp bằng cách đặt văn bản trong dấu ngoặc kép `""`. |
| **substring** | A method that extracts a part of a string. | Phương thức trích xuất một phần chuỗi con từ chuỗi gốc. |
| **switch** | A control structure that allows multiple execution paths. | Cấu trúc điều khiển rẽ nhiều nhánh dựa trên giá trị của biểu thức. |
| **synchronized** | A keyword ensuring that only one thread can access a block of code at a time. | Từ khóa đồng bộ hóa, đảm bảo tại một thời điểm chỉ có một luồng được truy cập khối code. |
| **this** | A keyword that refers to the current object of a class. | Từ khóa tham chiếu đến chính đối tượng hiện tại của lớp. |
| **Thread** | A lightweight process enabling concurrent execution. | Luồng thực thi nhẹ cho phép chạy đa nhiệm đồng thời. |
| **throw** | A keyword used to manually trigger an exception. | Từ khóa dùng để chủ động ném ra một ngoại lệ. |
| **throws** | A declaration that a method may throw an exception. | Khai báo trên chữ ký phương thức cho biết nó có thể ném ra ngoại lệ. |
| **toLowerCase** | A method that converts all characters in a string to lowercase. | Phương thức chuyển toàn bộ ký tự trong chuỗi sang chữ thường. |
| **toUpperCase** | A method that converts all characters in a string to uppercase. | Phương thức chuyển toàn bộ ký tự trong chuỗi sang chữ hoa. |
| **trim** | A method that removes whitespace from the beginning and end of a string. | Phương thức xóa khoảng trắng thừa ở đầu và cuối chuỗi. |
| **try-catch** | A mechanism to handle exceptions gracefully using `try` and `catch` blocks. | Cơ chế bắt và xử lý ngoại lệ an toàn bằng khối `try` và `catch`. |
| **var** | A keyword introduced in Java 10 for local variable type inference. | Từ khóa (từ Java 10) tự động suy luận kiểu dữ liệu cho biến cục bộ. |
| **void** | A return type indicating a method does not return a value. | Kiểu trả về cho biết phương thức không trả về giá trị nào. |
| **volatile** | A keyword ensuring that a variable's value is always read from the main memory. | Từ khóa đảm bảo giá trị của biến luôn được đọc/ghi trực tiếp từ bộ nhớ chính. |
