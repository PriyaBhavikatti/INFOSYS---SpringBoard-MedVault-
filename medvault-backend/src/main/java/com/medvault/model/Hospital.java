package com.medvault.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "hospitals")
public class Hospital {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    private String type;
    private String address;
    private Double rating;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "hospital_specialists", joinColumns = @JoinColumn(name = "hospital_id"))
    @Column(name = "specialty")
    private List<String> specialists;

    public Hospital() {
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

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public Double getRating() {
        return rating;
    }

    public void setRating(Double rating) {
        this.rating = rating;
    }

    public List<String> getSpecialists() {
        return specialists;
    }

    public void setSpecialists(List<String> specialists) {
        this.specialists = specialists;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private String name, type, address;
        private Double rating;
        private List<String> specialists;

        public Builder name(String v) {
            this.name = v;
            return this;
        }

        public Builder type(String v) {
            this.type = v;
            return this;
        }

        public Builder address(String v) {
            this.address = v;
            return this;
        }

        public Builder rating(Double v) {
            this.rating = v;
            return this;
        }

        public Builder specialists(List<String> v) {
            this.specialists = v;
            return this;
        }

        public Hospital build() {
            Hospital h = new Hospital();
            h.name = name;
            h.type = type;
            h.address = address;
            h.rating = rating;
            h.specialists = specialists;
            return h;
        }
    }
}
