# Glossary: Robust Exception Handling

Bảng thuật ngữ về xử lý ngoại lệ (Exception Handling) trong Java, được sắp xếp theo thứ tự bảng chữ cái:

| Thuật ngữ | Giải thích |
| :--- | :--- |
| **AbstractMethodError** | Lỗi xảy ra khi ứng dụng cố gắng gọi trực tiếp một phương thức trừu tượng (abstract method). |
| **AccessControlException** | Ngoại lệ bảo mật xảy ra khi một thao tác không được phép thực hiện do thiếu quyền. |
| **ArithmeticException** | Unchecked exception xảy ra khi có điều kiện toán học bất thường, như chia cho `0`. |
| **ArrayIndexOutOfBoundsException** | Unchecked exception được ném ra khi truy cập mảng với chỉ số (index) không hợp lệ. |
| **AssertionError** | Lỗi xảy ra khi một câu lệnh `assert` thất bại, thường dùng trong quá trình debug. |
| **Break statement** | Câu lệnh dùng để thoát khỏi vòng lặp hoặc `switch` ngay lập tức khi được thực thi. |
| **Catch block** | Khối code dùng để bắt và xử lý ngoại lệ nếu nó xảy ra trong khối `try` trước đó. |
| **Checked exception** | Ngoại lệ bắt buộc phải xử lý lúc biên dịch (compile-time) bằng `try-catch` hoặc khai báo với `throws`. |
| **ClassCastException** | Unchecked exception xảy ra khi ép kiểu (cast) một đối tượng sang một class không tương thích. |
| **ClassNotFoundException** | Checked exception xảy ra khi ứng dụng cố gắng load một class theo tên nhưng không tìm thấy. |
| **CloneNotSupportedException** | Checked exception xảy ra khi gọi `clone()` trên đối tượng không implement interface `Cloneable`. |
| **ConcurrentModificationException** | Unchecked exception xảy ra khi một collection bị thay đổi cấu trúc trong lúc đang được duyệt (iterate). |
| **Continue statement** | Câu lệnh bỏ qua phần còn lại của lần lặp hiện tại và chuyển sang lần lặp tiếp theo. |
| **Custom exception** | Class ngoại lệ do người dùng tự định nghĩa bằng cách kế thừa `Exception` hoặc `RuntimeException`. |
| **Deadlock** | Tình trạng hai hoặc nhiều luồng (thread) bị khóa vĩnh viễn vì mỗi luồng đều chờ luồng kia nhả tài nguyên. |
| **Default exception handler** | Cơ chế mặc định của Java runtime để xử lý ngoại lệ chưa được bắt bằng cách in ra stack trace. |
| **Do-while loop** | Vòng lặp thực thi khối code ít nhất một lần trước khi kiểm tra điều kiện lặp. |
| **EOFException** | Checked exception xảy ra khi gặp cuối file (End-of-File) bất ngờ trong quá trình đọc dữ liệu. |
| **Error** | Lớp con của `Throwable`, đại diện cho các sự cố nghiêm trọng mà ứng dụng không nên cố gắng `catch`. |
| **Exception** | Lớp con của `Throwable`, đại diện cho các tình huống bất thường mà ứng dụng có thể xử lý. |
| **Exception chaining** | Cơ chế một ngoại lệ được gây ra bởi một ngoại lệ khác, giúp giữ lại nguyên nhân gốc (cause). |
| **Exception hierarchy** | Hệ thống phân cấp ngoại lệ trong Java, trong đó mọi ngoại lệ đều bắt nguồn từ `Throwable`. |
| **Finally block** | Khối code luôn thực thi sau `try` (và `catch`), bất kể có ngoại lệ xảy ra hay không. |
| **For loop** | Vòng lặp thực thi một khối code với số lần xác định. |
| **IllegalArgumentException** | Unchecked exception xảy ra khi truyền tham số không hợp lệ vào phương thức. |
| **IllegalStateException** | Unchecked exception xảy ra khi gọi phương thức vào thời điểm trạng thái đối tượng không phù hợp. |
| **IllegalThreadStateException** | Unchecked exception xảy ra khi một thread đang ở trạng thái không phù hợp cho thao tác được yêu cầu. |
| **IndexOutOfBoundsException** | Lớp cha của các ngoại lệ xảy ra khi truy cập chỉ số ngoài phạm vi hợp lệ của mảng hoặc danh sách. |
| **Infinite loop** | Vòng lặp chạy vô hạn do thiếu điều kiện dừng hoặc điều kiện dừng bị sai. |
| **InputMismatchException** | Unchecked exception xảy ra khi dữ liệu nhập vào không khớp với kiểu dữ liệu mong đợi. |
| **InterruptedException** | Checked exception xảy ra khi một thread bị ngắt (interrupt) trong lúc đang chờ hoặc ngủ (`sleep`). |
| **Logical error** | Lỗi logic trong chương trình khiến kết quả sai nhưng không ném ra ngoại lệ. |
| **Multi-catch block** | Khối `catch` xử lý nhiều loại ngoại lệ khác nhau trong cùng một khối `catch`. |
| **NegativeArraySizeException** | Unchecked exception xảy ra khi cố gắng tạo mảng với kích thước là số âm. |
| **Nested try block** | Một khối `try` nằm bên trong một khối `try` khác để xử lý ngoại lệ chi tiết hơn. |
| **NullPointerException** | Unchecked exception xảy ra khi cố gắng truy cập phương thức hoặc thuộc tính của một đối tượng `null`. |
| **NumberFormatException** | Unchecked exception xảy ra khi chuyển đổi chuỗi sang số nhưng chuỗi không hợp lệ. |
| **OutOfMemoryError** | Lỗi xảy ra khi JVM hết bộ nhớ heap. |
| **Recursion** | Kỹ thuật lập trình trong đó một phương thức tự gọi lại chính nó để giải quyết bài toán. |
| **StackOverflowError** | Lỗi xảy ra khi call stack vượt quá giới hạn do đệ quy quá sâu hoặc đệ quy vô hạn. |
| **StringIndexOutOfBoundsException** | Unchecked exception xảy ra khi truy cập chỉ số không hợp lệ trong một chuỗi (`String`). |
| **Synchronized block** | Khối code chỉ cho phép một thread thực thi tại một thời điểm, đảm bảo an toàn luồng (thread safety). |
| **Throw keyword** | Từ khóa dùng để chủ động ném ra một ngoại lệ. |
| **Throws keyword** | Từ khóa dùng trong khai báo phương thức để chỉ định các ngoại lệ mà phương thức có thể ném ra. |
| **Try block** | Khối code chứa các câu lệnh có khả năng phát sinh ngoại lệ. |
| **Unchecked exception** | Ngoại lệ không bị kiểm tra lúc biên dịch, thường xuất phát từ lỗi lập trình. |
