package com.wipro.swcs.entity;

public class CollectionPoint {

    private String pointId;
    private String areaName;
    private String status;

    public CollectionPoint(String pointId, String areaName, String status) {
        this.pointId = pointId;
        this.areaName = areaName;
        this.status = status;
    }

    public String getPointId() {
        return pointId;
    }

    public void setPointId(String pointId) {
        this.pointId = pointId;
    }

    public String getAreaName() {
        return areaName;
    }

    public void setAreaName(String areaName) {
        this.areaName = areaName;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "CollectionPoint [pointId=" + pointId +
                ", areaName=" + areaName +
                ", status=" + status + "]";
    }
}