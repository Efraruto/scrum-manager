// pages/backlogs.js
async function loadBacklogs(container) {
    const backlogs = await api.getBacklogs();
    const epics = await api.getEpics();
    const userStories = await api.getUserStories();

    if (!backlogs) {
        container.innerHTML = "<p>Erreur de chargement</p>";
        return;
    }

    const isPO = window.userRole === 'PRODUCT_OWNER';
    let html = `<h2>Product Backlogs</h2>`;

    // Formulaire de création (PO seulement)
    if (isPO) {
        html += `
            <div class="card">
                <h3>Nouveau Backlog</h3>
                <input id="new-backlog-name" placeholder="Nom du backlog">
                <button onclick="createBacklog()" class="btn-primary">Créer</button>
            </div>
        `;
    }

    // Liste des backlogs
    for (const backlog of backlogs) {
        html += `
            <div class="card">
                <h3>${backlog.nom} (ID: ${backlog.id})</h3>
        `;

        // Formulaire d'ajout d'US (PO seulement)
        if (isPO) {
            html += `
                <div class="us-form" style="background:#f5f5f5; padding:10px; margin:10px 0;">
                    <input id="us-qui-${backlog.id}" placeholder="En tant que...">
                    <input id="us-quoi-${backlog.id}" placeholder="Je veux...">
                    <input id="us-pourquoi-${backlog.id}" placeholder="Afin de...">
                    <select id="us-prio-${backlog.id}">
                        <option value="MUST_HAVE">MUST HAVE</option>
                        <option value="SHOULD_HAVE">SHOULD HAVE</option>
                        <option value="COULD_HAVE">COULD HAVE</option>
                        <option value="WON_T_HAVE">WON'T HAVE</option>
                    </select>
                    <select id="us-epic-${backlog.id}">
                        <option value="">Sans Epic</option>
                        ${epics?.map(e => `<option value="${e.id}">${e.titre}</option>`).join('')}
                    </select>
                    <button onclick="addUserStory(${backlog.id})" class="btn-secondary">Ajouter US</button>
                </div>
            `;
        }

        // Liste des US
        html += `<ul>`;
        const backlogUS = userStories?.filter(us => us.productBacklog?.id === backlog.id) || [];
        for (const us of backlogUS) {
            html += `
                <li>
                    #${us.id} ${us.titre}
                    <span class="tag">${us.priorite}</span>
                    ${us.epic ? `<span class="tag" style="background:#8e44ad; color:white;">${us.epic.titre}</span>` : ''}
                    ${isPO ? `
                        <button onclick="deleteUserStory(${us.id}, ${backlog.id})" class="btn-danger" style="width:auto; padding:2px 5px;">Supprimer</button>
                    ` : ''}
                </li>
            `;
        }
        html += `</ul>`;

        // Actions sur le backlog (PO seulement)
        if (isPO) {
            html += `
                <div style="margin-top:10px;">
                    <button onclick="updateBacklog(${backlog.id})" class="btn-secondary">Renommer</button>
                    <button onclick="deleteBacklog(${backlog.id})" class="btn-danger">Supprimer</button>
                </div>
            `;
        }

        html += `</div>`;
    }

    container.innerHTML = html;
}

// ========== FONCTIONS CRUD ==========
async function createBacklog() {
    const nom = document.getElementById('new-backlog-name').value;
    if (!nom) return alert("Nom requis");
    await api.createBacklog(nom);
    loadSection('backlogs');
}

async function updateBacklog(id) {
    const newNom = prompt("Nouveau nom du backlog:");
    if (newNom) {
        await api.updateBacklog(id, { nom: newNom });
        loadSection('backlogs');
    }
}

async function deleteBacklog(id) {
    if (confirm("Supprimer ce backlog ?")) {
        await api.deleteBacklog(id);
        loadSection('backlogs');
    }
}

async function addUserStory(backlogId) {
    const qui = document.getElementById(`us-qui-${backlogId}`).value;
    const quoi = document.getElementById(`us-quoi-${backlogId}`).value;
    const pourquoi = document.getElementById(`us-pourquoi-${backlogId}`).value;
    const priorite = document.getElementById(`us-prio-${backlogId}`).value;
    const epicId = document.getElementById(`us-epic-${backlogId}`).value;

    if (!qui || !quoi || !pourquoi) {
        return alert("Tous les champs sont requis");
    }

    // Créer la User Story
    const us = await api.createUserStory({ qui, quoi, pourquoi, priorite, statut: 'TO_DO' });
    
    if (us) {
        // Lier au backlog
        await api.addUserStoryToBacklog(backlogId, us.id);
        
        // Lier à l'epic si sélectionné
        if (epicId) {
            await api.linkUserStoryToEpic(us.id, epicId);
        }
        
        loadSection('backlogs');
    }
}

async function deleteUserStory(usId, backlogId) {
    if (confirm("Supprimer cette User Story ?")) {
        await api.removeUserStoryFromBacklog(backlogId, usId);
        await api.deleteUserStory(usId);
        loadSection('backlogs');
    }
}