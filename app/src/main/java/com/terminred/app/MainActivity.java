package com.crypty.terminred.app;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

// ✅ Critical import — fixes "package R does not exist"
import com.crypty.terminred.app.R;

public class MainActivity extends AppCompatActivity {

    private TextView bootText;
    private TextView terminalOutput;
    private EditText commandInput;
    private Button sendBtn;
    private View editorLayout;
    private TextView editorText;
    private View tabTerminal;
    private View tabEditor;
    private View main_ui;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize all views
        bootText = findViewById(R.id.boot_text);
        terminalOutput = findViewById(R.id.terminal_output);
        commandInput = findViewById(R.id.command_input);
        sendBtn = findViewById(R.id.send_btn);
        editorLayout = findViewById(R.id.editor_layout);
        editorText = findViewById(R.id.code_editor);
        tabTerminal = findViewById(R.id.tab_terminal);
        tabEditor = findViewById(R.id.tab_editor);
        main_ui = findViewById(R.id.main_ui);

        // Boot sequence animation
        bootText.setVisibility(View.VISIBLE);
        main_ui.setVisibility(View.GONE);

        new android.os.Handler().postDelayed(() -> {
            bootText.setVisibility(View.GONE);
            main_ui.setVisibility(View.VISIBLE);
        }, 3000);

        // Tab switching
        tabTerminal.setOnClickListener(v -> {
            terminalOutput.setVisibility(View.VISIBLE);
            editorLayout.setVisibility(View.GONE);
        });

        tabEditor.setOnClickListener(v -> {
            terminalOutput.setVisibility(View.GONE);
            editorLayout.setVisibility(View.VISIBLE);
        });

        // Send command button
        sendBtn.setOnClickListener(v -> {
            String command = commandInput.getText().toString().trim();
            if (!command.isEmpty()) {
                terminalOutput.append("> " + command + "\n");
                commandInput.setText("");
                // Simple command handling
                handleCommand(command);
            }
        });
    }

    private void handleCommand(String cmd) {
        String response;
        switch (cmd.toLowerCase()) {
            case "help":
                response = "Available commands:\nhelp    - Show this message\nclear   - Clear terminal\nabout   - About TerminRed\n";
                break;
            case "clear":
                terminalOutput.setText("");
                response = "";
                break;
            case "about":
                response = "TerminRed v1.0\nA Red Terminal Emulator\nCreated by Crypty\n";
                break;
            default:
                response = "Command not recognized: " + cmd + "\nType 'help' for available commands.\n";
                break;
        }
        if (!response.isEmpty()) {
            terminalOutput.append(response);
        }
    }
}
