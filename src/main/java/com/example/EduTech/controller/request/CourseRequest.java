package com.example.EduTech.controller.request;

public class CourseRequest {

    private String courseName;
    private String trainerName;
    private String duration;
    private Double fees;

    public CourseRequest() {
    }

    public CourseRequest(String courseName, String trainerName, String duration, Double fees) {
        this.courseName = courseName;
        this.trainerName = trainerName;
        this.duration = duration;
        this.fees = fees;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public String getTrainerName() {
        return trainerName;
    }

    public void setTrainerName(String trainerName) {
        this.trainerName = trainerName;
    }

    public String getDuration() {
        return duration;
    }

    public void setDuration(String duration) {
        this.duration = duration;
    }

    public Double getFees() {
        return fees;
    }

    public void setFees(Double fees) {
        this.fees = fees;
    }
}
