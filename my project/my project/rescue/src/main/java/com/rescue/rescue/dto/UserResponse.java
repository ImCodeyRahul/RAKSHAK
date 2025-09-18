package com.rescue.rescue.dto;

public class UserResponse {
    private String id;
    private String role;
    private String name;
    private String mobile;

    public UserResponse() {}

    public UserResponse(String id, String role, String name, String mobile) {
        this.id = id;
        this.role = role;
        this.name = name;
        this.mobile = mobile;
    }

    // getters/setters...
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getMobile() { return mobile; }
    public void setMobile(String mobile) { this.mobile = mobile; }
}