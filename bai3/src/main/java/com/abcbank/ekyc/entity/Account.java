package com.abcbank.ekyc.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

/**
 * Lớp Entity ánh xạ xuống bảng "accounts" trong cơ sở dữ liệu.
 * Lưu trữ thông tin đăng ký tài khoản thanh toán eKYC của khách hàng.
 *
 * @author Senior Backend Developer
 * @version 1.0
 */
@Entity
@Table(name = "accounts")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Account {

    /**
     * Khóa chính tự sinh (Auto Increment).
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Họ tên của khách hàng.
     */
    @Column(name = "full_name", nullable = false)
    private String fullName;

    /**
     * Số điện thoại duy nhất dùng đăng ký tài khoản.
     */
    @Column(name = "phone", nullable = false, unique = true)
    private String phone;

    /**
     * Địa chỉ Email duy nhất dùng liên hệ.
     */
    @Column(name = "email", nullable = false, unique = true)
    private String email;

    /**
     * Số căn cước công dân của khách hàng (gồm 12 chữ số).
     */
    @Column(name = "citizen_id", nullable = false, unique = true, length = 12)
    private String citizenId;

    /**
     * Số tài khoản ngân hàng được sinh ngẫu nhiên.
     */
    @Column(name = "account_number", nullable = false, unique = true, length = 20)
    private String accountNumber;

    /**
     * Trạng thái hiện tại của tài khoản (PENDING/ACTIVE).
     */
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private AccountStatus status;

    /**
     * Thời gian khởi tạo tài khoản trên hệ thống.
     */
    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    /**
     * Phương thức tự động thiết lập thời gian tạo trước khi lưu vào DB.
     */
    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }
}
