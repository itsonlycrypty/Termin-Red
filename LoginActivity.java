package com.crypty.terminred;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import org.json.JSONObject;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;

public class LoginActivity extends AppCompatActivity {

    private EditText emailInput, passInput;
    private SharedPreferences prefs;
    private static final String SERVER_URL = "https://your-server-url.com/api/"; // ← REPLACE THIS

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        prefs = getSharedPreferences("TerminRedPrefs", Context.MODE_PRIVATE);
        emailInput = findViewById(R.id.login_email);
        passInput = findViewById(R.id.login_password);
        Button loginBtn = findViewById(R.id.btn_login);
        TextView goSignup = findViewById(R.id.go_signup);

        loginBtn.setOnClickListener(v -> attemptLogin());
        goSignup.setOnClickListener(v -> startActivity(new Intent(this, SignupActivity.class)));
    }

    private void attemptLogin() {
        String email = emailInput.getText().toString().trim();
        String password = passInput.getText().toString().trim();

        if (email.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        new Thread(() -> {
            try {
                URL url = new URL(SERVER_URL + "login.php");
                HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                conn.setRequestMethod("POST");
                conn.setRequestProperty("Content-Type", "application/json");
                conn.setConnectTimeout(15000);
                conn.setReadTimeout(15000);
                conn.setDoOutput(true);

                JSONObject data = new JSONObject();
                data.put("email", email);
                data.put("password", password);

                try (OutputStream os = conn.getOutputStream()) {
                    os.write(data.toString().getBytes());
                }

                BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream()));
                StringBuilder resp = new StringBuilder();
                String line;
                while ((line = br.readLine()) != null) resp.append(line);

                JSONObject resJson = new JSONObject(resp.toString());
                if (resJson.getBoolean("success")) {
                    prefs.edit()
                        .putString("auth_token", resJson.getString("token"))
                        .putString("username", resJson.getString("username"))
                        .apply();
                    runOnUiThread(() -> {
                        Toast.makeText(this, "Welcome back, " + resJson.getString("username"), Toast.LENGTH_SHORT).show();
                        startActivity(new Intent(this, TerminalActivity.class));
                        finish();
                    });
                } else {
                    runOnUiThread(() -> Toast.makeText(this, resJson.getString("message"), Toast.LENGTH_SHORT).show());
                }
            } catch (Exception e) {
                runOnUiThread(() -> Toast.makeText(this, "Server unreachable — check internet", Toast.LENGTH_SHORT).show());
            }
        }).start();
    }
}
