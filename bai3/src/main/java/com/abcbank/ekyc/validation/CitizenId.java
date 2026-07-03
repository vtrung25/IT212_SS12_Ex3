package com.abcbank.ekyc.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

/**
 * Custom annotation dùng để validate số căn cước công dân (CCCD).
 * Yêu cầu: Đủ 12 chữ số và không chứa ký tự đặc biệt hay chữ cái.
 *
 * @author Senior Backend Developer
 * @version 1.0
 */
@Documented
@Constraint(validatedBy = CitizenIdValidator.class)
@Target({ElementType.FIELD, ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
public @interface CitizenId {

    /**
     * Thông báo lỗi mặc định khi dữ liệu không hợp lệ.
     *
     * @return chuỗi thông báo lỗi.
     */
    String message() default "Số CCCD phải bao gồm đúng 12 chữ số hợp lệ";

    /**
     * Nhóm validate cho phép phân loại validation.
     *
     * @return danh sách các nhóm.
     */
    Class<?>[] groups() default {};

    /**
     * Payload mang thông tin metadata bổ sung cho validation.
     *
     * @return danh sách payload.
     */
    Class<? extends Payload>[] payload() default {};
}
