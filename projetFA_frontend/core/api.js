// core/api.js
const API_URL = "http://localhost:8080";

class API {
    constructor() {
        this.token = localStorage.getItem("token");
    }

    setToken(token) {
        this.token = token;
        localStorage.setItem("token", token);
    }

    clearToken() {
        this.token = null;
        localStorage.removeItem("token");
    }

    async request(endpoint, method = "GET", body = null) {
        const url = `${API_URL}${endpoint}`;
        const headers = { 'Content-Type': 'application/json' };
        if (this.token) headers['Authorization'] = `Bearer ${this.token}`;

        try {
            const res = await fetch(url, {
                method,
                headers,
                body: body ? JSON.stringify(body) : null
            });
            
            if (res.status === 403) return null;
            if (!res.ok) return null;
            
            const text = await res.text();
            return text ? JSON.parse(text) : {};
        } catch (err) { 
            console.error('API Error:', err);
            return null; 
        }
    }

    // ==================== AUTH ====================
    async login(email, password) {
        return this.request('/auth/login', 'POST', { email, password });
    }

    async register(email, password, role) {
        return this.request('/auth/register', 'POST', { email, password, role });
    }

    // ==================== PRODUCT BACKLOGS ====================
    async getBacklogs() {
        return this.request('/productBacklogs');
    }

    async getBacklog(id) {
        return this.request(`/productBacklogs/${id}`);
    }

    async createBacklog(nom) {
        return this.request('/productBacklogs', 'POST', { nom });
    }

    async updateBacklog(id, data) {
        return this.request(`/productBacklogs/${id}`, 'PUT', data);
    }

    async deleteBacklog(id) {
        return this.request(`/productBacklogs/${id}`, 'DELETE');
    }

    // User Stories dans Backlog
    async addUserStoryToBacklog(backlogId, userStoryId) {
        return this.request(`/productBacklogs/${backlogId}/userStories/${userStoryId}`, 'POST');
    }

    async updateUserStoryInBacklog(backlogId, userStoryId, data) {
        return this.request(`/productBacklogs/${backlogId}/userStories/${userStoryId}`, 'PUT', data);
    }

    async removeUserStoryFromBacklog(backlogId, userStoryId) {
        return this.request(`/productBacklogs/${backlogId}/userStories/${userStoryId}`, 'DELETE');
    }

    async setUserStoryPriority(backlogId, userStoryId, priority) {
        return this.request(`/productBacklogs/${backlogId}/userStories/${userStoryId}/priority`, 'PUT', priority);
    }

    // ==================== EPICS ====================
    async getEpics() {
        return this.request('/epics');
    }

    async getEpic(id) {
        return this.request(`/epics/${id}`);
    }

    async createEpic(data) {
        return this.request('/epics', 'POST', data);
    }

    async updateEpic(id, data) {
        return this.request(`/epics/${id}`, 'PUT', data);
    }

    async deleteEpic(id) {
        return this.request(`/epics/${id}`, 'DELETE');
    }

    async getEpicUserStories(epicId) {
        return this.request(`/epics/${epicId}/userStories`);
    }

    // ==================== USER STORIES ====================
    async getUserStories() {
        return this.request('/userStories');
    }

    async getUserStory(id) {
        return this.request(`/userStories/${id}`);
    }

    async createUserStory(data) {
        return this.request('/userStories', 'POST', data);
    }

    async updateUserStory(id, data) {
        return this.request(`/userStories/${id}`, 'PUT', data);
    }

    async deleteUserStory(id) {
        return this.request(`/userStories/${id}`, 'DELETE');
    }

    async linkUserStoryToEpic(userStoryId, epicId) {
        return this.request(`/userStories/${userStoryId}/epic/${epicId}`, 'PUT');
    }

    async setUserStoryAcceptanceCriteria(userStoryId, criteria) {
        return this.request(`/userStories/${userStoryId}/critereAcceptance`, 'PUT', criteria);
    }

    async setUserStoryStatus(userStoryId, status) {
        return this.request(`/userStories/${userStoryId}/statut`, 'PUT', status);
    }

    // ==================== SPRINTS ====================
    async getSprints() {
        return this.request('/sprintBacklogs');
    }

    async getSprint(id) {
        return this.request(`/sprintBacklogs/${id}`);
    }

    async createSprint() {
        return this.request('/sprintBacklogs', 'POST');
    }

    async updateSprint(id, data) {
        return this.request(`/sprintBacklogs/${id}`, 'PUT', data);
    }

    async deleteSprint(id) {
        return this.request(`/sprintBacklogs/${id}`, 'DELETE');
    }

    async importUserStoriesToSprint(sprintId, backlogId) {
        return this.request(`/sprintBacklogs/${sprintId}/productBacklog/${backlogId}`, 'PUT');
    }

    // Tâches dans Sprint
    async addTaskToSprint(sprintId, taskId) {
        return this.request(`/sprintBacklogs/${sprintId}/task/${taskId}`, 'PUT');
    }

    async getSprintTasks(sprintId) {
        return this.request(`/sprintBacklogs/${sprintId}/tasks`);
    }

    async getSprintTask(sprintId, taskId) {
        return this.request(`/sprintBacklogs/${sprintId}/tasks/${taskId}`);
    }

    async updateSprintTask(sprintId, taskId, data) {
        return this.request(`/sprintBacklogs/${sprintId}/tasks/${taskId}`, 'PUT', data);
    }

    async removeTaskFromSprint(sprintId, taskId) {
        return this.request(`/sprintBacklogs/${sprintId}/tasks/${taskId}`, 'DELETE');
    }

    async setSprintTaskStatus(sprintId, taskId, status) {
        return this.request(`/sprintBacklogs/${sprintId}/tasks/${taskId}/statut`, 'PUT', status);
    }

    // User Stories dans Sprint
    async setSprintUserStoryStatus(sprintId, userStoryId, status) {
        return this.request(`/sprintBacklogs/${sprintId}/userStories/${userStoryId}/statut`, 'PUT', status);
    }

    // ==================== TASKS ====================
    async getTasks() {
        return this.request('/tasks');
    }

    async getTask(id) {
        return this.request(`/tasks/${id}`);
    }

    async createTask(data) {
        return this.request('/tasks', 'POST', data);
    }

    async addTaskToUserStory(taskId, userStoryId) {
        return this.request(`/tasks/${taskId}/userStory/${userStoryId}`, 'POST');
    }

    async updateTaskFromUserStory(taskId, userStoryId, data) {
        return this.request(`/tasks/${taskId}/userStory/${userStoryId}`, 'PUT', data);
    }

    async removeTaskFromUserStory(taskId, userStoryId) {
        return this.request(`/tasks/${taskId}/userStory/${userStoryId}`, 'DELETE');
    }

    async setTaskStatus(taskId, status) {
        return this.request(`/tasks/${taskId}/statut`, 'PUT', status);
    }

    // ==================== REPORTING ====================
    async getSprintReports() {
        return this.request('/reporting/sprints');
    }
}

const api = new API();