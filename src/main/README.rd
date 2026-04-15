Input                           Output
null	                        lỗi
< 50000: 1000	                lỗi
không chia hết 10000: 55000	    lỗi
60000                           hợp lệ

Giải pháp
Tạo annotation riêng: @MultipleOfTenThousand

PSEUDOCODE
function isValid(value):
    if value == null{
        return true   // dùng @NotNull
    }
    if value < 50000{
        return false
    }
    if value % 10000 != 0{
        return false
    }
    return true