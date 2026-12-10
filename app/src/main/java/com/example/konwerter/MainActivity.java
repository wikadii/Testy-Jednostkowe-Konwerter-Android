package com.example.konwerter;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    Button button0, button1, button2, button3, button4, button5, button6, button7, button8, button9, buttonA, buttonB, buttonC, buttonD, buttonE, buttonF, buttonOblicz;
    Spinner spinnerBase, spinneResultBase;
    TextView textViewResult;
    int fromSystem, toSystem;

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
        button0 = findViewById(R.id.button);
        button1 = findViewById(R.id.button2);
        button2 = findViewById(R.id.button3);
        button3 = findViewById(R.id.button4);
        button4 = findViewById(R.id.button5);
        button5 = findViewById(R.id.button6);
        button6 = findViewById(R.id.button7);
        button7 = findViewById(R.id.button8);
        button8 = findViewById(R.id.button9);
        button9 = findViewById(R.id.button10);
        buttonA = findViewById(R.id.button11);
        buttonB = findViewById(R.id.button12);
        buttonC = findViewById(R.id.button13);
        buttonD = findViewById(R.id.button14);
        buttonE = findViewById(R.id.button15);
        buttonF= findViewById(R.id.button16);
        buttonOblicz= findViewById(R.id.button18);

        textViewResult = findViewById(R.id.textViewWynik);

        Button[] buttons = new Button[]{
                button0, button1, button2, button3, button4, button5, button6, button7, button8, button9, buttonA, buttonB, buttonC, buttonD, buttonE, buttonF, buttonOblicz
        };
        spinnerBase = findViewById(R.id.spinnerBase);
        spinneResultBase = findViewById(R.id.spinnerResultBase);

        spinnerBase.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int position, long l) {
                fromSystem = position + 2;
                for (int i = 0; i < position; i++){
                    buttons[i].setEnabled(true);
                }
                for (int i = position + 2; i < buttons.length; i++) {
                    buttons[i].setEnabled(false);
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {

            }
        });

        spinneResultBase.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                toSystem = i + 2;
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {

            }
        });
        for (int i = 0; i < buttons.length; i++) {
            if(i < 10){
                int end = i;
                buttons[i].setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        if(textViewResult.getText().toString().equals("0")){
                            textViewResult.setText("");
                        }
                        //TODO:UWZGLEDNIC LITERY
                        textViewResult.setText(textViewResult.getText().toString() + end);
                    }
                });
            }
        }
        buttonOblicz.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String numTxt =  textViewResult.getText().toString();
                int num =  Calculator.konwertujNaDziesietny(fromSystem, numTxt);
                String numConverted = Calculator.konwertujZDziesietnego(toSystem, num);
                textViewResult.setText(numConverted);

            }
        });
        //TODO: DODAC PRZYCISK WYCZYSC

    }
}