package com.example.crowdsense;


import android.app.Dialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.FirebaseException;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.auth.PhoneAuthCredential;
import com.google.firebase.auth.PhoneAuthOptions;
import com.google.firebase.auth.PhoneAuthProvider;
import com.google.firebase.database.FirebaseDatabase;

import java.util.concurrent.TimeUnit;


public class OtpVerification extends AppCompatActivity {

    EditText etstudentPhoneNumber;
    Button btnSendOTP;

    FirebaseAuth firebaseAuth;
    String MainAdminPhoneNumber;

    String verificationId;
    Dialog otpdialog;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_otp_verification);
        etstudentPhoneNumber = findViewById(R.id.etstudentPhoneNumber);
        btnSendOTP = findViewById(R.id.btnSendOTP);

        firebaseAuth=FirebaseAuth.getInstance();

        btnSendOTP.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String studentPhoneNumber=etstudentPhoneNumber.getText().toString().trim();

                if (studentPhoneNumber.isEmpty()){
                    etstudentPhoneNumber.setError("Phone number is required !");
                    etstudentPhoneNumber.requestFocus();
                    return;
                }
                if (studentPhoneNumber.length() < 10) {
                    etstudentPhoneNumber.setError("Phone number must be 10 digits !");
                    etstudentPhoneNumber.requestFocus();
                    return;
                }
                if (studentPhoneNumber.length() == 10 && !studentPhoneNumber.startsWith("+")) {
                    MainAdminPhoneNumber= "+91" + studentPhoneNumber;
                } else if (studentPhoneNumber.startsWith("+")) {
                    MainAdminPhoneNumber= studentPhoneNumber;
                } else {
                    etstudentPhoneNumber.setError("Enter valid phone number !");
                    etstudentPhoneNumber.requestFocus();
                    return;
                }
                sendOTP(MainAdminPhoneNumber);

            }
        });
    }

    private void sendOTP(String phoneNumber){
        btnSendOTP.setEnabled(true);
        btnSendOTP.setText("SendingOTP");

        PhoneAuthOptions options=PhoneAuthOptions.newBuilder(firebaseAuth).setPhoneNumber(phoneNumber)
                .setTimeout(60L, TimeUnit.SECONDS).setActivity(this).setCallbacks(phoneAuthCallbacks).build();

        PhoneAuthProvider.verifyPhoneNumber(options);
    }

    private final PhoneAuthProvider.OnVerificationStateChangedCallbacks phoneAuthCallbacks =
            new PhoneAuthProvider.OnVerificationStateChangedCallbacks() {
                @Override
                public void onVerificationCompleted(@NonNull PhoneAuthCredential phoneAuthCredential) {
                    Toast.makeText(getApplicationContext(), "OTP Verified !", Toast.LENGTH_SHORT).show();
                    signInWithPhoneCredentials(phoneAuthCredential);

                }

                @Override
                public void onVerificationFailed(@NonNull FirebaseException e) {
                    btnSendOTP.setEnabled(true);
                    btnSendOTP.setText("Send OTP");
                    Toast.makeText(getApplicationContext(), "OTP Verification Failed !" + e.getMessage(), Toast.LENGTH_SHORT).show();
                }

                public void onCodeSent(@NonNull String verificationIdFromFirebase, @NonNull PhoneAuthProvider.ForceResendingToken forceResendingToken) {
                    verificationId = verificationIdFromFirebase;
                    btnSendOTP.setText("Resend OTP");
                    Toast.makeText(getApplicationContext(), "OTP send Successfully !", Toast.LENGTH_SHORT).show();
                    showOTPDialogbox(MainAdminPhoneNumber);
                }
            };

    private void showOTPDialogbox(String phoneNumber) {
        otpdialog=new Dialog(OtpVerification.this);

        otpdialog.setContentView(R.layout.otp_dialogue);
        otpdialog.setCancelable(true);

        EditText etEnterOTP = otpdialog.findViewById(R.id.etEnterOTP);
        Button btnSubmitOtp = otpdialog.findViewById(R.id.btnSubmitOtp);


        btnSubmitOtp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String otp=etEnterOTP.getText().toString().trim();
                if (otp.isEmpty()) {
                    etEnterOTP.setError("OTP is required !");
                    etEnterOTP.requestFocus();
                    return;
                }
                if (otp.length() < 6) {
                    etEnterOTP.setError("OTP must be 6 digits !");
                    etEnterOTP.requestFocus();
                    return;
                }
                verifyOTP(otp);


            }
        });
        otpdialog.show();

    }

    private void verifyOTP(String otp) {
        if(verificationId==null){
            Toast.makeText(getApplicationContext(),"Please send OTP first!",Toast.LENGTH_SHORT).show();
            return;
        }

        PhoneAuthCredential credential=PhoneAuthProvider.getCredential(verificationId,otp);
        signInWithPhoneCredentials(credential);

    }

    private void signInWithPhoneCredentials(PhoneAuthCredential credentials){
        firebaseAuth.signInWithCredential(credentials).addOnSuccessListener(authResult -> {
            Toast.makeText(getApplicationContext(), "OTP verified Successfully !", Toast.LENGTH_SHORT).show();
            if (otpdialog!=null && otpdialog.isShowing()){
                otpdialog.dismiss();
            }
            checkStudentNumberFromDatabase();
        }).addOnFailureListener(e -> {
            Toast.makeText(getApplicationContext(), "Invalid OTP!", Toast.LENGTH_SHORT).show();

        });
    }

    private void checkStudentNumberFromDatabase() {
        FirebaseUser currentUser=firebaseAuth.getCurrentUser();
        if (currentUser==null) {
            Toast.makeText(getApplicationContext(), "User not Found !", Toast.LENGTH_SHORT).show();
        }
        String verifiedPhoneNumber=currentUser.getPhoneNumber();
        if (verifiedPhoneNumber==null || verifiedPhoneNumber.isEmpty()){
            firebaseAuth.signOut();
            Toast.makeText(getApplicationContext(), "Phone number not found !", Toast.LENGTH_SHORT).show();
            return;
        }
        FirebaseDatabase.getInstance()
                .getReference("Users")
                .child(verifiedPhoneNumber)
                .get()
                .addOnSuccessListener(dataSnapshot -> {
//if (dataSnapshot.exists()){
                    String fullname =dataSnapshot.child("name").getValue(String.class);
                    String phoneNumber =dataSnapshot.child("mobilenumber").getValue(String.class);
                    String email =dataSnapshot.child("email").getValue(String.class);
                    String uid =dataSnapshot.child("uid").getValue(String.class);
                    String status=dataSnapshot.child("status").getValue(String.class);


                    if (status==null || status.isEmpty()){
                        Toast.makeText(getApplicationContext(), "Admin Login Successfully !", Toast.LENGTH_SHORT).show();


                        Intent intent=new Intent(OtpVerification.this,HomeActivity.class);
                        intent.putExtra("name",fullname);
                        intent.putExtra("mobilenumber",phoneNumber);
                        intent.putExtra("email",email);
                        intent.putExtra("uid",uid);
                        startActivity(intent);
                        finish();
                    }else {
                        firebaseAuth.signOut();
                        Toast.makeText(getApplicationContext(), "Student is not active !", Toast.LENGTH_SHORT).show();
                    }
//    }else {
//        Toast.makeText(getApplicationContext(), "Student is not active ho ho !", Toast.LENGTH_SHORT).show();
//
//    }

                }).addOnFailureListener(e -> {
                    Toast.makeText(getApplicationContext(), "Failed to check student ", Toast.LENGTH_SHORT).show();
                });

    }
}