package com.abcbank.ekyc.dto;

import com.abcbank.ekyc.validation.CitizenId;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Lớp DTO nhận thông tin yêu cầu đăng ký mở tài khoản cơ bản.
 * Chứa các validation ràng buộc dữ liệu đầu vào theo nghiệp vụ.
 *
 * @author Senior Backend Developer
 * @version 1.0
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AccountRequestDTO {

    /**
     * Họ tên đầy đủ của khách hàng đăng ký.
     * Bắt buộc phải điền thông tin.
     */
    @NotBlank(message = "Họ tên không được để trống")
    private String fullName;

    /**
     * Số điện thoại liên hệ di động của khách hàng.
     * Bắt buộc phải điền thông tin.
     */
    @NotBlank(message = "Số điện thoại không được để trống")
    private String phone;

    /**
     * Địa chỉ Email liên hệ của khách hàng.
     * Phải đúng định dạng thư điện tử tiêu chuẩn.
     */
    @NotBlank(message = "Email không được để trống")
    @Email(message = "Địa chỉ email không đúng định dạng")
    private String email;

    /**
     * Số Căn cước công dân (CCCD).
     * Bắt buộc nhập và phải chứa đúng 12 chữ số hợp lệ.
     */
    @NotBlank(message = "Số CCCD không được để trống")
    @CitizenId(message = "Số CCCD phải chứa đúng 12 chữ số hợp lệ")
    private String citizenId;
}
