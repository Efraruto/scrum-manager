// pages/dashboard.js
async function showDashboard() {
    document.getElementById('auth-section').classList.add('hidden');
    document.getElementById('dashboard-section').classList.remove('hidden');
    document.getElementById('user-info').classList.remove('hidden');
    
    const roleBadge = document.getElementById('role-badge');
    roleBadge.innerText = window.userRole || "GUEST";
    
    // Couleur selon le rôle
    const roleColors = {
        'PRODUCT_OWNER': '#8e44ad',
        'SCRUM_MASTER': '#27ae60',
        'DEVELOPPEUR': '#e67e22'
    };
    roleBadge.style.background = roleColors[window.userRole] || '#333';

    setupNavigation();
    
    if (window.userRole !== 'PRODUCT_OWNER') {
        loadGlobalStats();
        loadSection('backlogs');
    } else {
        document.getElementById('global-stats').innerHTML = "";
        loadSection('backlogs');
    }
}

function setupNavigation() {
    const nav = document.querySelector('.main-nav');
    const isPO = window.userRole === 'PRODUCT_OWNER';
    
    let navHTML = `<button onclick="loadSection('backlogs')">Backlogs</button>`;
    navHTML += `<button onclick="loadSection('epics')">Epics</button>`;

    if (!isPO) {
        navHTML += `
            <button onclick="loadSection('sprints')">Sprints</button>
            <button onclick="loadSection('tasks')">Tâches</button>
        `;
    }
    
    nav.innerHTML = navHTML;
}

async function loadGlobalStats() {
    if(window.userRole === 'PRODUCT_OWNER') return;
    
    const [tasks, sprints] = await Promise.all([
        api.getTasks(),
        api.getSprints()
    ]);

    if(tasks && sprints) {
        const total = tasks.length;
        const done = tasks.filter(t => t.statut === 'DONE').length;
        const pct = total > 0 ? Math.round((done/total)*100) : 0;
        
        document.getElementById('global-stats').innerHTML = `
        <div class="stats-container">
            <div class="stat-box">
                <div class="stat-number" style="color:#28a745">${pct}%</div>
                <div class="stat-label">Global</div>
            </div>
            <div class="stat-box">
                <div class="stat-number">${done} / ${total}</div>
                <div class="stat-label">Tâches DONE</div>
            </div>
            <div class="stat-box">
                <div class="stat-number" style="color:#6c757d">${sprints.length}</div>
                <div class="stat-label">Sprints</div>
            </div>
        </div>`;
    }
}

function loadSection(section) {
    const content = document.getElementById('content-area');
    content.innerHTML = '<p style="text-align:center; color:#666;">Chargement...</p>';
    
    // Active le bouton correspondant
    document.querySelectorAll('.main-nav button').forEach(b => {
        b.classList.remove('tab-active');
        if(b.innerText.toLowerCase().includes(section.substring(0,4))) {
            b.classList.add('tab-active');
        }
    });

    const sectionLoaders = {
        'backlogs': loadBacklogs,
        'epics': loadEpics,
        'sprints': loadSprints,
        'tasks': loadTasks
    };

    if (sectionLoaders[section]) {
        sectionLoaders[section](content);
    }
    
    if (window.userRole !== 'PRODUCT_OWNER') {
        loadGlobalStats();
    }
}