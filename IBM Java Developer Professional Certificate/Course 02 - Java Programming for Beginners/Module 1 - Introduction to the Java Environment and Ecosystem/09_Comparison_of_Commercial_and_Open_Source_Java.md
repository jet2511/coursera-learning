# Comparison of Commercial and Open Source Java

## 1. Bản chất cốt lõi: Nền tảng OpenJDK chung
> [!IMPORTANT]
> **Điểm mấu chốt quan trọng nhất (Java 11+):**
> Cả bản Commercial và Open-Source **đều được xây dựng từ cùng một mã nguồn OpenJDK**. Do đó, chúng hoàn toàn **giống nhau 100% về tính năng ngôn ngữ, khả năng của JVM, hiệu năng và các bản vá bảo mật kỹ thuật**.

---

## 2. Java Thương mại (Commercial Java)
### Khái niệm
Là các bản phân phối Java đi kèm gói hỗ trợ dịch vụ chuyên nghiệp có phí từ các nhà cung cấp lớn như **Oracle, Azul (Zulu), IBM (Semeru)** hoặc Red Hat.

### Ưu điểm nổi bật:
- **Hỗ trợ chuyên nghiệp (Professional Support):** Đội ngũ kỹ sư hỗ trợ kỹ thuật chuyên dụng 24/7, cam kết giải quyết sự cố theo thỏa thuận dịch vụ (**SLA - Service Level Agreement**).
- **Hỗ trợ dài hạn mở rộng (Extended LTS):** Chu kỳ hỗ trợ cập nhật vá lỗi bảo mật cho các bản LTS kéo dài nhiều năm (thậm chí 8–15 năm), rất quan trọng cho các hệ thống ngân hàng, viễn thông.
- **Bảo vệ pháp lý (Legal Indemnification):** Được cam kết bồi thường và bảo vệ pháp lý trước các tranh chấp về bản quyền/sở hữu trí tuệ.
- **Tuân thủ giấy phép rõ ràng (Licensing & Compliance):** Điều khoản sử dụng minh bạch theo hợp đồng doanh nghiệp.

---

## 3. Java Mã nguồn mở (Open Source Java)
### Khái niệm
Là các bản build miễn phí từ **OpenJDK** — dự án tham chiếu chính thức của Java SE, phát hành dưới giấy phép **GPL v2 with the Classpath Exception**.

### Ưu điểm nổi bật:
- **Tối ưu chi phí (Cost-effective):** Hoàn toàn miễn phí bản quyền cả trong môi trường phát triển lẫn production, lý tưởng cho startup, cá nhân và doanh nghiệp tối ưu ngân sách.
- **Cộng đồng hỗ trợ lớn:** Nhận trợ giúp qua diễn đàn OpenJDK, Stack Overflow, GitHub và cộng đồng toàn cầu.
- **Khả năng tùy biến cao:** Doanh nghiệp có thể tự do chỉnh sửa mã nguồn JVM/JDK để phục vụ nhu cầu phần cứng chuyên biệt.
- **Tính minh bạch (Transparency):** Mã nguồn công khai 100%, dễ dàng kiểm toán bảo mật và hiệu năng.

---

## 4. Bảng so sánh chi tiết giữa Commercial vs Open Source

| Tiêu chí | Java Thương Mại (Commercial) | Java Mã Nguồn Mở (Open Source) |
| :--- | :--- | :--- |
| **Gốc mã nguồn (Codebase)** | **OpenJDK** | **OpenJDK** |
| **Tính năng & Hiệu năng** | Giống hệt OpenJDK | Giống hệt Commercial |
| **Giấy phép (Licensing)** | Hợp đồng thương mại có phí (Paid subscription) cho production (tùy vendor). | **GPL v2 with Classpath Exception** (hoàn toàn miễn phí). |
| **Hỗ trợ kỹ thuật** | Dedicated Support cam kết qua SLA rõ ràng. | Dựa vào cộng đồng hoặc tự khắc phục. |
| **Thời hạn hỗ trợ LTS** | Rất dài (Extended LTS theo hợp đồng). | Phụ thuộc vào từng nhà phân phối cộng đồng (thường ngắn hơn). |
| **Bảo vệ pháp lý** | Có bồi thường & cam kết tuân thủ pháp lý (Legal indemnification). | Không có (AS-IS theo giấy phép mã nguồn mở). |
| **Nhà cung cấp tiêu biểu** | Oracle Java SE Subscription, Azul Platform Prime, IBM Runtimes. | Temurin (Adoptium/Eclipse), Amazon Corretto, Microsoft Build of OpenJDK, Red Hat OpenJDK. |

---

## 5. Tiêu chí lựa chọn cho doanh nghiệp
- **Chọn Open-Source (Adoptium Temurin, Amazon Corretto, v.v.):** Khi cần tiết kiệm chi phí bản quyền, quy mô vừa và nhỏ, hoặc hệ thống cloud-native có khả năng tự nâng cấp phiên bản định kỳ mà không phụ thuộc vào hợp đồng vendor bên ngoài.
- **Chọn Commercial:** Khi doanh nghiệp bắt buộc phải có SLA giải quyết sự cố trong vài giờ, chạy hệ thống lõi không thể nâng cấp phiên bản Java thường xuyên, hoặc chính sách kiểm toán yêu cầu bắt buộc có bảo hiểm pháp lý từ nhà cung cấp.
