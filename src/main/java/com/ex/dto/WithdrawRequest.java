package com.ex.dto;

import com.ex.validation.MultipleOfTenThousand;
import jakarta.validation.constraints.NotNull;

public class WithdrawRequest {

    @NotNull(message = "Số tiền không được để trống")
    @MultipleOfTenThousand
    private Long withdrawAmount;

    public Long getWithdrawAmount() {
        return withdrawAmount;
    }

    public void setWithdrawAmount(Long withdrawAmount) {
        this.withdrawAmount = withdrawAmount;
    }
}
