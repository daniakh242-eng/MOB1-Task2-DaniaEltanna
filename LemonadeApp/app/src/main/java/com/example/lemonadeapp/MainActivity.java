
package com.example.lemonadeapp;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    ImageView lemonImage;
    TextView instructionText;

    int stage = 1;
    int squeezeCount = 0;

    Random random = new Random();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        lemonImage = findViewById(R.id.lemonImage);
        instructionText = findViewById(R.id.instructionText);

        lemonImage.setOnClickListener(v -> {

            if (stage == 1) {

                stage = 2;

                squeezeCount = random.nextInt(5) + 2;

                lemonImage.setImageResource(R.drawable.lamoon);

                instructionText.setText(
                        "Tap the lemon to squeeze it. Remaining: "
                                + squeezeCount
                );

            } else if (stage == 2) {

                squeezeCount--;

                if (squeezeCount == 0) {

                    stage = 3;

                    lemonImage.setImageResource(R.drawable.lemonade);

                    instructionText.setText(
                            "Tap the lemonade to drink it!"
                    );

                } else {

                    instructionText.setText(
                            "Keep squeezing! Remaining: "
                                    + squeezeCount
                    );
                }

            } else if (stage == 3) {

                stage = 4;

                lemonImage.setImageResource(R.drawable.empty_glass);

                instructionText.setText(
                        "The glass is empty! Tap to start again."
                );

            } else if (stage == 4) {

                stage = 1;

                lemonImage.setImageResource(R.drawable.lemon_tree);

                instructionText.setText(
                        "Tap the lemon tree to pick a lemon"
                );

            }

        });
    }
}
