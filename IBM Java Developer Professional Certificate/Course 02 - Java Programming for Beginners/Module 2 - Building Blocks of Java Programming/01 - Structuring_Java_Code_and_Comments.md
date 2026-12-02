# Structuring Java Code and Comments

Tài liệu tóm tắt nội dung bài học về cấu trúc mã nguồn và ghi chú (comments) trong Java.

---

## 1. Comments trong Java (Ghi chú code)

Comments là các ghi chú trong mã nguồn **không được JVM thực thi**, dùng để giải thích logic, ngữ cảnh và hỗ trợ bảo trì, làm việc nhóm.

### 3 Loại Comments:
1. **Single-line comment (Một dòng):**
   - Bắt đầu bằng `//`. Bỏ qua toàn bộ nội dung sau dấu `//` trên dòng đó.
   ```java
   // Khai báo biến lưu trữ giá trị
   int number = 10;
   ```
2. **Multi-line comment (Nhiều dòng):**
   - Bắt đầu bằng `/*` và kết thúc bằng `*/`. Có thể dùng cho nhiều dòng hoặc đặt ngay sau câu lệnh.
   ```java
   /*
    * Ghi chú khối code phức tạp
    * hoặc giải thích chi tiết nhiều dòng
    */
   int sum = 0; /* Lưu tổng các số */
   ```
3. **Documentation comment (Javadoc):**
   - Bắt đầu bằng `/**` và kết thúc bằng `*/`. Dùng để sinh tài liệu API tự động qua công cụ Javadoc.
   - Hỗ trợ các thẻ (tags) như `@param`, `@return`, `@throws`.
   ```java
   /**
    * Tính bình phương của một số nguyên.
    * 
    * @param number Số nguyên cần tính bình phương
    * @return Giá trị bình phương của số đầu vào
    */
   public int square(int number) {
       return number * number;
   }
   ```

---

## 2. Cấu trúc tổ chức mã nguồn Java (Code Structure)

### 2.1. Packages
- Dùng để gom nhóm các lớp (`class`) và giao diện (`interface`) có liên quan lại với nhau.
- Tránh xung đột tên (naming conflicts) và quản lý project quy mô lớn.
- Khai báo bằng từ khóa `package` ở **dòng đầu tiên** của file:
  ```java
  package com.example.library;
  ```
- **Quy tắc thư mục:** Cấu trúc thư mục file hệ thống phải khớp hoàn toàn với package.  
  Ví dụ: `src/com/example/library/Book.java`.

### 2.2. Import Statements
- Dùng để sử dụng các class/interface từ package khác hoặc từ Java Core API (`java.util`, `java.io`, ...).
- Đặt ngay sau khai báo `package` và trước khai báo `class`:
  ```java
  package com.example.library;

  import java.util.ArrayList;
  import java.util.List;
  ```

### 2.3. Classes & Naming Conventions
- Trong Java, mọi code đều nằm trong `class`. Class là bản thiết kế (blueprint) để tạo đối tượng (objects).
- **Quy tắc đặt tên file:** Mỗi `public class` phải nằm trong file `.java` có tên trùng khớp chính xác 100% với tên class (ví dụ: `public class Book` -> file `Book.java`).
- Naming convention:
  - **Class:** Viết hoa chữ cái đầu mỗi từ (PascalCase) — ví dụ: `Book`, `LibraryManager`.
  - **Methods & Variables:** Viết theo kiểu lạc đà (camelCase) — ví dụ: `calculatePrice()`, `totalAmount`.

### 2.4. Entry Point (`main` method)
- Điểm khởi chạy của chương trình Java:
  ```java
  public static void main(String[] args) {
      // Code khởi chạy ứng dụng
  }
  ```

---

## 3. Best Practices cho người mới bắt đầu

1. **Đặt tên có ý nghĩa (Meaningful Names):**
   - Đặt tên class, biến, hàm rõ ràng theo đúng chức năng (ví dụ: dùng `Customer` thay vì `C1`).
2. **Tổ chức cấu trúc logic (Organized Codebase):**
   - Phân chia các package và thư mục theo module chức năng (ví dụ: module `auth`, `order`, `product`).
3. **Comment thông minh, tránh hiển nhiên (Comment Wisely):**
   - Giải thích lý do (**WHY**) tại sao code lại làm vậy, không lặp lại cái hiển nhiên (**WHAT**) mà code đã tự nói lên (tránh `i++; // tăng i thêm 1`).
4. **Format code đồng nhất (Consistent Formatting):**
   - Giữ chuẩn thụt dòng (indentation), khoảng trắng và vị trí ngoặc nhọn `{}`.
5. **Hiểu luồng thực thi (Flow of Execution):**
   - Luồng chạy trong method tuân theo nguyên tắc tuần tự từ trên xuống dưới (top-to-bottom), bắt đầu từ `main()`.
