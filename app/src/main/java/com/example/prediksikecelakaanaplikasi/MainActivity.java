package com.example.prediksikecelakaanaplikasi;

import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

import com.example.prediksikecelakaanaplikasi.prediction.SimpleRiskPrediction;
import com.example.prediksikecelakaanaplikasi.vehicle.*;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.slider.Slider;

public class MainActivity extends AppCompatActivity {

    MaterialButtonToggleGroup vehicleToggle;
    Spinner spinnerRoad, spinnerWeather;
    Slider speedSlider;
    TextView tvSpeed, tvResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        vehicleToggle = findViewById(R.id.vehicleToggle);
        spinnerRoad = findViewById(R.id.spinnerRoad);
        spinnerWeather = findViewById(R.id.spinnerWeather);
        speedSlider = findViewById(R.id.speedSlider);
        tvSpeed = findViewById(R.id.tvSpeed);
        tvResult = findViewById(R.id.tvResult);

        vehicleToggle.check(R.id.btnCar);

        spinnerRoad.setAdapter(new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                new String[]{"Baik", "Basah", "Rusak"}
        ));

        spinnerWeather.setAdapter(new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                new String[]{"Cerah", "Mendung", "Hujan"}
        ));

        speedSlider.setValueFrom(0f);
        speedSlider.setValueTo(120f);
        speedSlider.setValue(65f);

        speedSlider.addOnChangeListener((slider, value, fromUser) ->
                tvSpeed.setText((int) value + " km/h")
        );

        findViewById(R.id.btnCalculate).setOnClickListener(v -> predict());
    }

    private void predict() {
        int speed = (int) speedSlider.getValue();

        Vehicle vehicle = vehicleToggle.getCheckedButtonId() == R.id.btnCar
                ? new Car()
                : new Motorcycle();

        SimpleRiskPrediction prediction = new SimpleRiskPrediction(vehicle);

        String result = prediction.calculateRisk(
                speed,
                spinnerRoad.getSelectedItem().toString(),
                spinnerWeather.getSelectedItem().toString()
        );

        tvResult.setText("Prediction Result: " + result);
    }
}
