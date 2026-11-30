# Software Engineering Glossary - Tóm tắt Thuật ngữ Kỹ thuật Phần mềm
*Nguồn: IBM Introduction to Software Engineering - Course 01*

---

## 1. Phương pháp luận & Quy trình phát triển phần mềm (SDLC & Methodologies)
- **SDLC (Software Development Lifecycle):** Quy trình có hệ thống để phát triển phần mềm chất lượng cao, đúng tiến độ và ngân sách dự kiến.
- **Waterfall (Thác nước):** Mô hình tuần tự; kết quả của giai đoạn này là đầu vào của giai đoạn tiếp theo.
- **V-shape model:** Mô hình mở rộng của Waterfall gồm các pha "Verification" (xác minh) và "Validation" (thẩm định) đối ứng nhau.
- **Agile:** Phương pháp lặp (iterative). Đội ngũ làm việc theo các chu kỳ ngắn (Sprints), kiểm thử diễn ra liên tục trong từng sprint, tạo ra bản mã chạy được (working code) để nhận phản hồi từ stakeholders.
- **MVP (Minimal Viable Product):** Sản phẩm khả dụng tối thiểu cung cấp bộ tính năng cơ bản nhằm xác thực các giả thuyết nghiệp vụ.
- **Release Stages:**
  - **Alpha release:** Bản hoạt động đầu tiên phát hành nội bộ cho nhóm stakeholder chọn lọc.
  - **Beta release:** Bản phát hành giới hạn bên ngoài tổ chức để thu thập phản hồi thực tế.
  - **General Availability (GA):** Bản phần mềm ổn định phát hành chính thức cho toàn bộ người dùng.

---

## 2. Tài liệu & Đặc tả yêu cầu (Requirements & Documentation)
- **URS (User Requirement Specification):** Mô tả nhu cầu nghiệp vụ và kỳ vọng từ người dùng cuối.
- **User stories:** Mô tả yêu cầu theo góc nhìn của người dùng: mục tiêu/hành động người dùng muốn thực hiện.
- **Use cases:** Mô tả chi tiết, dạng tương tác tuần tự giữa người dùng và hệ thống (hệ thống phản hồi thế nào).
- **SRS (Software Requirement Specification):** Tài liệu tổng hợp các yêu cầu chức năng và kỹ thuật cho phần mềm.
- **SysRS (System Requirement Specification):** Bao quát cả SRS cùng các yêu cầu phần cứng, bảo mật, quy định, môi trường và tiêu chí nghiệm thu.
- **SDD (Software Design Document):** Đặc tả kỹ thuật chỉ rõ cách triển khai thiết kế phần mềm (kiến trúc, phụ thuộc, giả định).
- **SOP (Standard Operating Procedure):** Quy trình hướng dẫn từng bước chuẩn hóa để thực hiện một tác vụ phức tạp trong tổ chức.

---

## 3. Kiến trúc phần mềm & Môi trường triển khai (Architecture & Deployment)
- **Software Architecture:** Bản vẽ tổng thể cấu trúc hệ thống, quy định cách các thành phần tương tác với nhau và với môi trường vận hành.
- **Mô hình Tiers / Client-Server:**
  - **2-tier (Client-Server):** Server lưu trữ, phân phối và quản lý tài nguyên/dịch vụ gửi tới Client.
  - **3-tier:** Chia thành 3 tầng logic/vật lý: Tầng trình bày (Presentation/UI), tầng xử lý nghiệp vụ (Middle/Application tier), tầng dữ liệu (Data tier).
- **Patterns Kiến trúc:**
  - **Component-based Architecture:** Phân rã thiết kế thành các component độc lập, liên kết lỏng lẻo (loose coupling).
  - **Microservices:** Chia ứng dụng thành nhiều dịch vụ nhỏ độc lập, triển khai riêng biệt theo từng miền chức năng.
  - **SOA (Service-Oriented Architecture):** Kiến trúc hướng dịch vụ, các dịch vụ giao tiếp qua mạng bằng giao thức truyền thông chuẩn.
  - **Event-driven:** Kiến trúc hướng sự kiện, gồm bên tạo sự kiện (Producer), bộ định tuyến (Event Router) và bên tiêu thụ (Consumer).
  - **Peer-to-peer (P2P):** Mạng phi tập trung, mỗi node vừa là client vừa đóng vai trò là server.
  - **Distributed System:** Hệ thống gồm nhiều dịch vụ đặt trên các máy chủ khác nhau, phối hợp qua giao thức mạng (như HTTP).
