package com.terminred.app;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class SignupActivity extends AppCompatActivity {

    EditText etUser, etPass, etConfirm;
    Button btnSignup;
    TextView tvLogin;
    SharedPreferences prefs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signup);

        prefs = getSharedPreferences("TerminRedPrefs", MODE_PRIVATE);
        etUser = findViewById(R.id.et_new_user);
        etPass = findViewById(R.id.et_new_pass);
        etConfirm = findViewById(R.id.et_confirm_pass);
        btnSignup = findViewById(R.id.btn_signup);
        tvLogin = findViewById(R.id.tv_goto_login);

        btnSignup.setOnClickListener(v -> {
            String user = etUser.getText().toString().trim();
            String pass = etPass.getText().toString().trim();
            String confirm = etConfirm.getText().toString().trim();

            if (user.isEmpty() || pass.isEmpty() || confirm.isEmpty()) {
                Toast.makeText(this, "Fill all fields", Toast.LENGTH_SHORT).show();
            } else if (!pass.equals(confirm)) {
                Toast.makeText(this, "Passwords do not match", Toast.LENGTH_SHORT).show();
            } else if (pass.length() < 4) {
                Toast.makeText(this, "Password too short", Toast.LENGTH_SHORT).show();
            } else {
                prefs.edit()
                    .putString("username", user)
                    .putString("password", pass)
                    .apply();
                Toast.makeText(this, "Account created!", Toast.LENGTH_SHORT).show();
                startActivity(new Intent(this, LoginActivity.class));
                finish();
            }
        });

        tvLogin.setOnClickListener(v -> finish());
    }
}
