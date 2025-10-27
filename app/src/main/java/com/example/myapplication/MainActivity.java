package com.example.myapplication;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    TextView tx;
    Button btn1, btn2, btn3, btn4, btn5, btn6, btn7, btn8, btn9, btn0, minus, plus, div, mul, clear, equal;
    double n1;
    double n2;
    String op = "";
    boolean click = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.layout);
        tx = findViewById(R.id.txt);

        btn1 = findViewById(R.id.btn1);
        btn2 = findViewById(R.id.btn2);
        btn3 = findViewById(R.id.btn3);
        btn4 = findViewById(R.id.btn4);
        btn5 = findViewById(R.id.btn5);
        btn6 = findViewById(R.id.btn6);
        btn7 = findViewById(R.id.btn7);
        btn8 = findViewById(R.id.btn8);
        btn9 = findViewById(R.id.btn9);
        btn0 = findViewById(R.id.btn0);

        minus = findViewById(R.id.Minbtn);
        plus = findViewById(R.id.Plusbtn);
        div = findViewById(R.id.Divbtn);
        mul = findViewById(R.id.Mulbtn);
        clear = findViewById(R.id.clear);
        equal = findViewById(R.id.Eqbtn);

        btn0.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (click) {
                    tx.setText("");
                    click = false;
                }
                if (tx.getText().toString().equals("0")) {
                    tx.setText("");
                }

                tx.setText(tx.getText().toString() + "0");
            }
        });

        btn1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (click) {
                    tx.setText("");
                    click = false;
                }
                if (tx.getText().toString().equals("0")) {
                    tx.setText("");
                }
                tx.setText(tx.getText().toString() + "1");
            }
        });

        btn2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (click) {
                    tx.setText("");
                    click = false;
                }
                if (tx.getText().toString().equals("0")) {
                    tx.setText("");
                }
                tx.setText(tx.getText().toString() + "2");
            }
        });
        btn3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (click) {
                    tx.setText("");
                    click = false;
                }
                if (tx.getText().toString().equals("0")) {
                    tx.setText("");
                }
                tx.setText(tx.getText().toString() + "3");
            }
        });
        btn4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (click) {
                    tx.setText("");
                    click = false;
                }
                if (tx.getText().toString().equals("0")) {
                    tx.setText("");
                }
                tx.setText(tx.getText().toString() + "4");
            }
        });
        btn5.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (click) {
                    tx.setText("");
                    click = false;
                }
                if (tx.getText().toString().equals("0")) {
                    tx.setText("");
                }
                tx.setText(tx.getText().toString() + "5");
            }
        });
        btn6.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (click) {
                    tx.setText("");
                    click = false;
                }
                if (tx.getText().toString().equals("0")) {
                    tx.setText("");
                }
                tx.setText(tx.getText().toString() + "6");
            }
        });
        btn7.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (click) {
                    tx.setText("");
                    click = false;
                }
                if (tx.getText().toString().equals("0")) {
                    tx.setText("");
                }

                tx.setText(tx.getText().toString() + "7");
            }
        });
        btn8.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (click) {
                    tx.setText("");
                    click = false;
                }
                if (tx.getText().toString().equals("0")) {
                    tx.setText("");
                }

                tx.setText(tx.getText().toString() + "8");
            }
        });
        btn9.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (click) {
                    tx.setText("");
                    click = false;
                }
                if (tx.getText().toString().equals("0")) {
                    tx.setText("");
                }

                tx.setText(tx.getText().toString() + "9");
            }
        });

        minus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                n1 = Double.parseDouble(tx.getText().toString());
                click = true;
                op = "-";
                tx.setText("");
            }
        });
        plus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                n1 = Double.parseDouble(tx.getText().toString());
                click = true;
                op = "+";
                tx.setText("");
            }
        });
        div.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                n1 = Double.parseDouble(tx.getText().toString());
                click = true;
                op = "/";
                tx.setText("");
            }
        });
        mul.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                n1 = Double.parseDouble(tx.getText().toString());
                click = true;
                op = "*";
                tx.setText("");
            }
        });
        equal.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                    n2 = Double.parseDouble(tx.getText().toString());
                    double result = 0;

                    switch (op) {
                        case "+":
                            result = n1 + n2;
                            break;
                        case "-":
                            result = n1 - n2;
                            break;
                        case "*":
                            result = n1 * n2;
                            break;
                        case "/":
                            if (n2 != 0)
                                result = n1 / n2;

                            else
                                tx.setText("ERROR");
                            break;

                    }
                    tx.setText(String.valueOf(result));
                    n1 = result;
                    click = true;


            }
        });

        clear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                tx.setText("0");
                n1 = 0;
                n2 = 0;
                op = "";
                click = false;

            }
        });

    }
}