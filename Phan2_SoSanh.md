# Phần 2: So sánh & Lựa chọn

Dưới đây là bảng so sánh chi tiết giữa 2 giải pháp mang dữ liệu xuyên suốt 3 trang HTML:

| Tiêu chí | Giải pháp 1: `<input type="hidden">` | Giải pháp 2: `@SessionAttributes` |
| :--- | :--- | :--- |
| **Khả năng bảo mật** | **Thấp.** Khách hàng hoàn toàn có thể mở F12 (Developer Tools) để xem và sửa đổi nội dung các thẻ hidden. Dẫn đến rủi ro sai lệch dữ liệu hệ thống. | **Cao.** Dữ liệu nằm hoàn toàn trên RAM của Server. Khách hàng chỉ nhận được một `JSESSIONID`, không thể dùng F12 để xem hay can thiệp nội dung dữ liệu bên trong. |
| **Độ phức tạp code** | **Phức tạp về mặt giao diện.** Lập trình viên phải quản lý và render lại tất cả các trường dữ liệu cũ vào các thẻ hidden ở từng bước một. Nếu có 50 trường, việc map thủ công sẽ rất cồng kềnh ở View. | **Đơn giản, code sạch.** Object Model được Spring tự động duy trì. Code giao diện gọn gàng vì chỉ cần làm các input tương ứng với bước hiện tại. Controller cũng chỉ cần nhận ModelAttribute. |
| **Rủi ro phình bộ nhớ Server (Tràn RAM)** | **Không có.** Server không lưu trữ bất kỳ trạng thái nào (Stateless). Người dùng điền giữa chừng rồi bỏ dở thì cũng không tốn dung lượng bộ nhớ của Server. | **Có rủi ro cao.** Nếu hàng ngàn người dùng vào gõ Bước 1 rồi bỏ đi, các Object Model sẽ bị tồn đọng trong Session cho đến khi Session timeout. Gây bẫy "Tràn RAM". |

### Chốt Giải Pháp An Toàn Nhất
Trong bài toán ứng dụng thương mại điện tử thực tế như đăng ký mở gian hàng (RikkeiMall), tính **Bảo mật và toàn vẹn dữ liệu** luôn phải đặt lên hàng đầu.

=> **Lựa chọn Giải pháp 2 (`@SessionAttributes`) là phương án tối ưu nhất.**

**Lý do:**
1. Bảo vệ hệ thống khỏi việc khách hàng chỉnh sửa thông tin trái phép qua F12 (Ví dụ: sửa số điện thoại, CMND đã nhập ở Bước 1).
2. Việc chia 50 trường dữ liệu bằng cách render lại 50 thẻ hidden sẽ gây khó khăn rất lớn cho việc bảo trì HTML.
3. Để giải quyết triệt để nhược điểm (Rủi ro tràn RAM), ta bắt buộc phải sử dụng hàm `SessionStatus.setComplete()` ở Controller của Bước 3 ngay sau khi lưu vào DB. Ngoài ra, trên thực tế, hệ thống có thể cấu hình Session Timeout (VD: 15-30 phút) ngắn hơn mức mặc định để tự động dọn dẹp các session bị bỏ dở, giúp triệt tiêu hoàn toàn rủi ro sập RAM máy chủ.
