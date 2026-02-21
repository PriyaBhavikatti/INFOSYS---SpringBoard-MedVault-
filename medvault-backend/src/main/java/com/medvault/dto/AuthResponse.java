package com.medvault.dto;

public class AuthResponse {
    private String token;
    private String role;
    private Long userId;
    private String name;
    private String email;
    private Long doctorId;

    public AuthResponse() {
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Long getDoctorId() {
        return doctorId;
    }

    public void setDoctorId(Long doctorId) {
        this.doctorId = doctorId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private String token, role, name, email;
        private Long userId, doctorId;

        public Builder token(String v) {
            this.token = v;
            return this;
        }

        public Builder role(String v) {
            this.role = v;
            return this;
        }

        public Builder userId(Long v) {
            this.userId = v;
            return this;
        }

        public Builder name(String v) {
            this.name = v;
            return this;
        }

        public Builder email(String v) {
            this.email = v;
            return this;
        }

        public Builder doctorId(Long v) {
            this.doctorId = v;
            return this;
        }

        public AuthResponse build() {
            AuthResponse r = new AuthResponse();
            r.token = token;
            r.role = role;
            r.userId = userId;
            r.name = name;
            r.email = email;
            r.doctorId = doctorId;
            return r;
        }
    }
}
