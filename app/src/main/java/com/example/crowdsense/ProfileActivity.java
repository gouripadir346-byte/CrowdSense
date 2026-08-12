package com.example.crowdsense;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.FirebaseFirestore;

public class ProfileActivity extends AppCompatActivity {

    private TextView txtUserName, txtEmail;
    private Button btnLogout;
    private ImageView btnBack;

    private FirebaseAuth auth;
    private FirebaseFirestore firestore;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_profile);

        // ==========================
        // Initialize Views
        // ==========================

        btnBack = findViewById(R.id.btnBack);

        txtUserName = findViewById(R.id.txtUserName);
        txtEmail = findViewById(R.id.txtEmail);
        btnLogout = findViewById(R.id.btnLogout);

        // ==========================
        // Back Button
        // ==========================

        btnBack.setOnClickListener(v -> goToHome());

        // ==========================
        // Firebase
        // ==========================

        auth = FirebaseAuth.getInstance();
        firestore = FirebaseFirestore.getInstance();

        // ==========================
        // Load User Data
        // ==========================

        loadUserProfile();

        // ==========================
        // Logout
        // ==========================

        btnLogout.setOnClickListener(v -> logoutUser());
    }

    // =====================================================
    // Go Back To Home
    // =====================================================

    private void goToHome() {

        Intent intent = new Intent(
                ProfileActivity.this,
                HomeActivity.class
        );

        intent.addFlags(
                Intent.FLAG_ACTIVITY_CLEAR_TOP |
                        Intent.FLAG_ACTIVITY_SINGLE_TOP
        );

        startActivity(intent);
        finish();
    }

    // =====================================================
    // Android Back Button
    // =====================================================

    @Override
    public void onBackPressed() {
        goToHome();
    }

    // =====================================================
    // Load User Profile
    // =====================================================

    private void loadUserProfile() {

        FirebaseUser currentUser =
                auth.getCurrentUser();

        if (currentUser == null) {

            startActivity(
                    new Intent(
                            ProfileActivity.this,
                            LoginActivity.class
                    )
            );

            finish();
            return;
        }

        String uid = currentUser.getUid();

        firestore.collection("users")
                .document(uid)
                .get()
                .addOnSuccessListener(documentSnapshot -> {

                    if (documentSnapshot.exists()) {

                        String name =
                                documentSnapshot.getString("name");

                        String email =
                                documentSnapshot.getString("email");

                        if (name != null) {
                            txtUserName.setText(name);
                        }

                        if (email != null) {
                            txtEmail.setText(email);
                        }

                    } else {

                        txtUserName.setText("User");

                        if (currentUser.getEmail() != null) {
                            txtEmail.setText(
                                    currentUser.getEmail()
                            );
                        }
                    }
                })
                .addOnFailureListener(e ->
                        Toast.makeText(
                                ProfileActivity.this,
                                "Failed to load profile",
                                Toast.LENGTH_SHORT
                        ).show()
                );
    }

    // =====================================================
    // Logout
    // =====================================================

    private void logoutUser() {

        auth.signOut();

        Intent intent =
                new Intent(
                        ProfileActivity.this,
                        LoginActivity.class
                );

        intent.setFlags(
                Intent.FLAG_ACTIVITY_NEW_TASK |
                        Intent.FLAG_ACTIVITY_CLEAR_TASK
        );

        startActivity(intent);
        finish();
    }
}