package com.iut.hub.model;

public class CollaborationEntry {
    private String coworkerId;
    private String title;
    private String status;

    public CollaborationEntry(String coworkerId, String title, String status) {
        this.coworkerId = coworkerId;
        this.title = title;
        this.status = status;
    }

    public String getCoworkerId() { return coworkerId; }
    public void setCoworkerId(String coworkerId) { this.coworkerId = coworkerId; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}