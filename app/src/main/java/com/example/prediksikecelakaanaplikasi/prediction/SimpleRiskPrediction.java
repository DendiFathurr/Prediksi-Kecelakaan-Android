package com.example.prediksikecelakaanaplikasi.prediction;

import com.example.prediksikecelakaanaplikasi.vehicle.Vehicle;

public class SimpleRiskPrediction extends RiskPrediction {

    public SimpleRiskPrediction(Vehicle vehicle) {
        super(vehicle);
    }

    @Override
    public String calculateRisk(int speed, String road, String weather) {
        double score = 0;

        if (speed > 80) score += 3;
        else if (speed > 40) score += 2;
        else score += 1;

        if (road.equals("Rusak")) score += 3;
        else if (road.equals("Basah")) score += 2;

        if (weather.equals("Hujan")) score += 3;
        else if (weather.equals("Mendung")) score += 2;

        score *= vehicle.getRiskMultiplier();

        if (score >= 8) return "RISIKO TINGGI";
        else if (score >= 5) return "RISIKO SEDANG";
        else return "RISIKO RENDAH";
    }
}
