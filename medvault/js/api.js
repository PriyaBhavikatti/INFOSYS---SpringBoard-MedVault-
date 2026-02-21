// ============================================================
// MedVault — API Client (centralised fetch wrapper)
// Backend: http://localhost:8080
// ============================================================

const API_BASE = 'http://localhost:8080/api';

// ── Token helpers ─────────────────────────────────────────────
function getToken() { return localStorage.getItem('mv_token'); }
function setToken(t) { localStorage.setItem('mv_token', t); }
function removeToken() { localStorage.removeItem('mv_token'); }

// ── Core fetch wrapper ────────────────────────────────────────
async function apiFetch(path, options = {}) {
    const token = getToken();
    const headers = { 'Content-Type': 'application/json', ...(options.headers || {}) };
    if (token) headers['Authorization'] = 'Bearer ' + token;

    const res = await fetch(API_BASE + path, { ...options, headers });
    const text = await res.text();
    let data;
    try { data = text ? JSON.parse(text) : {}; }
    catch { data = { error: text }; }

    if (!res.ok) {
        throw new Error(data.error || `HTTP ${res.status}`);
    }
    return data;
}

// Conveniences
const api = {
    get: (path) => apiFetch(path, { method: 'GET' }),
    post: (path, body) => apiFetch(path, { method: 'POST', body: JSON.stringify(body) }),
    put: (path, body) => apiFetch(path, { method: 'PUT', body: JSON.stringify(body) }),
    delete: (path) => apiFetch(path, { method: 'DELETE' }),
};

// ── Auth ──────────────────────────────────────────────────────
async function apiLogin(email, password) {
    const data = await api.post('/auth/login', { email, password });
    setToken(data.token);
    const session = {
        id: data.userId, name: data.name, email: data.email,
        role: data.role.toLowerCase(), doctorId: data.doctorId
    };
    setSession(session);
    return session;
}

async function apiRegister(payload) {
    const data = await api.post('/auth/register', payload);
    setToken(data.token);
    const session = {
        id: data.userId, name: data.name, email: data.email,
        role: 'patient', doctorId: null
    };
    setSession(session);
    return session;
}

// ── Hospitals ─────────────────────────────────────────────────
function apiGetHospitals() { return api.get('/hospitals'); }

// ── Doctors ───────────────────────────────────────────────────
function apiGetDoctors(hospitalId) {
    return api.get('/doctors' + (hospitalId ? '?hospitalId=' + hospitalId : ''));
}
function apiGetDoctor(id) { return api.get('/doctors/' + id); }
function apiGetMyDoctorProfile() { return api.get('/doctors/me'); }
function apiUpdateMyDoctorProfile(data) { return api.put('/doctors/me', data); }

// ── Users ─────────────────────────────────────────────────────
function apiGetMe() { return api.get('/users/me'); }
function apiUpdateMe(data) { return api.put('/users/me', data); }
// Aliases used by profile.html
const apiGetProfile = apiGetMe;
const apiUpdateProfile = apiUpdateMe;
function apiChangePassword(oldPassword, newPassword) {
    return api.put('/users/me/password', { oldPassword, newPassword });
}
// Admin helpers
function apiGetAllUsers() { return api.get('/users'); }

// ── Appointments ──────────────────────────────────────────────
function apiBookAppointment(data) { return api.post('/appointments', data); }
function apiGetMyAppointments() { return api.get('/appointments/my'); }
function apiGetDoctorAppointments() { return api.get('/appointments/doctor'); }
function apiGetDoctorTodaySchedule() { return api.get('/appointments/doctor/today'); }
function apiUpdateAppointmentStatus(id, status) {
    return api.put('/appointments/' + id + '/status', { status });
}
function apiCancelAppointment(id) { return api.delete('/appointments/' + id); }
function apiSubmitFeedback(id, rating, comment) {
    return api.put('/appointments/' + id + '/feedback', { rating, comment });
}
function apiGetAllAppointments() { return api.get('/appointments/all'); }

// ── Medical Records ───────────────────────────────────────────
function apiGetMyRecords() { return api.get('/records'); }
function apiUploadRecord(data) { return api.post('/records', data); }
function apiToggleConsent(id, consent) { return api.put('/records/' + id + '/consent', { consent }); }
function apiDeleteRecord(id) { return api.delete('/records/' + id); }

// ── Notifications ─────────────────────────────────────────────
function apiGetNotifications() { return api.get('/notifications'); }
function apiGetUnreadCount() { return api.get('/notifications/unread-count'); }
function apiMarkRead(id) { return api.put('/notifications/' + id + '/read', {}); }
function apiMarkAllRead() { return api.put('/notifications/read-all', {}); }
function apiDeleteNotification(id) { return api.delete('/notifications/' + id); }
