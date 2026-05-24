package com.lab3.model;

public class User {
    private int    id;
    private String username;
    private String fullName;
    private String role;

    public User() {}
    public User(int id, String username, String fullName, String role) {
        this.id = id; this.username = username;
        this.fullName = fullName; this.role = role;
    }

    public int    getId()       { return id; }
    public String getUsername() { return username; }
    public String getFullName() { return fullName; }
    public String getRole()     { return role; }

    public void setId(int id)             { this.id = id; }
    public void setUsername(String u)     { this.username = u; }
    public void setFullName(String fn)    { this.fullName = fn; }
    public void setRole(String r)         { this.role = r; }
}
