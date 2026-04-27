# Phần 1: Phân tích & Đề xuất đa giải pháp

Bài toán đặt ra là cần thu thập thông tin đăng ký gian hàng qua 3 bước (Wizard Form) với khoảng 50 trường dữ liệu. Vì dữ liệu được chia làm nhiều màn hình khác nhau, nên cần có cơ chế để mang dữ liệu từ Bước 1 sang Bước 2, và dồn tất cả tại Bước 3 để lưu vào cơ sở dữ liệu một lần duy nhất.

Dưới đây là 2 giải pháp đề xuất để giải quyết bài toán mang dữ liệu xuyên suốt 3 trang HTML:

## Giải pháp 1: Dùng thẻ `<input type="hidden">` của HTML ở giao diện Thymeleaf (Client-Side State)
*   **Nguyên lý hoạt động:** Ở mỗi bước, Server sẽ nhận dữ liệu từ form submit lên, sau đó trả về trang HTML của bước tiếp theo. Trong trang HTML tiếp theo này, các dữ liệu của bước trước sẽ được render dưới dạng các thẻ `<input type="hidden">`.
*   **Ví dụ:**
    *   Người dùng điền thông tin cá nhân ở Bước 1 và bấm "Tiếp".
    *   Tại màn hình Bước 2, ngoài các trường nhập thông tin gian hàng, ta sẽ nhúng ngầm các thông tin cá nhân (Bước 1) vào form bằng `<input type="hidden" name="fullName" value="...">`.
    *   Khi người dùng submit Bước 2, toàn bộ dữ liệu (cả mới và cũ) sẽ được đẩy lên Server, sau đó lại nhúng ẩn tiếp vào Bước 3.
*   **Ưu điểm:** Server không cần lưu trạng thái (Stateless), giúp tiết kiệm bộ nhớ RAM của Server, phù hợp với hệ thống phân tán.
*   **Nhược điểm:** Tăng kích thước payload (dữ liệu gửi đi và nhận về) trên mỗi request. Đặc biệt là bảo mật kém, người dùng có thể dùng F12 (Developer Tools) để can thiệp và sửa đổi dữ liệu đã ẩn trước khi submit tiếp.

## Giải pháp 2: Dùng Annotation `@SessionAttributes` gắn trên Controller của Spring (Server-Side State)
*   **Nguyên lý hoạt động:** Spring MVC cung cấp annotation `@SessionAttributes` để lưu trữ một Object Model cụ thể vào HTTP Session của Server trong suốt quá trình thao tác trên các trang.
*   **Cơ chế:**
    *   Trên Controller, ta khai báo `@SessionAttributes("registrationForm")`.
    *   Tại Bước 1, khi submit, thông tin được map vào object `registrationForm` và Spring tự động đưa object này vào Session.
    *   Tại Bước 2, khi người dùng nhập tiếp thông tin, object `registrationForm` lấy từ Session ra sẽ được cập nhật thêm các trường mới.
    *   Tại Bước 3, object đã đầy đủ thông tin từ Bước 1 và 2. Sau khi lưu vào DB, ta sẽ gọi `SessionStatus.setComplete()` để dọn dẹp object này khỏi Session, giải phóng bộ nhớ.
*   **Ưu điểm:** Dữ liệu được lưu trên Server nên rất an toàn, khách hàng không thể dùng F12 sửa đổi. Không làm tăng kích thước payload giữa các trang.
*   **Nhược điểm:** Chiếm dụng RAM của máy chủ do dữ liệu phải lưu trong Session. Nếu không có cơ chế dọn dẹp kịp thời hoặc gặp bẫy "Tràn RAM" (người dùng vào Bước 1 rồi bỏ dở), hệ thống có thể bị đầy bộ nhớ.
