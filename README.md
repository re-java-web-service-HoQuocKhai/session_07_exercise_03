### Phân tích giải pháp Custom Annotation

1. **Input/Output:**
    - **Input:** Các phương thức `withdraw` và `transfer` được đánh dấu bằng `@RequiresOTP`.
    - **Output:** Nếu OTP hợp lệ, phương thức thực thi bình thường. Nếu OTP null/rỗng, chặn thực thi và trả về thông báo lỗi.

2. **Tại sao dùng Custom Annotation tối ưu hơn Pointcut theo tên?**
    - **Tính linh hoạt:** Với Pointcut theo tên (ví dụ: `execution(* *withdraw*(..))`), nếu bạn đổi tên hàm, code AOP sẽ bị hỏng. Với Annotation, mối quan hệ giữa "hàm cần bảo mật" và "Aspect" được gắn kết trực tiếp qua một metadata.
    - **Tính tường minh:** Khi nhìn vào mã nguồn, chỉ cần thấy `@RequiresOTP` là lập trình viên hiểu ngay: "Hàm này có yêu cầu bảo mật". Nó đóng vai trò như một tài liệu sống (self-documenting code).
    - **Dễ mở rộng:** Bạn có thể đánh dấu `@RequiresOTP` cho bất kỳ phương thức nào trong tương lai mà không cần cấu hình lại file Aspect.

@Around("@annotation(...) && args(.., otp)"): Đoạn này cực kỳ mạnh mẽ. Nó vừa lọc đúng các hàm có gắn Annotation, vừa tự động trích xuất tham số otp cuối cùng của hàm đó để truyền vào Aspect.

Bằng cách này, bạn tuân thủ hoàn hảo nguyên tắc Open/Closed: Bạn có thể thêm tính năng bảo mật cho bất kỳ hàm mới nào mà không cần sửa code của hàm đó.