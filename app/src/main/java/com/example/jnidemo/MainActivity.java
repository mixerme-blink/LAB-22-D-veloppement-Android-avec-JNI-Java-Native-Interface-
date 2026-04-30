package com.example.jnidemo;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    // Déclarations des méthodes natives
    // "native" = implémentation dans native-lib.cpp
    public native String helloFromJNI();
    public native int    factorial(int n);
    public native String reverseString(String s);
    public native int    sumArray(int[] values);

    // Chargement de la bibliothèque .so au démarrage de la classe
    // "native-lib" → Android cherche libNative-lib.so automatiquement
    static {
        System.loadLibrary("native-lib");
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        TextView tvHello   = findViewById(R.id.tvHello);
        TextView tvFact    = findViewById(R.id.tvFact);
        TextView tvReverse = findViewById(R.id.tvReverse);
        TextView tvArray   = findViewById(R.id.tvArray);

        // ── Test 1 : Hello World natif ──────────────────────
        tvHello.setText(helloFromJNI());

        // ── Test 2 : Factoriel ──────────────────────────────
        int fact10 = factorial(10);
        if (fact10 >= 0) {
            tvFact.setText("Factoriel de 10 = " + fact10);
        } else {
            tvFact.setText("Erreur factoriel, code = " + fact10);
        }

        // ── Test 3 : Inversion de chaîne ────────────────────
        String reversed = reverseString("JNI is powerful!");
        tvReverse.setText("Texte inverse : " + reversed);

        // ── Test 4 : Somme du tableau ───────────────────────
        int[] numbers = {10, 20, 30, 40, 50};
        int sum = sumArray(numbers);
        tvArray.setText("Somme du tableau = " + sum);
    }
}