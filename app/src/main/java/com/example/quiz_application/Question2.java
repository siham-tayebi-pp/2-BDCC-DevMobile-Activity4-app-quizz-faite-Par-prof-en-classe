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

public class Question2 extends AppCompatActivity {
    RadioGroup rg;
    RadioButton rb;
    String correctAnswer="Interface utilisateur";
    int score;
    Button btnNext;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_question2);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    rg=findViewById(R.id.rg2);
    btnNext=findViewById(R.id.btnNext);
    Intent i1=getIntent();
     score=i1.getIntExtra("score",0);
     btnNext.setOnClickListener(new View.OnClickListener() {
         @Override
         public void onClick(View v) {
             if(rg.getCheckedRadioButtonId()==-1){
                 Toast.makeText(Question2.this,"Merci de choisir une rep",Toast.LENGTH_SHORT).show();
             }
             else{
                 rb=findViewById(rg.getCheckedRadioButtonId());
                 if (rb.getText().toString().equals(correctAnswer)){
                     score+=1;
                 }
                 Intent i3=new Intent(getApplicationContext(),Question3.class);
                 i3.putExtra("score",score);
                 startActivity(i3);
//                 overrideActivityTransition(R.anim.exit,R.anim.entry);

             }

         }
     });
    }
}