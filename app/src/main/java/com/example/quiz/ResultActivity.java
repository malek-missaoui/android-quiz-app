package com.example.quiz;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

public class ResultActivity extends AppCompatActivity {

    TextView textScore, textResultTitle;
    Button buttonRetry;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        textScore = findViewById(R.id.textScore);
        textResultTitle = findViewById(R.id.textResultTitle);
        buttonRetry = findViewById(R.id.buttonRetry);

        // Récupérer le score envoyé depuis QuestionActivity
        int score = getIntent().getIntExtra("score", 0);

        // Afficher le score
        textScore.setText("Score : " + score + "/3");

        // Message selon le score
        if (score == 3) {
            textResultTitle.setText("Excellent !");
        } else if (score == 2) {
            textResultTitle.setText("Très bien !");
        } else if (score == 1) {
            textResultTitle.setText("Peut mieux faire !");
        } else {
            textResultTitle.setText("Réessaie !");
        }

        // Bouton Recommencer
        buttonRetry.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(ResultActivity.this, MainActivity.class);
                startActivity(i);
                finish();
            }
        });
    }
}
