package com.iut.hub.model;

import java.util.ArrayList;
import java.util.List;

public class Faculty extends User {
    private String designation;
    private List<String> researchDomains=new ArrayList<>();
    private boolean supervisionAvailable=true;

    public Faculty(String userId,String name,String email,String department,String passwordHash){
        super(userId,name,email,department,passwordHash);
    }

    @Override
    public void displayDashboard(){
        System.out.println("=== FACULTY DASHBOARD: " + getName()+" (" +designation+") ===");
    }

    public String getDesignation(){ return designation;}
    public void setDesignation(String designation){this.designation=designation;}

    public List<String> getResearchDomains(){ return researchDomains; }
    public void setResearchDomains(List<String> researchDomains){this.researchDomains=researchDomains;}

    public boolean isSupervisionAvailable(){return supervisionAvailable;}
    public void setSupervisionAvailable(boolean supervisionAvailable){this.supervisionAvailable=supervisionAvailable;}
}