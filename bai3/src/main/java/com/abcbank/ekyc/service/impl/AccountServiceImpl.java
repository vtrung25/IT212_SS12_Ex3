package com.abcbank.ekyc.service.impl;

import com.abcbank.ekyc.dto.AccountRequestDTO;
import com.abcbank.ekyc.dto.AccountResponseDTO;
import com.abcbank.ekyc.entity.Account;
import com.abcbank.ekyc.entity.AccountStatus;
import com.abcbank.ekyc.repository.AccountRepository;
import com.abcbank.ekyc.service.AccountService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Random;

/**
 * Lớp triển khai các nghiệp vụ quản lý tài khoản của khách hàng.
 * Chứa logic kiểm tra trùng lặp thông tin, mô phỏng đối chiếu danh sách đen
 * và sinh số tài khoản ngân hàng.
 *
 * @author Senior Backend Developer
 * @version 1.0
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class AccountServiceImpl implements AccountService {

    private final AccountRepository accountRepository;
    private final Random random = new Random();

    /**
     * Thực hiện nghiệp vụ đăng ký mở tài khoản.
     * Quy trình xử lý bao gồm:
     * 1. Kiểm tra trùng lặp SĐT, Email, CCCD trong Cơ sở dữ liệu.
     * 2. Kiểm tra nghiệp vụ danh sách đen (MOCK AML/Blacklist).
     * 3. Sinh số tài khoản ngân hàng ngẫu nhiên.
     * 4. Xác định trạng thái tài khoản (ACTIVE nếu hợp lệ trực tuyến, PENDING nếu cần hậu kiểm).
     * 5. Lưu thông tin xuống cơ sở dữ liệu và trả về kết quả.
     *
     * @param requestDTO thông tin yêu cầu đăng ký tài khoản.
     * @return DTO chứa thông tin tài khoản được lưu.
     */
    @Override
    @Transactional
    public AccountResponseDTO registerAccount(AccountRequestDTO requestDTO) {
        log.info("Bắt đầu xử lý đăng ký tài khoản cho khách hàng: {}", requestDTO.getFullName());

        // BƯỚC 1: Kiểm tra trùng lặp thông tin số điện thoại
        if (accountRepository.existsByPhone(requestDTO.getPhone())) {
            log.warn("Số điện thoại đã tồn tại trên hệ thống: {}", requestDTO.getPhone());
            throw new IllegalArgumentException("Số điện thoại này đã được đăng ký mở tài khoản!");
        }

        // BƯỚC 2: Kiểm tra trùng lặp địa chỉ email
        if (accountRepository.existsByEmail(requestDTO.getEmail())) {
            log.warn("Email đã tồn tại trên hệ thống: {}", requestDTO.getEmail());
            throw new IllegalArgumentException("Địa chỉ email này đã được sử dụng!");
        }

        // BƯỚC 3: Kiểm tra trùng lặp số CCCD
        if (accountRepository.existsByCitizenId(requestDTO.getCitizenId())) {
            log.warn("Số CCCD đã tồn tại trên hệ thống: {}", requestDTO.getCitizenId());
            throw new IllegalArgumentException("Số CCCD này đã được đăng ký trên hệ thống!");
        }

        // BƯỚC 4: Mô phỏng kiểm tra danh sách đen (Blacklist/AML)
        // Nếu địa chỉ email chứa từ khóa 'blacklist' hoặc 'spam', hệ thống sẽ từ chối mở tài khoản ngay lập tức
        if (requestDTO.getEmail().toLowerCase().contains("blacklist") || requestDTO.getEmail().toLowerCase().contains("spam")) {
            log.error("Khách hàng {} phát hiện nằm trong danh sách đen (AML Blacklist)!", requestDTO.getFullName());
            throw new IllegalStateException("Hệ thống từ chối mở tài khoản: Khách hàng thuộc danh sách hạn chế giao dịch (AML Blacklist)!");
        }

        // BƯỚC 5: Sinh số tài khoản ngẫu nhiên (Mock Core Banking)
        // Số tài khoản của ABC Bank bắt đầu bằng đầu số 101 và gồm 10 chữ số
        String accountNumber = generateUniqueAccountNumber();
        log.info("Đã sinh số tài khoản ngân hàng mới: {}", accountNumber);

        // BƯỚC 6: Xác định trạng thái tài khoản dựa trên logic eKYC
        // Nếu số CCCD bắt đầu bằng mã thành phố Hà Nội '001', tài khoản sẽ được ACTIVE trực tuyến
        // Nếu thuộc tỉnh/thành khác, trạng thái tạm thời là PENDING để thực hiện các bước đối chiếu bổ sung
        AccountStatus initialStatus = AccountStatus.PENDING;
        if (requestDTO.getCitizenId().startsWith("001")) {
            initialStatus = AccountStatus.ACTIVE;
            log.info("Tài khoản tự động ACTIVE do số CCCD hợp lệ trực tuyến thuộc khu vực ưu tiên.");
        } else {
            log.info("Tài khoản được thiết lập trạng thái PENDING chờ kiểm tra thực thể sống bổ sung.");
        }

        // BƯỚC 7: Khởi tạo Entity và lưu xuống database
        Account account = Account.builder()
                .fullName(requestDTO.getFullName())
                .phone(requestDTO.getPhone())
                .email(requestDTO.getEmail())
                .citizenId(requestDTO.getCitizenId())
                .accountNumber(accountNumber)
                .status(initialStatus)
                .build();

        Account savedAccount = accountRepository.save(account);
        log.info("Đăng ký tài khoản thành công. ID hồ sơ: {}, Số tài khoản: {}", savedAccount.getId(), savedAccount.getAccountNumber());

        // BƯỚC 8: Ánh xạ kết quả trả về DTO
        return AccountResponseDTO.builder()
                .accountId(savedAccount.getId())
                .accountNumber(savedAccount.getAccountNumber())
                .status(savedAccount.getStatus())
                .build();
    }

    /**
     * Sinh số tài khoản ngẫu nhiên 10 số (bắt đầu bằng 101) và kiểm tra tính duy nhất.
     *
     * @return số tài khoản ngân hàng duy nhất.
     */
    private String generateUniqueAccountNumber() {
        String accountNumber;
        boolean exists;
        int maxAttempts = 10;
        int attempts = 0;

        do {
            // Sinh ngẫu nhiên 7 chữ số phía sau đầu số 101
            long suffix = 1000000L + random.nextInt(9000000);
            accountNumber = "101" + suffix;
            exists = accountRepository.findByAccountNumber(accountNumber).isPresent();
            attempts++;
            if (attempts > maxAttempts) {
                // Đề phòng trường hợp trùng lặp liên tục khi database quá lớn
                throw new RuntimeException("Lỗi hệ thống: Không thể sinh số tài khoản duy nhất sau nhiều lần thử.");
            }
        } while (exists);

        return accountNumber;
    }
}
