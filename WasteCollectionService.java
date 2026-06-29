package com.wipro.swcs.service;

import java.util.ArrayList;
import com.wipro.swcs.entity.*;

public class WasteCollectionService {

    ArrayList<Vehicle> vehicles;
    ArrayList<CollectionPoint> points;
    ArrayList<PickupRecord> pickups;
    ArrayList<Complaint> complaints;

    public WasteCollectionService(ArrayList<Vehicle> vehicles,
                                  ArrayList<CollectionPoint> points,
                                  ArrayList<PickupRecord> pickups,
                                  ArrayList<Complaint> complaints) {

        this.vehicles = vehicles;
        this.points = points;
        this.pickups = pickups;
        this.complaints = complaints;
    }

    public void addVehicle(Vehicle v) {
        vehicles.add(v);
    }

    public Vehicle findVehicle(String vehicleId) {

        for(int i = 0; i < vehicles.size(); i++) {
            if(vehicles.get(i).getVehicleId().equals(vehicleId)) {
                return vehicles.get(i);
            }
        }

        return null;
    }

    public void addCollectionPoint(CollectionPoint cp) {
        cp.setStatus("PENDING");
        points.add(cp);
    }

    public CollectionPoint findCollectionPoint(String pointId) {

        for(int i = 0; i < points.size(); i++) {
            if(points.get(i).getPointId().equals(pointId)) {
                return points.get(i);
            }
        }

        return null;
    }

    public void markPickup(String recordId, String pointId, String date, String notes) {

        CollectionPoint cp = findCollectionPoint(pointId);

        if(cp != null) {
            PickupRecord pr = new PickupRecord(recordId, pointId, date, notes);
            pickups.add(pr);

            cp.setStatus("COLLECTED");
            System.out.println("Pickup completed successfully");
        }
        else {
            System.out.println("Collection point not found");
        }
    }

    public void markMissedPickup(String pointId, String reason) {

        CollectionPoint cp = findCollectionPoint(pointId);

        if(cp != null) {
            cp.setStatus("MISSED");
            System.out.println("Pickup missed: " + reason);
        }
        else {
            System.out.println("Collection point not found");
        }
    }

    public void registerComplaint(Complaint c) {

        CollectionPoint cp = findCollectionPoint(c.getPointId());

        if(cp != null) {
            complaints.add(c);
            System.out.println("Complaint registered");
        }
        else {
            System.out.println("Invalid collection point");
        }
    }

    public ArrayList<PickupRecord> getPickupHistory(String pointId) {

        ArrayList<PickupRecord> list = new ArrayList<>();

        for(int i = 0; i < pickups.size(); i++) {
            if(pickups.get(i).getPointId().equals(pointId)) {
                list.add(pickups.get(i));
            }
        }

        return list;
    }

    public ArrayList<Complaint> getComplaintsForPoint(String pointId) {

        ArrayList<Complaint> list = new ArrayList<>();

        for(int i = 0; i < complaints.size(); i++) {
            if(complaints.get(i).getPointId().equals(pointId)) {
                list.add(complaints.get(i));
            }
        }

        return list;
    }

    public String generateDailySummary() {

        int collected = 0;
        int missed = 0;
        int pending = 0;

        for(int i = 0; i < points.size(); i++) {

            if(points.get(i).getStatus().equals("COLLECTED")) {
                collected++;
            }
            else if(points.get(i).getStatus().equals("MISSED")) {
                missed++;
            }
            else {
                pending++;
            }
        }

        String result = "";

        result = result + "Total Vehicles: " + vehicles.size() + "\n";
        result = result + "Total Collection Points: " + points.size() + "\n";
        result = result + "Collected Points: " + collected + "\n";
        result = result + "Missed Points: " + missed + "\n";
        result = result + "Pending Points: " + pending + "\n";
        result = result + "Total Pickups: " + pickups.size() + "\n";
        result = result + "Total Complaints: " + complaints.size();

        return result;
    }
}