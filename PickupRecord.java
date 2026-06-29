package com.wipro.swcs.entity;

public class PickupRecord {

    private String recordId;
    private String pointId;
    private String date;
    private String notes;

    public PickupRecord(String recordId, String pointId, String date, String notes) {
        this.recordId = recordId;
        this.pointId = pointId;
        this.date = date;
        this.notes = notes;
    }

    public String getRecordId() {
        return recordId;
    }

    public void setRecordId(String recordId) {
        this.recordId = recordId;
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

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    @Override
    public String toString() {
        return "PickupRecord [recordId=" + recordId +
                ", pointId=" + pointId +
                ", date=" + date +
                ", notes=" + notes + "]";
    }
}