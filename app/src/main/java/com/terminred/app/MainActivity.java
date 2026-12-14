package com.terminred.app;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.method.ScrollingMovementMethod;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private TextView bootText;
    private TextView terminalOutput;
    private EditText commandInput;
    private Button sendBtn;
    private LinearLayout editorLayout;
    private EditText editorText;
    private Button tabTerminal;
    private Button tabEditor;
    private final Handler handler = new Handler(Looper.getMainLooper());
    private boolean bootComplete = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        initViews();
        startBootSequence();
        setupButtons();
    }

    private void initViews() {
        bootText = findViewById(R.id.boot_text);
        terminalOutput = findViewById(R.id.terminal_output);
        commandInput = findViewById(R.id.command_input);
        sendBtn = findViewById(R.id.send_btn);
        editorLayout = findViewById(R.id.editor_layout);
        editorText = findViewById(R.id.code_editor);
        tabTerminal = findViewById(R.id.tab_terminal);
        tabEditor = findViewById(R.id.tab_editor);
        
        terminalOutput.setMovementMethod(new ScrollingMovementMethod());
    }

    private void startBootSequence() {
        final String[] bootLines = {
            "[*] Initializing TerminRed v1.0...",
            "[*] Loading kernel modules... OK",
            "[*] Mounting filesystem... OK",
            "[*] Starting red interface... OK",
            "[*] System ready — Welcome to TerminRed"
        };
        
        long delay = 0;
        for (final String line : bootLines) {
            handler.postDelayed(new Runnable() {
                @Override
                public void run() {
                    bootText.append(line + "\n");
                }
            }, delay);
            delay += 400;
        }
        
        handler.postDelayed(new Runnable() {
            @Override
            public void run() {
                bootText.setVisibility(View.GONE);
                findViewById(R.id.main_ui).setVisibility(View.VISIBLE);
                bootComplete = true;
                appendOutput("╔══════════════════════════════════════╗\n");
                appendOutput("║     TERMINRED — RED TERMINAL         ║\n");
                appendOutput("║  Type 'help' for available commands  ║\n");
                appendOutput("╚══════════════════════════════════════╝\n\n");
            }
        }, delay + 500);
    }

    private void setupButtons() {
        sendBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String cmd = commandInput.getText().toString().trim();
                if (!cmd.isEmpty()) {
                    processCommand(cmd);
                    commandInput.setText("");
                }
            }
        });

        tabTerminal.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                terminalOutput.setVisibility(View.VISIBLE);
                commandInput.setVisibility(View.VISIBLE);
                sendBtn.setVisibility(View.VISIBLE);
                editorLayout.setVisibility(View.GONE);
                tabTerminal.setBackgroundColor(0xFFE53935);
                tabEditor.setBackgroundColor(0xFF222222);
            }
        });

        tabEditor.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                terminalOutput.setVisibility(View.GONE);
                commandInput.setVisibility(View.GONE);
                sendBtn.setVisibility(View.GONE);
                editorLayout.setVisibility(View.VISIBLE);
                tabEditor.setBackgroundColor(0xFFE53935);
                tabTerminal.setBackgroundColor(0xFF222222);
            }
        });
    }

    private void processCommand(String cmd) {
        appendOutput("$ " + cmd + "\n");
        
        String lowerCmd = cmd.toLowerCase();
        if (lowerCmd.equals("help")) {
            appendOutput("Available commands:\n" +
                    "  help     - Show this help\n" +
                    "  clear    - Clear terminal\n" +
                    "  about    - About TerminRed\n" +
                    "  date     - Show current date/time\n" +
                    "  echo [msg] - Print message\n\n");
        }
        else if (lowerCmd.equals("clear")) {
            terminalOutput.setText("");
        }
        else if (lowerCmd.equals("about")) {
            appendOutput("TerminRed — Red Terminal Interface\nBuilt for Android\nVersion 1.0\n\n");
        }
        else if (lowerCmd.equals("date")) {
            java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            appendOutput(sdf.format(new java.util.Date()) + "\n\n");
        }
        else if (lowerCmd.startsWith("echo ")) {
            appendOutput(cmd.substring(5) + "\n\n");
        }
        else {
            appendOutput("Command not recognized: " + cmd + "\nType 'help' for usage.\n\n");
        }
    }

    private void appendOutput(String text) {
        terminalOutput.append(text);
    }
}
