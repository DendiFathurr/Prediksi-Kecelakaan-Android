package com.example.prediksikecelakaanaplikasi.vehicle;

public class Car implements Vehicle {

    @Override
    public String getVehicleType() {
        return "Mobil";
    }

    @Override
    public double getRiskMultiplier() {
        return 1.0;
    }
}
