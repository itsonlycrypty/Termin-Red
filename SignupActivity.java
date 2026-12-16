package com.crypty.terminred;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import org.json.JSONObject;
import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;

public class SignupActivity extends AppCompatActivity {
    private EditText userInput, emailInput, passInput, confirmPassInput;
    private static final String SERVER_URL = "https://your-server-url.com/api/"; // ← REPLACE

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signup);

        userInput = findViewById(R.id.signup_username);
        emailInput = findViewById(R.id.signup_email);
        passInput = findViewById(R.id.signup_password);
        confirmPassInput = findViewById(R.id.signup_confirm);
        Button signupBtn = findViewById(R.id.btn_signup);
        TextView goLogin = findViewById(R.id.go_login);

        signupBtn.setOnClickListener(v -> attemptSignup());
        goLogin.setOnClickListener(v -> finish());
    }

    private void attemptSignup() {
        String user = userInput.getText().toString().trim();
        String email = emailInput.getText().toString().trim();
        String pass = passInput.getText().toString().trim();
        String confirm = confirmPassInput.getText().toString().trim();

        if (user.isEmpty() || email.isEmpty() || pass.isEmpty()) {
            Toast.makeText(this, "Fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }
        if (!pass.equals(confirm)) {
            Toast.makeText(this, "Passwords don't match", Toast
