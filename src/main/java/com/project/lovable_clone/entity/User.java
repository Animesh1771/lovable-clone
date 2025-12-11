package com.project.lovable_clone.entity;

import java.time.Instant;

public class User {
    public User(Long id, Instant deletedAt, String email, Instant updateAt, Instant createAt, String name, String passwordHash) {
        this.id = id;
        this.deletedAt = deletedAt;
        this.email = email;
        this.updateAt = updateAt;
        this.createAt = createAt;
        this.name = name;
        this.passwordHash = passwordHash;
    }

    private Long id;
    private String email;
    private String passwordHash;
    private String name;
    private Instant createAt;
    private Instant updateAt;
    private Instant deletedAt;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Instant getCreateAt() {
        return createAt;
    }

    public void setCreateAt(Instant createAt) {
        this.createAt = createAt;
    }

    public Instant getUpdateAt() {
        return updateAt;
    }

    public void setUpdateAt(Instant updateAt) {
        this.updateAt = updateAt;
    }

    public Instant getDeletedAt() {
        return deletedAt;
    }

    public void setDeletedAt(Instant deletedAt) {
        this.deletedAt = deletedAt;
    }

}
