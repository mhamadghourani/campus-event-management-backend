package com.moe.campus_event_management.test;


import com.moe.campus_event_management.entity.Role;
import com.moe.campus_event_management.security.JwtUtil;

public class TestJwt {
    public static void main(String[] args) {
        String token = JwtUtil.generateToken("adminUser", Role.ROLE_ADMIN);
        System.out.println("JWT: " + token);
        System.out.println("Role: " + JwtUtil.extractRole(token));
    }
}
