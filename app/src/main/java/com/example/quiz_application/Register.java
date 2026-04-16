package com.example.quiz_application;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.FirebaseApp;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;

//public class Register extends AppCompatActivity {
//EditText etName, etEmail,etPwd,etConfirmPwd;
//Button btnRegister;
//    @Override
//    protected void onCreate(Bundle savedInstanceState) {
//        super.onCreate(savedInstanceState);
//        EdgeToEdge.enable(this);
//        setContentView(R.layout.activity_register);
//        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
//            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
//            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
//            return insets;
//        });
//        etName=findViewById(R.id.etName);
//        etEmail=findViewById(R.id.etEmail);
//        etPwd=findViewById(R.id.etPassword);
//        etConfirmPwd=findViewById(R.id.etPasswordConfirm);
//        btnRegister=findViewById(R.id.btnRegister);
//        btnRegister.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                String mail=etEmail.getText().toString();
//                String pwd=etEmail.getText().toString();
//                String confPwd=etEmail.getText().toString();
//                if(TextUtils.isEmpty(mail)){
//                    Toast.makeText(Register.this,"please fill in the required fields",Toast.LENGTH_SHORT).show();
//                }

//                if(TextUtils.isEmpty(pwd)){
//                    Toast.makeText(Register.this,"please fill in the required fields",Toast.LENGTH_SHORT).show();
//                }
//                if(TextUtils.isEmpty(confPwd)){
//                    Toast.makeText(Register.this,"please fill in the required fields",Toast.LENGTH_SHORT).show();
//                }
//                if(pwd.length()<6){
//                    Toast.makeText(Register.this,"Password must be at least 6 characters",Toast.LENGTH_SHORT).show();
//
//                }
//                if(!pwd.equals(confPwd)){
//                    Toast.makeText(Register.this,"Please enter a correct password",Toast.LENGTH_SHORT).show();
//
//                }
//                Toast.makeText(Register.this,"Register Successful",Toast.LENGTH_SHORT).show();
//                Intent intent1=new Intent(getApplicationContext(),MainActivity.class);
//                startActivity(intent1);
//
//            }
//        });
//    }
//}


public class Register extends AppCompatActivity {
    EditText etMail, etPassword, etPassword1;
    Button bRegister;
    FirebaseAuth myAuth;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        FirebaseApp.initializeApp(getApplicationContext());
        setContentView(R.layout.activity_register);
        etMail=(EditText)findViewById(R.id.etEmail);
        etPassword=(EditText) findViewById(R.id.etPassword);
        etPassword1=(EditText)findViewById(R.id.etPasswordConfirm);
        bRegister=(Button)findViewById(R.id.btnRegister);
        myAuth=FirebaseAuth.getInstance();
        bRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String mail=etMail.getText().toString();
                String password=etPassword.getText().toString();
                String password1=etPassword1.getText().toString();
                if(TextUtils.isEmpty(mail)){
                    Toast.makeText(getApplicationContext(),"Please fill in the required fields",
                            Toast.LENGTH_SHORT).show();
                    return;
                }
                if(TextUtils.isEmpty(password)){
                    Toast.makeText(getApplicationContext(),"Please fill in the required fields",
                            Toast.LENGTH_SHORT).show();
                    return;
                }
                if(TextUtils.isEmpty(password1)){
                    Toast.makeText(getApplicationContext(),"Please confirm your password",
                            Toast.LENGTH_SHORT).show();
                    return;
                }
                if(password.length()<6){
                    Toast.makeText(getApplicationContext(),"Password must be at least 6 characters",
                            Toast.LENGTH_SHORT).show();
                    return;
                }
                if(!password.equals(password1)){
                    Toast.makeText(getApplicationContext(),"Please enter correct password",
                            Toast.LENGTH_SHORT).show();
                    return;
                }
                signUp(mail,password);

            }
        });
    }
    public void signUp(String mail, String password){
        myAuth.createUserWithEmailAndPassword(mail,password)
                .addOnCompleteListener(this, new OnCompleteListener<AuthResult>() {
                    @Override
                    public void onComplete(@NonNull Task<AuthResult> task) {
                        if(task.isSuccessful()){
                            Toast.makeText(getApplicationContext(),"Registration Successful!  ",
                                    Toast.LENGTH_LONG).show();
                            startActivity(new Intent(Register.this,MainActivity.class));
                            finish();
                        }else{
                            Toast.makeText(getApplicationContext(),"Sign up failed" +
                                            task.getException().getMessage(),
                                    Toast.LENGTH_LONG).show();

                        }
                    }
                });
    }
}

