package com.example.quiz;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

public class QuestionActivity extends AppCompatActivity {

    TextView textTitleQuestion, textQuestion;
    RadioGroup radioGroup;
    RadioButton r1, r2, r3;
    Button buttonNext;

    // TABLEAU DES QUESTIONS
    String questions[] = {
            "Quelle est la capitale de la Tunisie ?",
            "Combien font 2 + 2 ?",
            "Quelle couleur est le ciel ?"
    };

    // TABLEAU DES CHOIX
    String choix[][] = {
            {"Tunis", "Sousse", "Monastir"},
            {"3", "4", "5"},
            {"Bleu", "Vert", "Rouge"}
    };

    // INDEX DE LA BONNE RÉPONSE
    int correct[] = {0, 1, 0};

    int questionIndex = 0;
    int score = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_question);

        // Récupération des vues
        textTitleQuestion = findViewById(R.id.textTitleQuestion);
        textQuestion = findViewById(R.id.textQuestion);
        radioGroup = findViewById(R.id.radioGroup);
        r1 = findViewById(R.id.radio1);
        r2 = findViewById(R.id.radio2);
        r3 = findViewById(R.id.radio3);
        buttonNext = findViewById(R.id.buttonNext);

        // Afficher la première question
        afficherQuestion();

        buttonNext.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                int selected = radioGroup.getCheckedRadioButtonId();

                if (selected == -1) {
                    Toast.makeText(QuestionActivity.this, "Choisissez une réponse", Toast.LENGTH_SHORT).show();
                    return;
                }

                // Vérifier la réponse
                int correctAnswer = correct[questionIndex];

                if ((correctAnswer == 0 && r1.isChecked()) ||
                        (correctAnswer == 1 && r2.isChecked()) ||
                        (correctAnswer == 2 && r3.isChecked())) {

                    score++;
                }

                questionIndex++;

                if (questionIndex < questions.length) {
                    afficherQuestion();
                } else {
                    // Fin → aller à l'écran de résultat
                    Intent intent = new Intent(QuestionActivity.this, ResultActivity.class);
                    intent.putExtra("score", score);
                    startActivity(intent);
                    finish();
                }
            }
        });
    }

    // Fonction pour remplacer le texte des questions et réponses
    void afficherQuestion() {
        textTitleQuestion.setText("Question " + (questionIndex + 1));
        textQuestion.setText(questions[questionIndex]);

        r1.setText(choix[questionIndex][0]);
        r2.setText(choix[questionIndex][1]);
        r3.setText(choix[questionIndex][2]);

        radioGroup.clearCheck();
    }
}
