// ============================================================
// MedVault — Authentication & Session
// NOTE: api.js must be loaded before auth.js
// ============================================================

// ── Session ───────────────────────────────────────────────────
function getSession() {
    try { return JSON.parse(sessionStorage.getItem('mv_session') || localStorage.getItem('mv_session') || 'null'); }
    catch (e) { return null; }
}
function setSession(user) {
    const s = JSON.stringify(user);
    sessionStorage.setItem('mv_session', s);
    localStorage.setItem('mv_session', s);
}
function clearSession() {
    sessionStorage.removeItem('mv_session');
    localStorage.removeItem('mv_session');
    removeToken();
}

function requireAuth(allowedRoles) {
    const session = getSession();
    if (!session) { window.location.href = 'index.html'; return null; }
    if (allowedRoles && !allowedRoles.includes(session.role)) {
        redirectByRole(session.role);
        return null;
    }
    return session;
}

function redirectByRole(role) {
    if (role === 'patient') window.location.href = 'dashboard.html';
    else if (role === 'doctor') window.location.href = 'doctor-dashboard.html';
    else if (role === 'admin') window.location.href = 'admin-dashboard.html';
    else window.location.href = 'index.html';
}

function logout() {
    clearSession();
    window.location.href = 'index.html';
}

// ── Navbar with live unread count ─────────────────────────────
function renderNavbar(role) {
    const links = role === 'patient'
        ? `<a href="dashboard.html">Dashboard</a>
           <a href="history.html">History</a>
           <a href="records.html">Records</a>
           <a href="profile.html">Profile</a>`
        : role === 'doctor'
            ? `<a href="doctor-dashboard.html">Dashboard</a>
               <a href="doctor-profile.html">Profile</a>`
            : `<a href="admin-dashboard.html">Dashboard</a>`;

    const homeHref = role === 'doctor' ? 'doctor-dashboard.html'
        : role === 'admin' ? 'admin-dashboard.html' : 'dashboard.html';

    const html = `
  <nav class="navbar">
    <a href="${homeHref}" class="navbar-brand">MEDVAULT</a>
    <div class="navbar-right">
      ${links}
      <button class="notif-btn" id="notif-nav-btn" onclick="window.location.href='notifications.html'" title="Notifications">
        🔔 <span class="notif-badge" id="notif-badge" style="display:none">0</span>
      </button>
      <button class="logout-btn" onclick="logout()">LOG OUT</button>
      <div class="avatar-icon" onclick="window.location.href='${role === 'doctor' ? 'doctor-profile.html' : role === 'admin' ? 'admin-dashboard.html' : 'profile.html'}'">👤</div>
    </div>
  </nav>`;

    // Async update badge
    if (getToken()) {
        apiGetUnreadCount().then(d => {
            const badge = document.getElementById('notif-badge');
            if (badge && d.count > 0) { badge.style.display = ''; badge.textContent = d.count; }
        }).catch(() => { });
    }
    return html;
}

// ── Toast ─────────────────────────────────────────────────────
function showToast(message, type = 'success') {
    let container = document.getElementById('toast-container');
    if (!container) {
        container = document.createElement('div');
        container.id = 'toast-container';
        container.className = 'toast-container';
        document.body.appendChild(container);
    }
    const toast = document.createElement('div');
    toast.className = `toast ${type}`;
    toast.textContent = message;
    container.appendChild(toast);
    setTimeout(() => toast.remove(), 3100);
}

// ── Utility ───────────────────────────────────────────────────
function genId() { return '_' + Math.random().toString(36).substr(2, 9); }

function formatDate(dateStr) {
    if (!dateStr) return '';
    const d = new Date(dateStr);
    return d.toLocaleDateString('en-IN', { day: 'numeric', month: 'long', year: 'numeric' });
}

function timeAgo(dateStr) {
    const diff = Date.now() - new Date(dateStr).getTime();
    const min = Math.floor(diff / 60000);
    if (min < 1) return 'just now';
    if (min < 60) return min + ' min ago';
    const h = Math.floor(min / 60);
    if (h < 24) return h + ' hour' + (h > 1 ? 's' : '') + ' ago';
    const d = Math.floor(h / 24);
    return d + ' day' + (d > 1 ? 's' : '') + ' ago';
}
