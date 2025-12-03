package com.elarbiallam.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    // Déclaration des vues
    private TextView tvNumber1, tvNumber2, tvOperator, tvResult, tvScore;
    private Button btnAddition, btnSubtraction, btnMultiplication, btnGenerate;

    // Variables
    private int number1, number2;
    private int totalQuestions = 0;
    private Random random;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        random = new Random();

        // Récupération des vues
        tvNumber1 = findViewById(R.id.tvNumber1);
        tvNumber2 = findViewById(R.id.tvNumber2);
        tvOperator = findViewById(R.id.tvOperator);
        tvResult = findViewById(R.id.tvResult);
        tvScore = findViewById(R.id.tvScore);

        btnAddition = findViewById(R.id.btnAddition);
        btnSubtraction = findViewById(R.id.btnSubtraction);
        btnMultiplication = findViewById(R.id.btnMultiplication);
        btnGenerate = findViewById(R.id.btnGenerate);

        // Événements des boutons
        btnAddition.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculate("+");
            }
        });

        btnSubtraction.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculate("-");
            }
        });

        btnMultiplication.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculate("×");
            }
        });

        btnGenerate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                generateNumbers();
            }
        });

        // Générer le premier exercice
        generateNumbers();
    }

    // Génère deux nombres aléatoires entre 111 et 999
    private void generateNumbers() {
        number1 = random.nextInt(889) + 111; // 111 à 999
        number2 = random.nextInt(889) + 111;

        tvNumber1.setText(String.valueOf(number1));
        tvNumber2.setText(String.valueOf(number2));
        tvOperator.setText(" ? ");
        tvResult.setText("Choisissez une opération");
    }

    // Calcule et affiche le résultat
    private void calculate(String op) {
        int result;

        if (op.equals("+")) {
            result = number1 + number2;
        } else if (op.equals("-")) {
            result = number1 - number2;
        } else {
            result = number1 * number2;
        }

        tvOperator.setText(" " + op + " ");
        tvResult.setText(number1 + " " + op + " " + number2 + " = " + result);

        totalQuestions++;
        tvScore.setText("Score : " + totalQuestions + " calculs");
    }
}