package com.abcbank.ekyc.entity;

/**
 * Định nghĩa các trạng thái của tài khoản đăng ký trực tuyến qua eKYC.
 *
 * @author Senior Backend Developer
 * @version 1.0
 */
public enum AccountStatus {
    /**
     * Tài khoản đang chờ phê duyệt/kiểm tra thêm (Pending).
     */
    PENDING,

    /**
     * Tài khoản đã kích hoạt thành công và có thể sử dụng (Active).
     */
    ACTIVE
}
