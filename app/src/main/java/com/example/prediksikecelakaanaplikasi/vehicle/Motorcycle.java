package com.example.prediksikecelakaanaplikasi.vehicle;

public class Motorcycle implements Vehicle {

    @Override
    public String getVehicleType() {
        return "Motor";
    }

    @Override
    public double getRiskMultiplier() {
        return 1.5;
    }
}
