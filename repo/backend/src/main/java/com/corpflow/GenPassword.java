package com.corpflow;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class GenPassword {
    public static void main(String[] args) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        String rawPassword = "123456";
        String encodedPassword = encoder.encode(rawPassword);
        System.out.println("Raw: 123456");
        System.out.println("BCrypt: " + encodedPassword);
        System.out.println("Match: " + encoder.matches(rawPassword, encodedPassword));
        System.out.println("Old hash match: " + encoder.matches(rawPassword, "$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVKIu2"));
    }
}
