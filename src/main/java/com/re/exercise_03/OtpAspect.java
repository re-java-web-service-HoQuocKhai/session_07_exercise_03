package com.re.exercise_03;

import com.re.exercise_03.RequiresOTP;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class OtpAspect {

    @Around("@annotation(com.re.exercise_03.RequiresOTP) && args(.., otp)")
    public Object validateOtp(ProceedingJoinPoint joinPoint, String otp) throws Throwable {
        // Xử lý bẫy dữ liệu: OTP rỗng hoặc null
        if (otp == null || otp.trim().isEmpty()) {
            return "Thất bại: OTP không được để trống";
        }

        // Logic xác thực giả lập
        if (!"123456".equals(otp)) {
            return "Thất bại: Sai OTP";
        }

        return joinPoint.proceed();
    }
}
