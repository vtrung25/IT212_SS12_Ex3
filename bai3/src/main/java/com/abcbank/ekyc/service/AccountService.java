package com.abcbank.ekyc.service;

import com.abcbank.ekyc.dto.AccountRequestDTO;
import com.abcbank.ekyc.dto.AccountResponseDTO;

/**
 * Interface định nghĩa các nghiệp vụ xử lý tài khoản khách hàng.
 *
 * @author Senior Backend Developer
 * @version 1.0
 */
public interface AccountService {

    /**
     * Thực hiện nghiệp vụ đăng ký mở tài khoản ngân hàng cơ bản.
     *
     * @param requestDTO chứa thông tin đầu vào từ khách hàng (Họ tên, SĐT, Email, CCCD).
     * @return DTO chứa thông tin tài khoản được khởi tạo (Mã ID, Số tài khoản, Trạng thái).
     */
    AccountResponseDTO registerAccount(AccountRequestDTO requestDTO);
}
