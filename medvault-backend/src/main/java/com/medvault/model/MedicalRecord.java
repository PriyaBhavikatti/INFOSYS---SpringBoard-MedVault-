package com.medvault.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "medical_records")
public class MedicalRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "patient_id", nullable = false)
    private User patient;

    @Column(nullable = false)
    private String name;

    private String category;
    private String hospital;
    private String doctor;
    private String notes;
    private String fileName;
    private String fileSize;
    private String icon;
    private boolean consentGranted = false;

    @Column(name = "uploaded_at")
    private LocalDateTime uploadedAt;

    @PrePersist
    protected void onCreate() {
        uploadedAt = LocalDateTime.now();
    }

    public MedicalRecord() {
    }

    // Getters & Setters
    public Long getId() {
        return id;
    }

    public User getPatient() {
        return patient;
    }

    public void setPatient(User patient) {
        this.patient = patient;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getHospital() {
        return hospital;
    }

    public void setHospital(String hospital) {
        this.hospital = hospital;
    }

    public String getDoctor() {
        return doctor;
    }

    public void setDoctor(String doctor) {
        this.doctor = doctor;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public String getFileSize() {
        return fileSize;
    }

    public void setFileSize(String fileSize) {
        this.fileSize = fileSize;
    }

    public String getIcon() {
        return icon;
    }

    public void setIcon(String icon) {
        this.icon = icon;
    }

    public boolean isConsentGranted() {
        return consentGranted;
    }

    public void setConsentGranted(boolean consentGranted) {
        this.consentGranted = consentGranted;
    }

    public LocalDateTime getUploadedAt() {
        return uploadedAt;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private User patient;
        private String name, category, hospital, doctor, notes, fileName, fileSize, icon;
        private boolean consentGranted = false;

        public Builder patient(User v) {
            this.patient = v;
            return this;
        }

        public Builder name(String v) {
            this.name = v;
            return this;
        }

        public Builder category(String v) {
            this.category = v;
            return this;
        }

        public Builder hospital(String v) {
            this.hospital = v;
            return this;
        }

        public Builder doctor(String v) {
            this.doctor = v;
            return this;
        }

        public Builder notes(String v) {
            this.notes = v;
            return this;
        }

        public Builder fileName(String v) {
            this.fileName = v;
            return this;
        }

        public Builder fileSize(String v) {
            this.fileSize = v;
            return this;
        }

        public Builder icon(String v) {
            this.icon = v;
            return this;
        }

        public Builder consentGranted(boolean v) {
            this.consentGranted = v;
            return this;
        }

        public MedicalRecord build() {
            MedicalRecord r = new MedicalRecord();
            r.patient = patient;
            r.name = name;
            r.category = category;
            r.hospital = hospital;
            r.doctor = doctor;
            r.notes = notes;
            r.fileName = fileName;
            r.fileSize = fileSize;
            r.icon = icon;
            r.consentGranted = consentGranted;
            return r;
        }
    }
}
