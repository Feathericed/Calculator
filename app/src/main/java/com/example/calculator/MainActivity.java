package com.example.calculator;

import static com.example.calculator.R.*;

import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.appcompat.widget.Toolbar;

import java.util.Objects;

public class MainActivity extends AppCompatActivity {
    private char[] curChar= new char[]{'0'};
    private final CalcLogic calculator = new CalcLogic();
    private void checkDigitInput(char input){
        char lastChar;
        if(curChar.length>0){
            lastChar = curChar[curChar.length-1];

            if (lastChar>47 && lastChar <58 && input>47 && input <58){
                //if input is digit and last one was digit then overwrite the last char
                curChar[curChar.length-1]=input;
            }else if ((lastChar == 43 || lastChar == 45 ||lastChar == 47 || lastChar == 42)
                    && (input == 43 || input == 45 ||input == 47 || input == 42)){
                //overwrite the last char if the input and last char is operator
                curChar[curChar.length-1]=input;
            }else{
                //add a new chat into the array
                String myStr =new String(curChar) + String.valueOf(input);
                curChar= myStr.toCharArray();
            }
        }else{
        //add a new chat into the array
        String myStr =new String(curChar) + String.valueOf(input);
        curChar= myStr.toCharArray();
    }
    }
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
         Toolbar  toolbar = findViewById(R.id.my_toolbar);

        setSupportActionBar(toolbar);

        // Optional custom styling configurations
        Objects.requireNonNull(getSupportActionBar()).setTitle( "My Assignment");

        Button button_0 = findViewById(R.id.button_0);
        Button button_1 = findViewById(R.id.button_1);
        Button button_2 = findViewById(R.id.button_2);
        Button button_3 = findViewById(R.id.button_3);
        Button button_4 = findViewById(R.id.button_4);
        Button button_5 = findViewById(R.id.button_5);
        Button button_6 = findViewById(R.id.button_6);
        Button button_7 = findViewById(R.id.button_7);
        Button button_8 = findViewById(R.id.button_8);
        Button button_9 = findViewById(R.id.button_9);
        Button button_plus = findViewById(R.id.button_plus);
        Button button_minus = findViewById(R.id.button_minus);
        Button button_multiply = findViewById(R.id.button_multiply);
        Button button_clear = findViewById(R.id.button_clear);
        Button button_divide = findViewById(R.id.button_divide);
        Button button_enter = findViewById(R.id.button_enter);
        Button button_mode = findViewById(R.id.button_mode);
        TextView history_field = findViewById(R.id.history_field);
        TextView calculate_field = findViewById(R.id.calculate_field);

        button_0.setOnClickListener(v -> {
            checkDigitInput('0');
            calculate_field.setText(new String(curChar));
        });
        button_1.setOnClickListener(v -> {
            checkDigitInput('1');
            calculate_field.setText(new String(curChar));
        });
        button_2.setOnClickListener(v -> {
            checkDigitInput('2');
            calculate_field.setText(new String(curChar));
        });
        button_3.setOnClickListener(v -> {
            checkDigitInput('3');
            calculate_field.setText(new String(curChar));
        });
        button_4.setOnClickListener(v -> {
            checkDigitInput('4');
            calculate_field.setText(new String(curChar));
        });
        button_5.setOnClickListener(v -> {
            checkDigitInput('5');
            calculate_field.setText(new String(curChar));
        });
        button_6.setOnClickListener(v -> {
            checkDigitInput('6');
            calculate_field.setText(new String(curChar));
        });
        button_7.setOnClickListener(v -> {
            checkDigitInput('7');
            calculate_field.setText(new String(curChar));
        });
        button_8.setOnClickListener(v -> {
            checkDigitInput('8');
            calculate_field.setText(new String(curChar));
        });
        button_9.setOnClickListener(v -> {
            checkDigitInput('9');
            calculate_field.setText(new String(curChar));
        });
        button_plus.setOnClickListener(v -> {
            checkDigitInput('+');
            calculate_field.setText(new String(curChar));
        });
        button_minus.setOnClickListener(v -> {
            checkDigitInput('-');
            calculate_field.setText(new String(curChar));
        });
        button_multiply.setOnClickListener(v -> {
            checkDigitInput('*');
            calculate_field.setText(new String(curChar));
        });
        button_divide.setOnClickListener(v -> {
            checkDigitInput('/');
            calculate_field.setText(new String(curChar));
        });
        button_clear.setOnClickListener(v -> {
            //Button btn = (Button)v;
            curChar = new char[]{'0'};
            calculate_field.setText("0");
            Log.d("main active", "clear clicked" + v.toString());
        });
        button_enter.setOnClickListener(v -> {
            //push
            calculator.setLine(new String(curChar));
            Log.d("main active", "1");
            String display = new String(curChar) + " = " + Integer.toString(calculator.calculate());
            Log.d("main active", "2");
            calculator.push(display);
            Log.d("main active", "3");
            //clean up after push
            curChar = new char[]{'0'};
            calculate_field.setText(display);
        });
        button_mode.setOnClickListener(v -> {
            //Button btn = (Button)v;
            if (getString(string.advanced_mode).contentEquals(button_mode.getText())) {
                button_mode.setText(getString(string.standard_mode));
                history_field.setText("");
            } else {
                button_mode.setText(getString(string.advanced_mode));
                history_field.setText(calculator.getHistory());
            }
            //Log.d("main active", "button clicked" + v.toString());
        });
    }
}