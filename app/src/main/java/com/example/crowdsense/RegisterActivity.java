package com.example.crowdsense;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.HashMap;

public class RegisterActivity extends AppCompatActivity {

    EditText etName, etEmail, etPassword, etMobileNumber;
    Button btnRegister;

    FirebaseAuth mAuth;
    DatabaseReference databaseReference;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        etMobileNumber= findViewById(R.id.etMobileNumber);
        btnRegister = findViewById(R.id.btnRegister);

        mAuth = FirebaseAuth.getInstance();
        databaseReference = FirebaseDatabase.getInstance().getReference("Users");

        btnRegister.setOnClickListener(v -> {

            String name = etName.getText().toString().trim();
            String email = etEmail.getText().toString().trim();
            String password = etPassword.getText().toString().trim();
            String mobile = etMobileNumber.getText().toString().trim();

            if (TextUtils.isEmpty(name)) {
                etName.setError("Enter Name");
                return;
            }

            if (TextUtils.isEmpty(email)) {
                etEmail.setError("Enter Email");
                return;
            }

            if (TextUtils.isEmpty(password)) {
                etPassword.setError("Enter Password");
                return;
            }

            if (password.length() < 6) {
                etPassword.setError("Password must be at least 6 characters");
                return;
            }

            if (TextUtils.isEmpty(mobile)) {
                etMobileNumber.setError("Enter WhatsApp Number");
                return;
            }

            mAuth.createUserWithEmailAndPassword(email, password)
                    .addOnCompleteListener(new OnCompleteListener<AuthResult>() {
                        @Override
                        public void onComplete(@NonNull Task<AuthResult> task) {

                            if (task.isSuccessful()) {

                                FirebaseUser firebaseUser = mAuth.getCurrentUser();



                                if (firebaseUser != null) {

                                    String uid = firebaseUser.getUid();

                                    HashMap<String, Object> map = new HashMap<>();

                                    map.put("uid", uid);
                                    map.put("name", name);
                                    map.put("email", email);
                                    map.put("mobilenumber", mobile);
                                    map.put("status", "Active");


                                    databaseReference.child(uid)
                                            .setValue(map)
                                            .addOnSuccessListener(unused -> {

                                                Toast.makeText(RegisterActivity.this,
                                                        "Registration Successful",
                                                        Toast.LENGTH_SHORT).show();

                                                startActivity(new Intent(RegisterActivity.this, LoginActivity.class));
                                                finish();

                                            })
                                            .addOnFailureListener(e -> {

                                                Toast.makeText(RegisterActivity.this,
                                                        e.getMessage(),
                                                        Toast.LENGTH_LONG).show();

                                            });

                                }

                            } else {

                                Toast.makeText(RegisterActivity.this,
                                        task.getException().getMessage(),
                                        Toast.LENGTH_LONG).show();

                            }
                        }
                    });

        });

    }
}