- **Hạ tầng & Vận hành:**
  - **Application deployment environment:** Tổ hợp tài nguyên phần cứng và phần mềm cần thiết để chạy ứng dụng.
  - **Staging environment:** Môi trường mô phỏng gần như tuyệt đối môi trường Production, dùng để kiểm thử lần cuối.
  - **Production environment:** Môi trường chạy thực tế phục vụ người dùng cuối (gồm máy chủ, DB, LB,...).
  - **Load Balancer (Cân bằng tải):** Điều phối lưu lượng mạng giữa nhiều máy chủ nhằm tối đa hóa tính sẵn sàng và tránh quá tải.
  - **Proxy Server:** Máy chủ trung gian đứng giữa các tầng/mạng để định tuyến, caching, tường lửa, cân bằng tải, bảo mật.
  - **Firewall:** Hệ thống ngăn chặn truy cập trái phép vào/ra mạng nội bộ.
  - **API Gateway:** Cửa ngõ định tuyến API từ client đến dịch vụ thích hợp và xử lý điều phối (orchestration).
  - **Cloud Models:**
    - *Public Cloud:* Hạ tầng chia sẻ trên internet do nhà cung cấp đám mây quản lý.
    - *Private Cloud:* Hạ tầng đám mây độc quyền cho một tổ chức (on-premises hoặc do provider vận hành).
    - *Hybrid Cloud:* Kết hợp linh hoạt giữa Public Cloud và Private Cloud.
    - *On-premises:* Tự quản lý toàn bộ phần cứng, hạ tầng tại chỗ.

---

## 4. Lập trình & Thiết kế hướng đối tượng (Programming Concepts & OOAD)
- **Ngôn ngữ:**
  - **Compiled Language (Ngôn ngữ biên dịch):** Biên dịch toàn bộ mã nguồn sang mã máy (machine code) tạo ra file thực thi (VD: C, C++, Go).
  - **Interpreted / Scripting Language (Ngôn ngữ thông dịch):** Mã nguồn được trình thông dịch dịch trực tiếp từng dòng khi chạy (VD: Python, JavaScript).
  - **Assembly Language:** Ngôn ngữ bậc thấp sử dụng các ký hiệu biểu diễn mã máy.
- **Cấu trúc dữ liệu & Thuật toán:**
  - **Array (Mảng):** Lưu tập hợp phần tử cùng kiểu có độ dài cố định, đánh chỉ mục từ 0.
  - **Vector:** Mảng động, tự động co giãn kích thước khi thêm/xóa phần tử.
  - **Variable:** Biến lưu trữ giá trị có thể thay đổi theo điều kiện chương trình.
  - **Constant:** Hằng số có giá trị cố định không đổi trong suốt chương trình.
  - **Boolean expression:** Biểu thức logic chỉ trả về `true` hoặc `false`.
  - **Branching (Rẽ nhánh):** Điều hướng luồng lệnh dựa trên biểu thức điều kiện (if-then-else).
  - **Loop (Vòng lặp):** Lặp lại một chuỗi lệnh cho đến khi thỏa mãn điều kiện dừng.
  - **Function / Method / Procedure:** Khối mã nguồn đóng gói, tái sử dụng, nhận input (tham số - parameters), xử lý và trả về output.
- **OOAD & OOP (Lập trình hướng đối tượng):**
  - **Class:** Khuôn mẫu (blueprint) chứa các thuộc tính (attributes) và phương thức (methods) tổng quát.
  - **Encapsulation (Đóng gói):** Gói dữ liệu và phương thức nội bộ, ẩn chi tiết triển khai bên ngoài.
  - **Inheritance (Kế thừa):** Lớp con kế thừa các thuộc tính/hành vi của lớp cha và có thể mở rộng thêm.
  - **Extensibility:** Khả năng mở rộng hành vi của thành phần mà không làm thay đổi các thành phần khác.
  - **Class diagram & UML:** Sơ đồ biểu diễn cấu trúc lớp, mối quan hệ và hành vi độc lập với ngôn ngữ cụ thể.

---

## 5. Web, Công cụ & DevOps (Web, Tools & CI/CD)
- **Frontend Technologies:**
  - **HTML:** Định hình khung cấu trúc vật lý của website.
  - **CSS:** Định nghĩa giao diện, màu sắc, font chữ, bố cục hiển thị.
  - **LESS / SASS:** Các CSS Preprocessor mở rộng CSS với biến, nested rules, hàm giúp tổ chức mã gọn gàng.
  - **JavaScript:** Ngôn ngữ tạo tương tác động trên trình duyệt.
  - **Responsive design:** Thiết kế tự động tương thích và co giãn theo kích thước màn hình thiết bị.
