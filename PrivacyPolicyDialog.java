package com.crypty.terminred;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.NonNull;

public class PrivacyPolicyDialog extends Dialog {

    public interface OnUserChoice {
        void onAccept();
        void onDecline();
    }

    private OnUserChoice callback;

    public PrivacyPolicyDialog(@NonNull Context context, OnUserChoice accept, OnUserChoice decline) {
        super(context);
        this.callback = accept;
        setContentView(R.layout.dialog_privacy);
        setCancelable(false);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        TextView policyText = findViewById(R.id.privacy_text);
        Button acceptBtn = findViewById(R.id.btn_accept);
        Button declineBtn = findViewById(R.id.btn_decline);

        policyText.setText("═══════════════════════════════════\n" +
                "       TERMIN-RED PRIVACY POLICY\n" +
                "           Made by Crypty\n" +
                "═══════════════════════════════════\n\n" +
                "1. Data Collection\n" +
                "   We only store your email, username,\n" +
                "   and encrypted password hash on our server.\n\n" +
                "2. File Access\n" +
                "   Files you edit remain on your device.\n" +
                "   We do NOT read or upload your files.\n\n" +
                "3. Internet Usage\n" +
                "   Used only for account sync and\n" +
                "   WareLock session backup.\n\n" +
                "4. Security\n" +
                "   Your sessions are encrypted before\n" +
                "   syncing to our database.\n\n" +
                "5. Contact\n" +
                "   crypty@terminred.app\n\n" +
                "═══════════════════════════════════");

        acceptBtn.setOnClickListener(v -> callback.onAccept());
        declineBtn.setOnClickListener(v -> callback.onDecline());
    }
}
