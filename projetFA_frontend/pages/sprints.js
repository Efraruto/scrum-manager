// pages/sprints.js
async function loadSprints(container) {
    const sprints = await api.getSprints();
    const tasks = await api.getTasks();

    if (!sprints) {
        container.innerHTML = "<p>Erreur de chargement</p>";
        return;
    }

    const isSM = window.userRole === 'SCRUM_MASTER';
    let html = `<h2>Sprints</h2>`;

    if (isSM) {
        html += `
            <button onclick="createSprint()" class="btn-primary">Nouveau Sprint</button>
        `;
    }

    for (const sprint of sprints) {
        const sprintTasks = tasks?.filter(t => t.sprintBacklog?.id === sprint.id) || [];
        const total = sprintTasks.length;
        const done = sprintTasks.filter(t => t.statut === 'DONE').length;
        const percent = total > 0 ? Math.round((done/total)*100) : 0;

        html += `
            <div class="card">
                <h3>Sprint #${sprint.id}</h3>
                
                <div class="progress-container">
                    <div class="progress-bar" style="width:${percent}%"></div>
                </div>
                
                <p>Progression: ${percent}% (${done}/${total} tâches)</p>
        `;

        if (isSM) {
            html += `
                <div style="background:#f5f5f5; padding:10px; margin:10px 0;">
                    <input id="import-pb-${sprint.id}" type="number" placeholder="ID Backlog" style="width:100px;">
                    <button onclick="importUserStories(${sprint.id})" class="btn-secondary">Importer US</button>
                    
                    <input id="add-task-${sprint.id}" type="number" placeholder="ID Tâche" style="width:100px; margin-left:10px;">
                    <button onclick="addTaskToSprint(${sprint.id})" class="btn-secondary">Lier Tâche</button>
                </div>
            `;
        }

        html += `<h4>Tâches:</h4><ul>`;

        for (const task of sprintTasks) {
            html += `
                <li>
                    #${task.id} ${task.titre}
                    <select onchange="updateTaskStatus(${task.id}, ${sprint.id}, this.value)" style="margin-left:10px;">
                        <option value="TO_DO" ${task.statut === 'TO_DO' ? 'selected' : ''}>À faire</option>
                        <option value="IN_PROGRESS" ${task.statut === 'IN_PROGRESS' ? 'selected' : ''}>En cours</option>
                        <option value="DONE" ${task.statut === 'DONE' ? 'selected' : ''}>Terminé</option>
                    </select>
                </li>
            `;
        }

        html += `</ul></div>`;
    }

    container.innerHTML = html;
}

async function createSprint() {
    await api.createSprint();
    loadSection('sprints');
}

async function importUserStories(sprintId) {
    const backlogId = document.getElementById(`import-pb-${sprintId}`).value;
    if (!backlogId) return alert("ID Backlog requis");
    
    await api.importUserStoriesToSprint(sprintId, backlogId);
    loadSection('sprints');
}

async function addTaskToSprint(sprintId) {
    const taskId = document.getElementById(`add-task-${sprintId}`).value;
    if (!taskId) return alert("ID Tâche requis");
    
    await api.addTaskToSprint(sprintId, taskId);
    loadSection('sprints');
}

async function updateTaskStatus(taskId, sprintId, status) {
    await api.setSprintTaskStatus(sprintId, taskId, status);
    loadSection('sprints');
}