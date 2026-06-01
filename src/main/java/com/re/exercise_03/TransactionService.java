package com.re.exercise_03;

import org.springframework.stereotype.Service;

@Service
public class TransactionService {

    @RequiresOTP
    public String withdraw(double amount, String otp) {
        return "Rút tiền thành công";
    }

    @RequiresOTP
    public String transfer(String toUser, double amount, String otp) {
        return "Chuyển khoản thành công";
    }

    public String getBalance() {
        return "Số dư của bạn là: 1.000.000 VNĐ";
    }
}
