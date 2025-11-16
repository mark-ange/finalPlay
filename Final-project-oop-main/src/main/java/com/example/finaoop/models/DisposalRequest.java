package com.example.finaoop.models;

import java.io.Serializable;

public class DisposalRequest implements Serializable {
    private String id;
    private String requesterEmail; // who submitted
    private String location;
    private String type;
    private String description;
    private String date; // ISO date string
    private String status; // Pending, In Progress, Completed, Rejected

    public DisposalRequest(String id, String requesterEmail, String location, String type, String description, String date, String status) {
        this.id = id;
        this.requesterEmail = requesterEmail;
        this.location = location;
        this.type = type;
        this.description = description;
        this.date = date;
        this.status = status;
    }

    public String getId() { return id; }
    public String getRequesterEmail() { return requesterEmail; }
    public String getLocation() { return location; }
    public String getType() { return type; }
    public String getDescription() { return description; }
    public String getDate() { return date; }
    public String getStatus() { return status; }

    public void setStatus(String status) { this.status = status; }
}
