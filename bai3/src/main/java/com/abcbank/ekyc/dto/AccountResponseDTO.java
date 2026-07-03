package com.abcbank.ekyc.dto;

import com.abcbank.ekyc.entity.AccountStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Lớp DTO định dạng dữ liệu phản hồi sau khi đăng ký tài khoản thành công.
 * Trả về mã ID hồ sơ, số tài khoản ngân hàng được sinh và trạng thái.
 *
 * @author Senior Backend Developer
 * @version 1.0
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AccountResponseDTO {

    /**
     * Mã định danh duy nhất của hồ sơ tài khoản trong hệ thống DB.
     */
    private Long accountId;

    /**
     * Số tài khoản ngân hàng vừa được mở (hoặc sinh tạm thời).
     */
    private String accountNumber;

    /**
     * Trạng thái hiện tại của tài khoản (PENDING hoặc ACTIVE).
     */
    private AccountStatus status;
}
