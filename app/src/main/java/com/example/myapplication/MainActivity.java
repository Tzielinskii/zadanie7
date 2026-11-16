package com.example.myapplication;

import android.os.Bundle;
import android.os.Handler;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private TextView licznik, komunikat, trafieniaText;
    private Button start, stop;

    private Handler handler = new Handler();
    private Runnable runnable;

    private int cyfra = 0;
    private int trafienia = 0;
    private int czas = 500;
    private boolean dziala = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        licznik = findViewById(R.id.licznik);
        komunikat = findViewById(R.id.komunikat);
        trafieniaText = findViewById(R.id.trafienia);
        start = findViewById(R.id.start);
        stop = findViewById(R.id.stop);

        stop.setEnabled(false);

        runnable = new Runnable() {
            @Override
            public void run() {
                cyfra = (cyfra + 1) % 10;
                licznik.setText(String.valueOf(cyfra));
                handler.postDelayed(this, czas);
            }
        };

        start.setOnClickListener(v -> {
            if (!dziala) {
                cyfra = 0;
                licznik.setText("0");
                komunikat.setText("");

                dziala = true;
                start.setEnabled(false);
                stop.setEnabled(true);

                handler.postDelayed(runnable, czas);
            }
        });

        stop.setOnClickListener(v -> {
            if (dziala) {
                handler.removeCallbacks(runnable);

                dziala = false;
                start.setEnabled(true);
                stop.setEnabled(false);

                if (cyfra == 7) {
                    komunikat.setText("Trafienie!");
                    trafienia++;
                    czas = Math.max(200, czas - 50);
                } else {
                    komunikat.setText("Pudło! Zatrzymano na " + cyfra);
                }

                trafieniaText.setText("Trafienia: " + trafienia);
            }
        });
    }

    @Override
    protected void onDestroy() {
        handler.removeCallbacks(runnable);
        super.onDestroy();
    }
}