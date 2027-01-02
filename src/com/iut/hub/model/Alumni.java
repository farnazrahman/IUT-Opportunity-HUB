package com.iut.hub.model;

public class Alumni extends User{
    private int graduationYear;
    private String currentOrganization;
    private String country;
    private boolean availableForMentorship = true;

    public Alumni(String userId, String name, String email, String department, String passwordHash) {
        super(userId,name,email,department,passwordHash);
    }

    @Override
    public void displayDashboard(){
         System.out.println("=== ALUMNI DASHBOARD: "+getName()+" ("+currentOrganization+") ===");
    }

    public int getGraduationYear(){return graduationYear;}
    public void setGraduationYear(int graduationYear){this.graduationYear=graduationYear;}

    public String getCurrentOrganization(){ return currentOrganization; }
    public void setCurrentOrganization(String currentOrganization){this.currentOrganization=currentOrganization;}

    public String getCountry(){return country;}
    public void setCountry(String country){this.country=country;}

    public boolean isAvailableForMentorship(){return availableForMentorship;}
    public void setAvailableForMentorship(boolean availableForMentorship){this.availableForMentorship=availableForMentorship;}
}