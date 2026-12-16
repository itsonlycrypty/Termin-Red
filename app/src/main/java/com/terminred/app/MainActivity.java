package com.terminred.app;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.ScrollView;

import com.terminred.app.R;

public class MainActivity extends AppCompatActivity {

    // Boot & Main UI
    private TextView bootText, bootStatus;
    private View main_ui;

    // Terminal
    private TextView terminalOutput;
    private EditText commandInput;
    private Button sendBtn;
    private View terminalPanel, editorPanel;
    private TextView tabTerminal, tabEditor;

    // Code Editor — ALL NEW FEATURES ADDED
    private EditText codeEditor;
    private TextView codeOutput, lineNumbers;
    private Button btnNew, btnSave, btnClear, btnRunCode;

    // Privacy Policy — ADDED
    private TextView privacyBtn, privacyText;
    private View privacyOverlay;
    private Button closePrivacy;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // ===== INITIALIZE ALL VIEWS =====
        bootText = findViewById(R.id.boot_text);
        bootStatus = findViewById(R.id.boot_status);
        main_ui = findViewById(R.id.main_ui);

        terminalOutput = findViewById(R.id.terminal_output);
        commandInput = findViewById(R.id.command_input);
        sendBtn = findViewById(R.id.send_btn);
        terminalPanel = findViewById(R.id.terminal_panel);
        editorPanel = findViewById(R.id.editor_panel);
        tabTerminal = findViewById(R.id.tab_terminal);
        tabEditor = findViewById(R.id.tab_editor);

        codeEditor = findViewById(R.id.code_editor);
        codeOutput = findViewById(R.id.code_output);
        lineNumbers = findViewById(R.id.line_numbers);
        btnNew = findViewById(R.id.btn_new);
        btnSave = findViewById(R.id.btn_save);
        btnClear = findViewById(R.id.btn_clear);
        btnRunCode = findViewById(R.id.btn_run_code);

        privacyBtn = findViewById
