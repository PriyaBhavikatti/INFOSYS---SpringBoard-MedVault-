package com.medvault.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "doctors")
public class Doctor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    private String specialty;
    private String experience;
    private String bio;
    private String availability;
    private String phone;
    private String email;
    private String initial;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "hospital_id")
    private Hospital hospital;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "doctor_services", joinColumns = @JoinColumn(name = "doctor_id"))
    @Column(name = "service")
    private List<String> services;

    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "user_id")
    private User user;

    public Doctor() {
    }

    // Getters & Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSpecialty() {
        return specialty;
    }

    public void setSpecialty(String specialty) {
        this.specialty = specialty;
    }

    public String getExperience() {
        return experience;
    }

    public void setExperience(String experience) {
        this.experience = experience;
    }

    public String getBio() {
        return bio;
    }

    public void setBio(String bio) {
        this.bio = bio;
    }

    public String getAvailability() {
        return availability;
    }

    public void setAvailability(String availability) {
        this.availability = availability;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getInitial() {
        return initial;
    }

    public void setInitial(String initial) {
        this.initial = initial;
    }

    public Hospital getHospital() {
        return hospital;
    }

    public void setHospital(Hospital hospital) {
        this.hospital = hospital;
    }

    public List<String> getServices() {
        return services;
    }

    public void setServices(List<String> services) {
        this.services = services;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private String name, specialty, experience, bio, availability, phone, email, initial;
        private Hospital hospital;
        private List<String> services;
        private User user;

        public Builder name(String v) {
            this.name = v;
            return this;
        }

        public Builder specialty(String v) {
            this.specialty = v;
            return this;
        }

        public Builder experience(String v) {
            this.experience = v;
            return this;
        }

        public Builder bio(String v) {
            this.bio = v;
            return this;
        }

        public Builder availability(String v) {
            this.availability = v;
            return this;
        }

        public Builder phone(String v) {
            this.phone = v;
            return this;
        }

        public Builder email(String v) {
            this.email = v;
            return this;
        }

        public Builder initial(String v) {
            this.initial = v;
            return this;
        }

        public Builder hospital(Hospital v) {
            this.hospital = v;
            return this;
        }

        public Builder services(List<String> v) {
            this.services = v;
            return this;
        }

        public Builder user(User v) {
            this.user = v;
            return this;
        }

        public Doctor build() {
            Doctor d = new Doctor();
            d.name = name;
            d.specialty = specialty;
            d.experience = experience;
            d.bio = bio;
            d.availability = availability;
            d.phone = phone;
            d.email = email;
            d.initial = initial;
            d.hospital = hospital;
            d.services = services;
            d.user = user;
            return d;
        }
    }
}
