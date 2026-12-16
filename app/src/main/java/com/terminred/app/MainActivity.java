package com.terminred.app;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    // Boot & Main UI
    private View bootScreen, mainContent;
    private TextView bootStatus;

    // Terminal
    private TextView terminalOutput;
    private EditText commandInput;
    private Button sendBtn;
    private View terminalPanel, editorPanel;
    private TextView tabTerminal, tabEditor;

    // Code Editor
    private EditText codeEditor;
    private TextView codeOutput;
    private Button btnNew, btnSave, btnClearEditor, btnRunCode;

    // Privacy Policy
    private TextView privacyBtn;
    private View privacyOverlay;
    private Button closePrivacy;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // ===== INITIALIZE ALL VIEWS =====
        bootScreen = findViewById(R.id.boot_screen);
        bootStatus = findViewById(R.id.boot_status);
        mainContent = findViewById(R.id.main_content);

        terminalOutput = findViewById(R.id.terminal_output);
        commandInput = findViewById(R.id.command_input);
        sendBtn = findViewById(R.id.send_btn);
        terminalPanel = findViewById(R.id.terminal_panel);
        editorPanel = findViewById(R.id.editor_panel);
        tabTerminal = findViewById(R.id.tab_terminal);
        tabEditor = findViewById(R.id.tab_editor);

        codeEditor = findViewById(R.id.code_editor);
        codeOutput = findViewById(R.id.code_output);
        btnNew = findViewById(R.id.btn_new);
        btnSave = findViewById(R.id.btn_save);
        btnClearEditor = findViewById(R.id.btn_clear_editor);
        btnRunCode = findViewById(R.id.btn_run_code);

        privacyBtn = findViewById(R.id.privacy_btn);
        privacyOverlay = findViewById(R.id.privacy_overlay);
        closePrivacy = findViewById(R.id.close_privacy);

        // ===== BOOT ANIMATION =====
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                bootStatus.setText("Loading interface...");
            }
        }, 800);

        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                bootScreen.setVisibility(View.GONE);
                mainContent.setVisibility(View.VISIBLE);
                appendTerminal("System ready.\n> ");
            }
        }, 1600);

        // ===== TERMINAL TAB SWITCH =====
        tabTerminal.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                terminalPanel.setVisibility(View.VISIBLE);
                editorPanel.setVisibility(View.GONE);
                tabTerminal.setBackgroundColor(0xFFFF2222);
                tabTerminal.setTextColor(0xFFFFFFFF);
                tabEditor.setBackgroundColor(0xFF1A1A1A);
                tabEditor.setTextColor(0xFF888888);
            }
        });

        tabEditor.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                terminalPanel.setVisibility(View.GONE);
                editorPanel.setVisibility(View.VISIBLE);
                tabEditor.setBackgroundColor(0xFFFF2222);
                tabEditor.setTextColor(0xFFFFFFFF);
                tabTerminal.setBackgroundColor(0xFF1A1A1A);
                tabTerminal.setTextColor(0xFF888888);
            }
        });

        // ===== TERMINAL COMMANDS =====
        sendBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String cmd = commandInput.getText().toString().trim();
                if (!cmd.isEmpty()) {
                    appendTerminal("> " + cmd + "\n");
                    handleCommand(cmd);
                    commandInput.setText("");
                }
            }
        });

        // ===== CODE EDITOR BUTTONS =====
        btnNew.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                codeEditor.setText("");
                codeOutput.setText("-- New file created --");
            }
        });

        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                codeOutput.setText("✓ Saved locally (simulated)");
            }
        });

        btnClearEditor.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                codeEditor.setText("");
                codeOutput.setText("-- Cleared --");
            }
        });

        btnRunCode.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String code = codeEditor.getText().toString();
                codeOutput.setText("Running code...\n\nOutput:\n> " + 
                    (code.isEmpty() ? "(empty)" : "Code executed successfully"));
            }
        });

        // ===== PRIVACY POLICY =====
        privacyBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                privacyOverlay.setVisibility(View.VISIBLE);
            }
        });

        closePrivacy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                privacyOverlay.setVisibility(View.GONE);
            }
        });
    }

    // ===== HELPER: APPEND TO TERMINAL =====
    private void appendTerminal(String text) {
        terminalOutput.append(text);
    }

    // ===== COMMAND HANDLER =====
    private void handleCommand(String cmd) {
        switch (cmd.toLowerCase()) {
            case "help":
                appendTerminal("Available commands:\n");
                appendTerminal(" help  - Show this message\n");
                appendTerminal(" clear - Clear terminal\n");
                appendTerminal(" about - About TerminRed\n");
                appendTerminal("> ");
                break;
            case "clear":
                terminalOutput.setText("");
                appendTerminal("> ");
                break;
            case "about":
                appendTerminal("TerminRed v1.0\n");
                appendTerminal("A hacker-themed terminal app\n");
                appendTerminal("Developer: Crypty\n");
                appendTerminal("> ");
                break;
            default:
                appendTerminal("Command not recognized: " + cmd + "\n");
                appendTerminal("Type 'help' for available commands.\n> ");
                break;
        }
    }
}
