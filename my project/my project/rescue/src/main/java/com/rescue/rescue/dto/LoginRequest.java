package com.rescue.rescue.dto;

import jakarta.validation.constraints.NotBlank;

public class LoginRequest {
    private String role;
    private String name;
    private String mobile;

    // getters/setters
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getMobile() { return mobile; }
    public void setMobile(String mobile) { this.mobile = mobile; }

}
