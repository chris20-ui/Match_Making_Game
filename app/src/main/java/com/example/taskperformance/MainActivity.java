package com.example.taskperformance;

import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class MainActivity extends AppCompatActivity {

    TextView tvStatus;
    Button[] cards = new Button[12];

    // Using brand new cute animal emojis
    String[] stickers = {
            "🦋", "🦋",
            "🐝", "🐝",
            "🐢", "🐢",
            "🦉", "🦉",
            "🐬", "🐬",
            "🦢", "🦢"
    };

    ArrayList<String> shuffledCards = new ArrayList<>();

    int firstIndex = -1;
    int secondIndex = -1;
    boolean isBusy = false;
    int matchedPairs = 0;

    Handler handler = new Handler(Looper.getMainLooper());

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvStatus = findViewById(R.id.tvStatus);

        cards[0] = findViewById(R.id.card0);
        cards[1] = findViewById(R.id.card1);
        cards[2] = findViewById(R.id.card2);
        cards[3] = findViewById(R.id.card3);
        cards[4] = findViewById(R.id.card4);
        cards[5] = findViewById(R.id.card5);
        cards[6] = findViewById(R.id.card6);
        cards[7] = findViewById(R.id.card7);
        cards[8] = findViewById(R.id.card8);
        cards[9] = findViewById(R.id.card9);
        cards[10] = findViewById(R.id.card10);
        cards[11] = findViewById(R.id.card11);

        for (int i = 0; i < cards.length; i++) {
            final int index = i;
            cards[i].setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    flipCard(index);
                }
            });
        }

        startGame();
    }

    private void startGame() {
        shuffledCards.clear();
        shuffledCards.addAll(Arrays.asList(stickers));
        Collections.shuffle(shuffledCards);

        firstIndex = -1;
        secondIndex = -1;
        isBusy = false;
        matchedPairs = 0;

        for (int i = 0; i < cards.length; i++) {
            cards[i].setText("🐾");
            cards[i].setEnabled(true);
            cards[i].setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#FFFFFF")));
        }

        if (tvStatus != null) {
            tvStatus.setText("");
        }
    }

    private void flipCard(int index) {
        if (isBusy) {
            return;
        }

        if (!cards[index].isEnabled()) {
            return;
        }

        if (index == firstIndex) {
            return;
        }

        cards[index].setText(shuffledCards.get(index));

        if (firstIndex == -1) {
            firstIndex = index;
            return;
        }

        secondIndex = index;
        isBusy = true;

        if (shuffledCards.get(firstIndex).equals(shuffledCards.get(secondIndex))) {
            cards[firstIndex].setEnabled(false);
            cards[secondIndex].setEnabled(false);

            // Match color set to Light Blue (Bright color match)
            cards[firstIndex].setBackgroundTintList(
                    ColorStateList.valueOf(Color.parseColor("#ADD8E6"))
            );
            cards[secondIndex].setBackgroundTintList(
                    ColorStateList.valueOf(Color.parseColor("#ADD8E6"))
            );

            matchedPairs++;
            if (tvStatus != null) tvStatus.setText("Great Job!");

            firstIndex = -1;
            secondIndex = -1;
            isBusy = false;

            if (matchedPairs == 6) {
                if (tvStatus != null) tvStatus.setText("congrats you completed the game");
            }

        } else {
            if (tvStatus != null) tvStatus.setText("");

            final int tempFirst = firstIndex;
            final int tempSecond = secondIndex;

            handler.postDelayed(new Runnable() {
                @Override
                public void run() {
                    cards[tempFirst].setText("🐾");
                    cards[tempSecond].setText("🐾");
                    
                    cards[tempFirst].setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#FFFFFF")));
                    cards[tempSecond].setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#FFFFFF")));

                    firstIndex = -1;
                    secondIndex = -1;
                    isBusy = false;
                }
            }, 800);
        }
    }
}
