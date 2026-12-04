
package com.fundoo.notes.service;

/*
 * Class Name  : OtpService
 * Description : Defines OTP generation and verification operations.
 * Author      : Utakarsh Jain
 * Date        : 16/11/2026
 */

public interface OtpService {

    // Handles generate otp.
    String generateOtp(String email);

    // Handles verify otp.
    boolean verifyOtp(String email, String otp);

}

