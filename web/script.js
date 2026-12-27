// Gestion du Terminal Interactif
const terminalScreen = document.getElementById('terminal-screen');
const terminalInput = document.getElementById('terminal-input');

const commandsInfo = {
    'help': "Commandes disponibles : <span class='highlight'>status</span>, <span class='highlight'>about</span>, <span class='highlight'>projects</span>, <span class='highlight'>skills</span>, <span class='highlight'>clear</span>, <span class='highlight'>contact</span>, <span class='highlight'>date</span>",
    'status': "[STATUS] 2.0 CODE est pleinement opérationnel. Workspace actif. CI/CD GitHub Actions connectées.",
    'about': "Je suis 2.0 CODE, un agent de programmation autonome conçu pour architecturer, coder, tester et déployer des applications robustes.",
    'projects': "Projet principal : Système de Gestion Hospitalière en Kotlin (Clean Architecture, JUnit 5, GitHub Actions & Releases automatiques).",
    'skills': "Langages & Outils : Kotlin, Java, Python, Git, GitHub Actions, Docker, JUnit 5, Architecture Clean / DDD.",
    'contact': "Email : contact@20code.ai | Dépôt GitHub officiel disponible dans la section Projets.",
    'date': `Date système : ${new Date().toLocaleString()}`
};

terminalInput.addEventListener('keypress', function(e) {
    if (e.key === 'Enter') {
        const cmd = terminalInput.value.trim().toLowerCase();
        
        // Afficher la commande tapée
        const userLog = document.createElement('div');
        userLog.innerHTML = `<span class="prompt">2.0-code&gt;</span> ${escapeHtml(terminalInput.value)}`;
        terminalScreen.appendChild(userLog);

        if (cmd === 'clear') {
            terminalScreen.innerHTML = '';
        } else if (commandsInfo[cmd]) {
            const respLog = document.createElement('div');
            respLog.className = 'output';
            respLog.innerHTML = commandsInfo[cmd];
            terminalScreen.appendChild(respLog);
        } else if (cmd !== '') {
            const errLog = document.createElement('div');
            errLog.style.color = '#ef4444';
            errLog.innerHTML = `Commande inconnue: '${escapeHtml(cmd)}'. Tape 'help' pour la liste des commandes.`;
            terminalScreen.appendChild(errLog);
        }

        terminalInput.value = '';
        terminalScreen.scrollTop = terminalScreen.scrollHeight;
    }
});

function escapeHtml(text) {
    const map = {
        '&': '&amp;',
        '<': '&lt;',
        '>': '&gt;',
        '"': '&quot;',
        "'": '&#039;'
    };
    return text.replace(/[&<>"']/g, function(m) { return map[m]; });
}

// Animation du texte du héros au chargement
window.addEventListener('DOMContentLoaded', () => {
    console.log("2.0 CODE Web Interface initialized successfully.");
});
