package com.abcbank.ekyc.controller;

import com.abcbank.ekyc.dto.AccountRequestDTO;
import com.abcbank.ekyc.dto.AccountResponseDTO;
import com.abcbank.ekyc.service.AccountService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controller tiếp nhận các yêu cầu HTTP liên quan đến eKYC và mở tài khoản.
 * Định nghĩa endpoint đăng ký mở tài khoản cơ bản.
 *
 * @author Senior Backend Developer
 * @version 1.0
 */
@RestController
@RequestMapping("/api/v1/accounts")
@RequiredArgsConstructor
@Slf4j
public class AccountController {

    private final AccountService accountService;

    /**
     * API Endpoint tiếp nhận yêu cầu Đăng ký mở tài khoản trực tuyến cơ bản.
     * Áp dụng validation tự động bằng @Valid trước khi xử lý.
     *
     * @param requestDTO chứa thông tin đăng ký gửi từ Client.
     * @return ResponseEntity chứa DTO thông tin tài khoản được sinh và HTTP Status 201 (Created).
     */
    @PostMapping("/register")
    public ResponseEntity<AccountResponseDTO> registerAccount(@Valid @RequestBody AccountRequestDTO requestDTO) {
        log.info("Nhận HTTP request đăng ký tài khoản cho SĐT: {}", requestDTO.getPhone());
        
        // Gọi Service xử lý nghiệp vụ
        AccountResponseDTO responseDTO = accountService.registerAccount(requestDTO);
        
        // Trả về dữ liệu kết quả kèm mã HTTP 201 Created
        return new ResponseEntity<>(responseDTO, HttpStatus.CREATED);
    }
}
