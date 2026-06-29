package com.wipro.swcs.entity;

public class Complaint {

    private String complaintId;
    private String pointId;
    private String date;
    private String description;

    public Complaint(String complaintId, String pointId, String date, String description) {
        this.complaintId = complaintId;
        this.pointId = pointId;
        this.date = date;
        this.description = description;
    }

    public String getComplaintId() {
        return complaintId;
    }

    public void setComplaintId(String complaintId) {
        this.complaintId = complaintId;
    }

    public String getPointId() {
        return pointId;
    }

    public void setPointId(String pointId) {
        this.pointId = pointId;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return "Complaint [complaintId=" + complaintId +
                ", pointId=" + pointId +
                ", date=" + date +
                ", description=" + description + "]";
    }
}