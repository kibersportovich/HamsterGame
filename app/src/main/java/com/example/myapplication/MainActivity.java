package com.example.myapplication;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        synchronizeAllWithCurrentHamster();

        TextView text = findViewById(R.id.text);
        text.setText(String.format("Количество кликов: %d", clicks));
    }

    private enum Hamster
    {
        LittleHamster,
        MiddleHamster,
        SteroidHamster,
        SuperSteroidHamster;
    }

    static Hamster currentHamster = Hamster.LittleHamster;

    static int clicks = 0;


    public void onCick(View view) {
        clicks += 1;

        TextView text = findViewById(R.id.text);
        ProgressBar pb = findViewById(R.id.progressBar);
        ImageView image = findViewById(R.id.image);

        text.setText(String.format("Количество кликов: %d", clicks));


        switch (clicks) {
            case 10:
                currentHamster = Hamster.MiddleHamster;
                synchronizeAllWithCurrentHamster();

                AlertDialog.Builder dlgAlert = new AlertDialog.Builder(this);
                dlgAlert.setTitle("Ого");
                dlgAlert.setMessage("чувак, а наш хомяк растёт, поздравляю");
                dlgAlert.setPositiveButton("OK", null);
                dlgAlert.setCancelable(true);
                dlgAlert.create().show();
                break;
            case 50:
                currentHamster = Hamster.SteroidHamster;
                synchronizeAllWithCurrentHamster();

                dlgAlert = new AlertDialog.Builder(this);
                dlgAlert.setTitle("Ничо се");
                dlgAlert.setMessage("чувак, он становится всё больше");
                dlgAlert.setPositiveButton("OK", null);
                dlgAlert.setCancelable(true);
                dlgAlert.create().show();
                break;
            case 100:
                currentHamster = Hamster.SuperSteroidHamster;
                synchronizeAllWithCurrentHamster();

                dlgAlert = new AlertDialog.Builder(this);
                dlgAlert.setTitle("Это что за монстр...");
                dlgAlert.setMessage("Бро, Теперь он просто огромен, думаю на этом пора закончить... В Общем... Ты прошёл игру, поздравляю!!!>");
                dlgAlert.setPositiveButton("OK", null);
                dlgAlert.setCancelable(true);
                dlgAlert.create().show();
                break;
        }

        pb.setProgress(clicks);

    }

    private void synchronizeAllWithCurrentHamster()
    {
        ProgressBar pb = findViewById(R.id.progressBar);
        ImageView image = findViewById(R.id.image);

        switch (currentHamster) {
            case LittleHamster:
                pb.setMax(10);
                pb.setMin(0);
                image.setImageResource(R.drawable.little_hamster);
                break;
            case MiddleHamster:
                pb.setMax(50);
                pb.setMin(10);
                image.setImageResource(R.drawable.middle_hamster);
                break;
            case SteroidHamster:
                pb.setMax(100);
                pb.setMin(50);
                image.setImageResource(R.drawable.steroid_hamster);
                break;
            case SuperSteroidHamster:
                pb.setMax(100);
                pb.setMin(100);
                image.setImageResource(R.drawable.super_steroid_hamster);
                break;
        }
    }
}