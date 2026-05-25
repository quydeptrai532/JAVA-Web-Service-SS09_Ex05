# Phân tích: Vì sao JSON Log vượt trội hơn Text Log trong hệ thống Monitor?

Trong môi trường Microservices, khi đẩy log lên các hệ thống quản lý tập trung (như ELK Stack hay Datadog), việc sử dụng định dạng có cấu trúc như JSON mang lại 2 ưu điểm vượt trội so với log text thông thường:

1. **Dễ dàng phân tích (Parsing) và Lập chỉ mục (Indexing):** * **Text Log:** Hệ thống Monitor phải nhận cả một chuỗi dài (VD: `2023-10-25 INFO [req-123] Error occurred...`). Để lấy ra được `requestId` hay `level`, hệ thống phải dùng các biểu thức chính quy (Regex) rất phức tạp, chậm và dễ sai sót nếu định dạng log thay đổi.
    * **JSON Log:** Dữ liệu đã được chia sẵn thành các cặp Key-Value (VD: `{"level": "ERROR", "requestId": "123", "message": "..."}`). ELK/Datadog có thể tự động nhận diện, tách trường và đánh index ngay lập tức mà không cần tốn tài nguyên máy chủ để bóc tách chuỗi.

2. **Truy vấn cực nhanh và Vẽ biểu đồ (Visualization) dễ dàng:**
    * Vì các trường dữ liệu như `level` (mức độ lỗi), `service_name` (tên dịch vụ) đã được tách bạch rõ ràng, ta có thể dễ dàng thực hiện các câu truy vấn như *"Đếm tổng số log có level=ERROR của OrderService trong 15 phút qua"*.
    * Từ các dữ liệu có cấu trúc này, Kibana hoặc Datadog có thể dễ dàng vẽ ra các biểu đồ (Dashboard) theo thời gian thực (Real-time) để cảnh báo (Alert) cho đội ngũ vận hành.