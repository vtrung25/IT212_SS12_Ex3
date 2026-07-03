package com.abcbank.ekyc;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Lớp khởi chạy ứng dụng Spring Boot eKYC API.
 * Chịu trách nhiệm quét tất cả các component thuộc package com.abcbank.ekyc.
 *
 * @author Senior Backend Developer
 * @version 1.0
 */
@SpringBootApplication
public class EkycApplication {

    /**
     * Phương thức main chạy ứng dụng Spring Boot.
     *
     * @param args tham số dòng lệnh truyền vào (nếu có).
     */
    public static void main(String[] args) {
        SpringApplication.run(EkycApplication.class, args);
    }
}
