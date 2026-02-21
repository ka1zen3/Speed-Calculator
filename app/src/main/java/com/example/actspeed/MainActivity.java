package com.example.actspeed;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.google.android.material.snackbar.Snackbar;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText hoursInput, minutesInput, distanceInput;
    Button btnCalculate;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Bind UI elements
        hoursInput = findViewById(R.id.hoursInput);
        minutesInput = findViewById(R.id.minutesInput);
        distanceInput = findViewById(R.id.distanceInput);
        btnCalculate = findViewById(R.id.btnCalculate);

        // Button action
        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateAverageSpeed(v);
            }
        });
    }

    private void calculateAverageSpeed(View view) {
        String hoursStr = hoursInput.getText().toString();
        String minutesStr = minutesInput.getText().toString();
        String distanceStr = distanceInput.getText().toString();

        if (hoursStr.isEmpty() || minutesStr.isEmpty() || distanceStr.isEmpty()) {

            Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        double hours = Double.parseDouble(hoursStr);
        double minutes = Double.parseDouble(minutesStr);
        double distance = Double.parseDouble(distanceStr);

        // Convert minutes to hours
        double totalHours = hours + (minutes / 60);

        if (totalHours > 0) {
            double speedKmPerHour = distance / totalHours;
            double speedMetersPerSecond = speedKmPerHour * (1000.0 / 3600.0);

            // Show result as Snackbar
            Snackbar.make(view, "Speed: " + String.format("%.2f km/h", speedKmPerHour) +
                    " | " + String.format("%.2f m/s", speedMetersPerSecond), Snackbar.LENGTH_LONG).show();
        }
    }
}
