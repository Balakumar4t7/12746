package com.Bala.Solution.model;

import java.util.ArrayList;
import java.util.List;

public class Vehicle {

    List<Vehicle> vehicleList= new ArrayList<>();

    private int ID;
    private int MechanicHours;

    public List<Vehicle> getVehicleList() {
        return vehicleList;
    }

    public void setVehicleList(List<Vehicle> vehicleList) {
        this.vehicleList = vehicleList;
    }

    public int getID() {
        return ID;
    }

    public void setID(int ID) {
        this.ID = ID;
    }

    public int getMechanicHours() {
        return MechanicHours;
    }

    public void setMechanicHours(int mechanicHours) {
        MechanicHours = mechanicHours;
    }
}