- **Backend & Database:**
  - **Business logic:** Logic nghiệp vụ quyết định giao dịch và các luồng ghi/đọc dữ liệu.
  - **DBMS (Hệ quản trị CSDL):** Hệ thống kết nối và quản lý dữ liệu cho ứng dụng.
  - **SQL:** Ngôn ngữ chuẩn để truy vấn cơ sở dữ liệu quan hệ.
  - **CRUD:** 4 thao tác dữ liệu cơ bản: Create (Tạo), Read (Đọc), Update (Cập nhật), Delete (Xóa).
  - **ORM (Object-Relational Mapping):** Kỹ thuật ánh xạ bảng CSDL thành các đối tượng hướng đối tượng trong mã nguồn.
- **Tools & DevOps:**
  - **IDE (Integrated Development Environment):** Môi trường phát triển tích hợp (VS Code, IntelliJ, Eclipse).
  - **Git:** Hệ thống quản lý phiên bản phân tán (VCS), theo dõi thay đổi và rẽ nhánh.
  - **Package Manager:** Công cụ quản lý cài đặt, cập nhật, gỡ bỏ thư viện/gói phần mềm (npm, maven, pip).
  - **Build automation utilities/servers:** Công cụ/Server tự động biên dịch, liên kết và đóng gói mã nguồn (Jenkins, Maven, Gradle).
  - **CI/CD (Continuous Integration / Continuous Delivery/Deployment):** Tự động hóa tích hợp (build & test liên tục) và tự động triển khai mã nguồn an toàn lên môi trường test/staging/production.

---

## 6. Kiểm thử phần mềm (Software Testing)
- **SUT (System Under Test):** Hệ thống hoặc ứng dụng đang được kiểm thử.
- **Test Case:** Bộ kịch bản gồm các bước thực hiện, dữ liệu đầu vào và kết quả mong đợi.
- **Black-box testing:** Kiểm thử hộp đen, người kiểm thử không biết cấu trúc mã nguồn bên trong.
- **Functional testing:** Kiểm tra các chức năng nghiệp vụ dựa trên input và output.
- **Non-functional testing:** Kiểm tra các yếu tố phi chức năng như hiệu năng (performance), bảo mật (security), tải (scalability), độ sẵn sàng (availability).
- **Unit testing:** Kiểm tra đơn vị nhỏ nhất của mã nguồn (hàm/phương thức) do developer thực hiện.
- **Integration testing:** Kiểm tra sự tương tác khi tích hợp nhiều module/thành phần lại với nhau.
- **System testing:** Kiểm tra toàn diện toàn bộ hệ thống sau khi đã tích hợp đầy đủ.
- **Regression testing:** Kiểm thử hồi quy đảm bảo việc sửa lỗi hay cập nhật mới không làm hỏng các tính năng cũ.
- **UAT (User Acceptance Testing):** Kiểm thử chấp nhận do người dùng thực hiện trước khi đưa lên production.

---

## 7. Vai trò & Tổ chức đội nhóm (Roles & Squads)
- **Product Owner / Product Manager:** Người nắm giữ tầm nhìn sản phẩm, hiểu rõ nhu cầu người dùng và chịu trách nhiệm tối đa hóa giá trị sản phẩm.
- **Scrum Master:** Người hỗ trợ đảm bảo đội ngũ tuân thủ quy trình Agile/Scrum và giải quyết các trở ngại.
- **System Architect / Technical Architect / Principal Engineer:** Chịu trách nhiệm thiết kế kiến trúc kỹ thuật tổng thể, quy chuẩn công nghệ và định hướng giải pháp.
- **Technical Lead:** Quản lý đội ngũ kỹ sư, phụ trách toàn bộ vòng đời phát triển kỹ thuật của dự án.
- **Frontend / Backend / Fullstack Developer:** Phát triển giao diện người dùng (Frontend), logic server/DB (Backend) hoặc toàn diện cả hai (Fullstack).
- **QA Engineer:** Phụ trách kiểm soát chất lượng, viết và thực thi test cases, báo cáo lỗi.
- **Site Reliability Engineer (SRE / Ops engineer):** Cầu nối giữa Dev và Ops, tự động hóa hạ tầng, giám sát sự cố và duy trì độ tin cậy của hệ thống.
- **Technical Writer (Information developer):** Người viết tài liệu kỹ thuật và tài liệu hướng dẫn cho người dùng cuối.
- **Squad & Pair Programming Styles:**
  - **Squad:** Nhóm phát triển nhỏ (dưới 10 người) hoạt động tự chủ.
  - **Driver / Navigator:** Một người gõ code (Driver), một người định hướng và rà soát lỗi trực tiếp (Navigator).
  - **Strong style:** Lập trình viên kinh nghiệm làm Navigator hướng dẫn cho lập trình viên ít kinh nghiệm làm Driver.
  - **Ping-pong:** Áp dụng TDD: Dev A viết test hỏng -> Dev B viết code cho pass test -> Cùng nhau refactor.
