package com.terminred.app

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.text.method.ScrollingMovementMethod
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var bootText: TextView
    private lateinit var terminalOutput: TextView
    private lateinit var commandInput: EditText
    private lateinit var sendBtn: Button
    private lateinit var editorLayout: LinearLayout
    private lateinit var editorText: EditText
    private lateinit var tabTerminal: Button
    private lateinit var tabEditor: Button
    private val handler = Handler(Looper.getMainLooper())
    private var bootComplete = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        initViews()
        startBootSequence()
        setupButtons()
    }

    private fun initViews() {
        bootText = findViewById(R.id.boot_text)
        terminalOutput = findViewById(R.id.terminal_output)
        commandInput = findViewById(R.id.command_input)
        sendBtn = findViewById(R.id.send_btn)
        editorLayout = findViewById(R.id.editor_layout)
        editorText = findViewById(R.id.code_editor)
        tabTerminal = findViewById(R.id.tab_terminal)
        tabEditor = findViewById(R.id.tab_editor)
        
        terminalOutput.movementMethod = ScrollingMovementMethod()
    }

    private fun startBootSequence() {
        val bootLines = listOf(
            "[*] Initializing TerminRed v1.0...",
            "[*] Loading kernel modules... OK",
            "[*] Mounting filesystem... OK",
            "[*] Starting red interface... OK",
            "[*] System ready — Welcome to TerminRed"
        )
        
        var delay = 0L
        bootLines.forEach { line ->
            handler.postDelayed({
                bootText.append("$line\n")
            }, delay)
            delay += 400
        }
        
        handler.postDelayed({
            bootText.visibility = View.GONE
            findViewById(R.id.main_ui).visibility = View.VISIBLE
            bootComplete = true
            appendOutput("╔══════════════════════════════════════╗\n")
            appendOutput("║     TERMINRED — RED TERMINAL         ║\n")
            appendOutput("║  Type 'help' for available commands  ║\n")
            appendOutput("╚══════════════════════════════════════╝\n\n")
        }, delay + 500)
    }

    private fun setupButtons() {
        sendBtn.setOnClickListener {
            val cmd = commandInput.text.toString().trim()
            if (cmd.isNotEmpty()) {
                processCommand(cmd)
                commandInput.text.clear()
            }
        }

        tabTerminal.setOnClickListener {
            terminalOutput.visibility = View.VISIBLE
            commandInput.visibility = View.VISIBLE
            sendBtn.visibility = View.VISIBLE
            editorLayout.visibility = View.GONE
            tabTerminal.setBackgroundColor(0xFFE53935.toInt())
            tabEditor.setBackgroundColor(0xFF222222.toInt())
        }

        tabEditor.setOnClickListener {
            terminalOutput.visibility = View.GONE
            commandInput.visibility = View.GONE
            sendBtn.visibility = View.GONE
            editorLayout.visibility = View.VISIBLE
            tabEditor.setBackgroundColor(0xFFE53935.toInt())
            tabTerminal.setBackgroundColor(0xFF222222.toInt())
        }
    }

    private fun processCommand(cmd: String) {
        appendOutput("\$ $cmd\n")
        
        when (cmd.lowercase()) {
            "help" -> appendOutput("""
Available commands:
  help     — Show this help
  clear    — Clear terminal
  about    — About TerminRed
  date     — Show current date/time
  echo [msg] — Print message
""".trimIndent() + "\n\n")
            
            "clear" -> terminalOutput.text = ""
            
            "about" -> appendOutput("TerminRed — Red Terminal Interface\nBuilt for Android\nVersion 1.0\n\n")
            
            "date" -> {
                val s = java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss")
                appendOutput("${s.format(java.util.Date())}\n\n")
            }
            
            else -> {
                if (cmd.startsWith("echo ")) {
                    appendOutput("${cmd.substring(5)}\n\n")
                } else {
                    appendOutput("Command not recognized: $cmd\nType 'help' for usage.\n\n")
                }
            }
        }
    }

    private fun appendOutput(text: String) {
        terminalOutput.append(text)
        val scroll = terminalOutput.layout
        if (scroll != null) {
            val scrollY = scroll.getLineTop(terminalOutput.lineCount) - terminalOutput.height
            if (scrollY > 0) terminalOutput.scrollTo(0, scrollY)
        }
    }
}
