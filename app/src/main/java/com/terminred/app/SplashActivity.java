package com.terminred.app;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class SplashActivity extends AppCompatActivity {

    SharedPreferences prefs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        prefs = getSharedPreferences("TerminRedPrefs", Context.MODE_PRIVATE);

        if (prefs.getBoolean("privacy_accepted", false)) {
            proceedToApp();
        } else {
            showPrivacyDialog();
        }
    }

    private void showPrivacyDialog() {
        Dialog dialog = new Dialog(this);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setContentView(R.layout.dialog_privacy);
        dialog.setCancelable(false);

        Button accept = dialog.findViewById(R.id.btn_accept_privacy);
        TextView decline = dialog.findViewById(R.id.btn_decline_privacy);

        accept.setOnClickListener(v -> {
            prefs.edit().putBoolean("privacy_accepted", true).apply();
            dialog.dismiss();
            proceedToApp();
        });

        decline.setOnClickListener(v -> finishAffinity());
        dialog.show();
    }

    private void proceedToApp() {
        if (prefs.getBoolean("logged_in", false)) {
            startActivity(new Intent(this, MainActivity.class));
        } else {
            startActivity(new Intent(this, LoginActivity.class));
        }
        finish();
    }
}
