package com.abcbank.ekyc.repository;

import com.abcbank.ekyc.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Interface Repository cung cấp các phương thức CRUD truy xuất dữ liệu từ bảng "accounts".
 * Kế thừa từ JpaRepository của Spring Data JPA.
 *
 * @author Senior Backend Developer
 * @version 1.0
 */
@Repository
public interface AccountRepository extends JpaRepository<Account, Long> {

    /**
     * Tìm kiếm tài khoản theo số tài khoản ngân hàng.
     *
     * @param accountNumber số tài khoản cần tìm.
     * @return Optional chứa thông tin tài khoản nếu tìm thấy.
     */
    Optional<Account> findByAccountNumber(String accountNumber);

    /**
     * Kiểm tra xem số điện thoại đã tồn tại trên hệ thống hay chưa.
     *
     * @param phone số điện thoại cần kiểm tra.
     * @return true nếu đã tồn tại, false nếu chưa.
     */
    boolean existsByPhone(String phone);

    /**
     * Kiểm tra xem địa chỉ Email đã tồn tại trên hệ thống hay chưa.
     *
     * @param email địa chỉ email cần kiểm tra.
     * @return true nếu đã tồn tại, false nếu chưa.
     */
    boolean existsByEmail(String email);

    /**
     * Kiểm tra xem số CCCD đã tồn tại trên hệ thống hay chưa.
     *
     * @param citizenId số CCCD cần kiểm tra.
     * @return true nếu đã tồn tại, false nếu chưa.
     */
    boolean existsByCitizenId(String citizenId);
}
