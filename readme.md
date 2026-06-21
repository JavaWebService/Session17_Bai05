Để đạt được mức độ bảo mật tối ưu theo nguyên tắc Phòng thủ chiều sâu (Defense in Depth), chúng ta không được chọn một trong hai, mà bắt buộc phải kết hợp cả hai phương pháp này:

1. Phân quyền theo URL (requestMatchers trong SecurityConfig) - "Tường thành vòng ngoài"

Chức năng: Hoạt động ở tầng Filter Chain, chặn đứng các Request trái phép trước khi chúng kịp đi tới Controller.

Ngữ cảnh áp dụng: Cực kỳ hiệu quả để bảo vệ các cụm API lớn (Coarse-grained). Ví dụ: gom tất cả các API bắt đầu bằng /api/admin/ và chỉ định cứng cho role ADMIN.

Lý do chọn: Việc này giúp code Controller "sạch" hơn, không phải lo lắng về việc rò rỉ các API quản trị do lập trình viên quên gắn annotation. Nó là lớp bảo vệ tĩnh, dễ nhìn thấy nhất khi kiểm tra kiến trúc tổng thể.

2. Phân quyền cấp phương thức (@PreAuthorize, @Secured) - "Trạm kiểm soát vòng trong"

Chức năng: Hoạt động ở tầng Method (được Spring AOP bọc lại), cho phép kiểm tra chi tiết dữ liệu truyền vào và đối chiếu với người đang thực thi.

Ngữ cảnh áp dụng: Giải quyết các bài toán phân quyền động (Fine-grained). Ví dụ: API /api/comments/{id} cho phép cả PLAYER và GAME_MODERATOR truy cập. Tuy nhiên, PLAYER chỉ được xóa bình luận của chính mình, còn MODERATOR được xóa bình luận của bất kỳ ai. URL-based không thể phân biệt được điều này, bắt buộc phải dùng Method-level với SpEL (Spring Expression Language).