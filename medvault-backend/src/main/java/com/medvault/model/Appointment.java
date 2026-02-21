package com.medvault.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "appointments")
public class Appointment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "patient_id", nullable = false)
    private User patient;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "doctor_id", nullable = false)
    private Doctor doctor;

    @Column(nullable = false)
    private String date;

    private String time;

    @Column(length = 2000)
    private String reason;

    @Enumerated(EnumType.STRING)
    private Status status = Status.PENDING;

    private String reportFileName;
    private Integer feedbackRating;

    @Column(length = 1000)
    private String feedbackComment;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }

    public enum Status {
        PENDING, ACCEPTED, DECLINED, COMPLETED
    }

    public Appointment() {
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

    public Doctor getDoctor() {
        return doctor;
    }

    public void setDoctor(Doctor doctor) {
        this.doctor = doctor;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public String getReportFileName() {
        return reportFileName;
    }

    public void setReportFileName(String reportFileName) {
        this.reportFileName = reportFileName;
    }

    public Integer getFeedbackRating() {
        return feedbackRating;
    }

    public void setFeedbackRating(Integer feedbackRating) {
        this.feedbackRating = feedbackRating;
    }

    public String getFeedbackComment() {
        return feedbackComment;
    }

    public void setFeedbackComment(String feedbackComment) {
        this.feedbackComment = feedbackComment;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private User patient;
        private Doctor doctor;
        private String date, time, reason, reportFileName;
        private Status status = Status.PENDING;

        public Builder patient(User v) {
            this.patient = v;
            return this;
        }

        public Builder doctor(Doctor v) {
            this.doctor = v;
            return this;
        }

        public Builder date(String v) {
            this.date = v;
            return this;
        }

        public Builder time(String v) {
            this.time = v;
            return this;
        }

        public Builder reason(String v) {
            this.reason = v;
            return this;
        }

        public Builder status(Status v) {
            this.status = v;
            return this;
        }

        public Builder reportFileName(String v) {
            this.reportFileName = v;
            return this;
        }

        public Appointment build() {
            Appointment a = new Appointment();
            a.patient = patient;
            a.doctor = doctor;
            a.date = date;
            a.time = time;
            a.reason = reason;
            a.status = status;
            a.reportFileName = reportFileName;
            return a;
        }
    }
}
