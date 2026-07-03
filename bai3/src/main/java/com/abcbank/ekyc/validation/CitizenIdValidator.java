package com.abcbank.ekyc.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

/**
 * Lớp thực hiện kiểm tra tính hợp lệ của số CCCD (độ dài đúng 12 chữ số).
 *
 * @author Senior Backend Developer
 * @version 1.0
 */
public class CitizenIdValidator implements ConstraintValidator<CitizenId, String> {

    private static final String CITIZEN_ID_REGEX = "^[0-9]{12}$";

    @Override
    public void initialize(CitizenId constraintAnnotation) {
        // Khởi tạo nếu cần
    }

    /**
     * Kiểm tra giá trị CCCD đầu vào.
     *
     * @param citizenId giá trị số CCCD cần kiểm tra.
     * @param context context validation.
     * @return true nếu giá trị hợp lệ (null hoặc khớp regex 12 chữ số), ngược lại trả về false.
     */
    @Override
    public boolean isValid(String citizenId, ConstraintValidatorContext context) {
        // Để @NotBlank xử lý lỗi null hoặc rỗng riêng biệt, tránh chồng chéo lỗi
        if (citizenId == null || citizenId.trim().isEmpty()) {
            return true;
        }
        
        // So khớp với regex kiểm tra 12 ký tự số
        return citizenId.matches(CITIZEN_ID_REGEX);
    }
}
