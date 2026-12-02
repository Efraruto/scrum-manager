// pages/epics.js
async function loadEpics(container) {
    const epics = await api.getEpics();
    const userStories = await api.getUserStories();

    if (!epics) {
        container.innerHTML = "<p>Erreur de chargement</p>";
        return;
    }

    const isPO = window.userRole === 'PRODUCT_OWNER';
    let html = `<h2>Epics</h2>`;

    if (isPO) {
        html += `
            <div class="card">
                <h3>Nouvel Epic</h3>
                <input id="new-epic-titre" placeholder="Titre">
                <input id="new-epic-description" placeholder="Description">
                <button onclick="createEpic()" class="btn-primary">Créer</button>
            </div>
        `;
    }

    for (const epic of epics) {
        const epicUS = userStories?.filter(us => us.epic?.id === epic.id) || [];
        
        html += `
            <div class="card card-epic">
                <h3>${epic.titre}</h3>
                <p>${epic.description || 'Aucune description'}</p>
                <h4>User Stories (${epicUS.length})</h4>
                <ul>
        `;

        for (const us of epicUS) {
            html += `<li>#${us.id} ${us.titre} <span class="tag">${us.priorite}</span></li>`;
        }

        html += `</ul>`;

        if (isPO) {
            html += `
                <div style="margin-top:10px;">
                    <button onclick="updateEpic(${epic.id})" class="btn-secondary">Modifier</button>
                    <button onclick="deleteEpic(${epic.id})" class="btn-danger">Supprimer</button>
                </div>
            `;
        }

        html += `</div>`;
    }

    container.innerHTML = html;
}

async function createEpic() {
    const titre = document.getElementById('new-epic-titre').value;
    const description = document.getElementById('new-epic-description').value;
    
    if (!titre) return alert("Titre requis");
    
    await api.createEpic({ titre, description });
    loadSection('epics');
}

async function updateEpic(id) {
    const nouveauTitre = prompt("Nouveau titre:");
    if (nouveauTitre) {
        await api.updateEpic(id, { titre: nouveauTitre });
        loadSection('epics');
    }
}

async function deleteEpic(id) {
    if (confirm("Supprimer cet epic ?")) {
        await api.deleteEpic(id);
        loadSection('epics');
    }
}