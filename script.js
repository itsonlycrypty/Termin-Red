const tabTerminal = document.getElementById('tabTerminal');
const tabEditor = document.getElementById('tabEditor');
const terminalPanel = document.getElementById('terminalPanel');
const editorPanel = document.getElementById('editorPanel');

tabTerminal.onclick = () => {
    tabTerminal.classList.add('active');
    tabEditor.classList.remove('active');
    terminalPanel.classList.remove('hidden');
    editorPanel.classList.add('hidden');
}
tabEditor.onclick = () => {
    tabEditor.classList.add('active');
    tabTerminal.classList.remove('active');
    editorPanel.classList.remove('hidden');
    terminalPanel.classList.add('hidden');
}

const terminalInput = document.getElementById('terminalInput');
const terminalOutput = document.getElementById('terminalOutput');

terminalInput.addEventListener('keydown', async (e) => {
    if (e.key === 'Enter') {
        const command = terminalInput.value;
        terminalOutput.innerHTML += `<div class="red-text">root@terminred:~# ${command}</div>`;

        if(command === 'help'){
            terminalOutput.innerHTML += `<div class="green-text">
══════════════════════════════════════════════════
            TERMINRED HELP MENU
══════════════════════════════════════════════════
help        → Show this help menu
clear       → Clear the entire terminal screen
echo [text] → Print your custom text to the screen
about       → Show TerminRed project information
══════════════════════════════════════════════════
            </div>`;
        } else if(command === 'clear'){
            terminalOutput.innerHTML = `<div class="red-text">══════════════════════════════════════════════════</div>
<div class="green-text">  Welcome to TerminRed Web Shell</div>
<div class="green-text">  Type 'help' to list available demo commands</div>
<div class="red-text">══════════════════════════════════════════════════</div>`;
        } else if(command.startsWith('echo ')){
            terminalOutput.innerHTML += `<div class="green-text">${command.substring(5)}</div>`;
        } else if(command === 'about'){
            terminalOutput.innerHTML += `<div class="green-text">
TerminRed v1.0
Red / Black Matrix Hacker‑Themed Terminal & Code Editor
══════════════════════════════════════════════════
            </div>`;
        } else {
            terminalOutput.innerHTML += `<div class="red-text">[DEMO] Command not recognized! Type help to see available commands.</div>`;
        }
        terminalInput.value = '';
    }
})
