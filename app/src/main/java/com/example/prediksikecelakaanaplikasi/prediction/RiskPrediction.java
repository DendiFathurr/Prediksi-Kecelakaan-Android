package com.example.prediksikecelakaanaplikasi.prediction;

import com.example.prediksikecelakaanaplikasi.vehicle.Vehicle;

public abstract class RiskPrediction {

    protected Vehicle vehicle;

    public RiskPrediction(Vehicle vehicle) {
        this.vehicle = vehicle;
    }

    public abstract String calculateRisk(
            int speed,
            String roadCondition,
            String weather
    );
}
