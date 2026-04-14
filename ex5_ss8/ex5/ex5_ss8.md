1\. Thiết kế Kiến trúc & Logic

Quy tắc nghiệp vụ và công cụ/annotation:

- Mã Tour (tourCode):
  - Ràng buộc: phải bắt đầu bằng VN\_ hoặc INT\_ + 5 chữ số.
  - Giải pháp: Custom Field-level Annotation (@ValidTourCode).
- Giá tiền (adultPrice, childPrice):
  - Ràng buộc: > 0, và childPrice <= adultPrice.
  - Giải pháp:
    - @Positive cho từng trường.
    - Custom Class-level Annotation (@ValidTourPrice) để so sánh 2 trường.
- Lịch trình (startDate, endDate):
  - Ràng buộc: startDate >= hôm nay, endDate > startDate.
  - Giải pháp:
    - @FutureOrPresent cho startDate.
    - Custom Class-level Annotation (@ValidTourDates) để so sánh start và end.

Luồng dữ liệu (Flow):

1. User nhập form ->bấm Submit.
1. Request gửi lên Controller với DTO TourDto.
1. Spring gọi Validator (annotation chuẩn + custom).
1. Nếu lỗi ->BindingResult chứa lỗi -> Controller trả về lại form Thymeleaf.
1. Thymeleaf hiển thị dữ liệu cũ + thông báo lỗi đỏ dưới từng ô.
1. Nếu hợp lệ -> Controller lưu Tour -> chuyển hướng sang trang thành công.

