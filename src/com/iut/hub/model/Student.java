package com.iut.hub.model;

import java.util.ArrayList;
import java.util.List;

public class Student extends User {
    private String batch;
    private double cgpa;
    private List<String> completedCourses = new ArrayList<>();
    private List<String> researchInterests = new ArrayList<>();

    public Student(String userId, String name, String email, String department, String passwordHash) {
        super(userId, name, email, department, passwordHash);
    }

    @Override
    public void displayDashboard() {
        System.out.println("=== STUDENT DASHBOARD: " + getName() + " (Batch " + batch + ") ===");
    }

    public String getBatch() { return batch; }
    public void setBatch(String batch) { this.batch = batch; }

    public double getCgpa() { return cgpa; }
    public void setCgpa(double cgpa) { this.cgpa = cgpa; }

    public List<String> getCompletedCourses() { return completedCourses; }
    public void setCompletedCourses(List<String> completedCourses) { this.completedCourses = completedCourses; }

    public List<String> getResearchInterests() { return researchInterests; }
    public void setResearchInterests(List<String> researchInterests) { this.researchInterests = researchInterests; }
}