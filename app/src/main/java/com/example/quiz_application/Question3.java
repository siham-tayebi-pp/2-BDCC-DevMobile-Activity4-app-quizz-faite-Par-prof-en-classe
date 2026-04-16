package com.example.quiz_application;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Question3 extends AppCompatActivity {
    RadioGroup rg;
    RadioButton rb;
    String correctAnswer="Application Programming Interface";
    int score;
    Button btnNext;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_question3);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;

        });
        rg=findViewById(R.id.rg);
//        rb=findViewById(R.id.rb)
        btnNext=findViewById(R.id.btnNext);
        Intent i1=getIntent();
        score=i1.getIntExtra("score",0);
        btnNext.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(rg.getCheckedRadioButtonId()== -1){
                    Toast.makeText(Question3.this,"veuillew selectionner un rep SVP!",Toast.LENGTH_SHORT);
                }else{
                    rb=findViewById(rg.getCheckedRadioButtonId());
                    if(rb.getText().toString().equals(correctAnswer)){
                        score+=1;
                    }
                    Intent i1=new Intent(getApplicationContext(),Question4.class);
                    i1.putExtra("score",score);
                    startActivity(i1);
                    overridePendingTransition(R.anim.exit,R.anim.entry);
                }

            }
        });
    }
}