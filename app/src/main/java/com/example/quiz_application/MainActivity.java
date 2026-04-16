package com.example.quiz_application;


import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.quiz_application.R;

public class MainActivity extends AppCompatActivity {
EditText eMail,ePsswd;
Button btnLogin;
TextView txtRegister;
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
      eMail=findViewById(R.id.etMail);
      ePsswd=findViewById(R.id.etPwd);
      txtRegister=findViewById(R.id.txtRegister);
      btnLogin=findViewById(R.id.btnSignIn);
      btnLogin.setOnClickListener(new View.OnClickListener() {
          @Override
          public void onClick(View view) {
              if(eMail.getText().toString().equals("siham") &&
              ePsswd.getText().toString().equals("2026")){
                  Intent intent=new Intent(getApplicationContext(),Question1.class);
                  startActivity(intent);
              }else{
                  Toast.makeText(MainActivity.this,"Login password incorrect !",Toast.LENGTH_SHORT).show();
              }
          }
      });
      txtRegister.setOnClickListener(new View.OnClickListener() {
          @Override
          public void onClick(View view) {
              Intent intent2=new Intent(getApplicationContext(),Register.class);
              startActivity(intent2);
          }
      });

    }
}