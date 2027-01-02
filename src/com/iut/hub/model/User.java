package com.iut.hub.model;

import java.util.ArrayList;
import java.util.List;

public abstract class User{
    private String userId;
    private String name;
    private String email;
    private String department;
    private String passwordHash;
    private List<String> skills = new ArrayList<>();
    private List<String> degrees = new ArrayList<>();
    private List<CollaborationEntry> bioCollaborations = new ArrayList<>();

    public User(String userId, String name, String email, String department, String passwordHash) {
        this.userId = userId;
        this.name = name;
        this.email = email;
        this.department = department;
        this.passwordHash = passwordHash;
    }

    public void addCollaborationToBio(CollaborationEntry entry) {
        this.bioCollaborations.add(entry);
    }

    public abstract void displayDashboard();

    // Getters and Setters
    public String getUserId(){return userId;}
    public void setUserId(String userId) { this.userId = userId; }

    public String getName(){ return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail(){ return email; }
    public void setEmail(String email) { this.email = email; }

    public String getDepartment(){ return department; }
    public void setDepartment(String department) { this.department = department; }

    public String getPasswordHash(){ return passwordHash; }
    public void setPasswordHash(String passwordHash) { this.passwordHash = passwordHash; }

    public List<String> getSkills(){ return skills; }
    public void setSkills(List<String> skills) { this.skills = skills; }

    public List<String> getDegrees(){ return degrees; }
    public void setDegrees(List<String> degrees){ this.degrees = degrees; }

    public List<CollaborationEntry> getBioCollaborations(){ return bioCollaborations; }
    public void setBioCollaborations(List<CollaborationEntry> bioCollaborations){ this.bioCollaborations = bioCollaborations; }
}