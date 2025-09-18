package com.rescue.rescue.model;

import lombok.Data;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.stereotype.Component;

import java.time.Instant;

@Document(collection = "users")
@Data
public class User {
    @Id
    private String id;
    private String role;   // "volunteer" or "victim"
    private String name;
    private String mobile; // unique per role ideally
    private Instant createdAt;

    public User() {}

    public User(String role, String name, String mobile) {
        this.role = role;
        this.name = name;
        this.mobile = mobile;
        this.createdAt = Instant.now();
    }

    // getters & setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getMobile() { return mobile; }
    public void setMobile(String mobile) { this.mobile = mobile; }
    public Instant getCreatedAt() { return createdAt; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
}