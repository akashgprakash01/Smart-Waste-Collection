package com.wipro.swcs.main;

import java.util.ArrayList;

import com.wipro.swcs.entity.CollectionPoint;
import com.wipro.swcs.entity.Complaint;
import com.wipro.swcs.entity.PickupRecord;
import com.wipro.swcs.entity.Vehicle;
import com.wipro.swcs.service.WasteCollectionService;

public class Main {

    public static void main(String[] args) {

        ArrayList<Vehicle> vehicles = new ArrayList<>();
        vehicles.add(new Vehicle("V001", "Ramesh Kumar", "Route-A"));

        ArrayList<CollectionPoint> points = new ArrayList<>();
        points.add(new CollectionPoint("P001", "MG Road", "PENDING"));
        points.add(new CollectionPoint("P002", "Park Street", "PENDING"));

        ArrayList<PickupRecord> pickups = new ArrayList<>();
        ArrayList<Complaint> complaints = new ArrayList<>();

        WasteCollectionService service =
                new WasteCollectionService(vehicles, points, pickups, complaints);

        try {

            service.markPickup(
                    "R001",
                    "P001",
                    "2025-08-10",
                    "Bin full; collected successfully"
            );

            service.markMissedPickup(
                    "P002",
                    "Vehicle could not access narrow lane"
            );

            Complaint c1 = new Complaint(
                    "C001",
                    "P002",
                    "2025-08-10",
                    "Garbage overflow, urgent attention needed"
            );

            service.registerComplaint(c1);

            System.out.println("--- Daily Summary ---");
            System.out.println(service.generateDailySummary());

            System.out.println("--- Pickup History for P001 ---");
            System.out.println(service.getPickupHistory("P001"));

            System.out.println("--- Complaints for P002 ---");
            System.out.println(service.getComplaintsForPoint("P002"));

        } catch (Exception ex) {
            System.out.println(ex.getMessage());
        }
    }
}