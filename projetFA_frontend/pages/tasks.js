// pages/tasks.js
async function loadTasks(container) {
    const tasks = await api.getTasks();
    const isDev = window.userRole === 'DEVELOPPEUR';

    let html = `<h2>Tâches</h2>`;

    if (isDev) {
        html += `
            <div class="card">
                <h3>Nouvelle Tâche</h3>
                <input id="new-task-title" placeholder="Titre">
                <input id="new-task-desc" placeholder="Description">
                <button onclick="createTask()" class="btn-primary">Créer</button>
            </div>
        `;
    }

    html += `<div class="card"><table style="width:100%;">`;
    
    for (const task of tasks || []) {
        html += `
            <tr>
                <td>#${task.id}</td>
                <td>${task.titre}</td>
                <td><span class="tag">${task.statut || 'TO_DO'}</span></td>
                <td>
                    ${isDev && task.statut !== 'DONE' ? 
                        `<button onclick="finishTask(${task.id})" class="btn-secondary">Terminer</button>` : 
                        '-'}
                </td>
            </tr>
        `;
    }

    html += `</table></div>`;
    container.innerHTML = html;
}

async function createTask() {
    const titre = document.getElementById('new-task-title').value;
    const description = document.getElementById('new-task-desc').value;
    
    if (!titre) return alert("Titre requis");
    
    await api.createTask({ titre, description, statut: 'TO_DO' });
    loadSection('tasks');
}

async function finishTask(taskId) {
    await api.setTaskStatus(taskId, 'DONE');
    loadSection('tasks');
}