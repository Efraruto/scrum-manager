// app.js
window.userRole = localStorage.getItem("role");

document.addEventListener("DOMContentLoaded", () => {
    if (api.token) {
        showDashboard();
    }
});

// Exposer toutes les fonctions
window.showAuth = showAuth;
window.login = login;
window.register = register;
window.logout = logout;
window.showDashboard = showDashboard;
window.loadSection = loadSection;

// Backlogs
window.createBacklog = createBacklog;
window.updateBacklog = updateBacklog;
window.deleteBacklog = deleteBacklog;
window.addUserStory = addUserStory;
window.deleteUserStory = deleteUserStory;

// Epics
window.createEpic = createEpic;
window.updateEpic = updateEpic;
window.deleteEpic = deleteEpic;

// Sprints
window.createSprint = createSprint;
window.importUserStories = importUserStories;
window.addTaskToSprint = addTaskToSprint;
window.updateTaskStatus = updateTaskStatus;

// Tasks
window.createTask = createTask;
window.finishTask = finishTask;