// pages/auth.js
function showAuth(type) {
    console.log('showAuth appelé avec type:', type);
    document.getElementById('form-login').classList.toggle('hidden', type !== 'login');
    document.getElementById('form-register').classList.toggle('hidden', type !== 'register');
}

async function login() {
    console.log('login appelé');
    
    const email = document.getElementById('login-email').value;
    const password = document.getElementById('login-pass').value;
    
    if (!email || !password) {
        alert("Veuillez remplir tous les champs");
        return;
    }
    
    try {
        console.log('Tentative de login avec:', email);
        const data = await api.login(email, password);
        console.log('Réponse login:', data);
        
        if (data && data.token) {
            api.setToken(data.token);
            localStorage.setItem("role", data.role);
            window.userRole = data.role;
            showDashboard();
        } else {
            alert("Identifiants incorrects !");
        }
    } catch (e) { 
        console.error('Erreur login:', e);
        alert("Erreur serveur"); 
    }
}

async function register() {
    console.log('register appelé');
    
    const email = document.getElementById('reg-email').value;
    const password = document.getElementById('reg-pass').value;
    const role = document.getElementById('reg-role').value;

    if (!email || !password) {
        alert("Veuillez remplir tous les champs");
        return;
    }

    try {
        console.log('Tentative d\'inscription avec:', email, role);
        const data = await api.register(email, password, role);
        console.log('Réponse register:', data);

        if (data && data.token) {
            api.setToken(data.token);
            localStorage.setItem("role", data.role);
            window.userRole = data.role;
            showDashboard();
        } else {
            alert("Erreur inscription");
        }
    } catch (e) { 
        console.error('Erreur register:', e);
        alert("Erreur serveur"); 
    }
}

function logout() {
    console.log('logout appelé');
    api.clearToken();
    localStorage.removeItem("role");
    location.reload();
}