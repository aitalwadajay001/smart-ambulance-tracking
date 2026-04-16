// =============================================
// api.js — centralized fetch wrapper
// =============================================

const BASE = '/api';

function getToken() {
  return localStorage.getItem('amb_token');
}

async function request(method, path, body = null) {
  const headers = { 'Content-Type': 'application/json' };
  const token = getToken();
  if (token) headers['Authorization'] = `Bearer ${token}`;

  const opts = { method, headers };
  if (body) opts.body = JSON.stringify(body);

  const res = await fetch(BASE + path, opts);

  if (res.status === 401) {
    localStorage.clear();
    window.location.href = '/index.html';
    return;
  }

  const text = await res.text();
  let data;
  try { data = JSON.parse(text); } catch { data = text; }

  if (!res.ok) {
    const msg = typeof data === 'string' ? data : (data.message || data.error || 'Request failed');
    throw new Error(msg);
  }
  return data;
}

const api = {
  // Auth
  login:    (email, password)    => request('POST', '/auth/login', { email, password }),
  register: (data)               => request('POST', '/auth/register', data),

  // Emergency Requests
  createRequest:      (data)     => request('POST', '/requests', data),
  getMyRequests:      ()         => request('GET',  '/requests/my'),
  getRequest:         (id)       => request('GET',  `/requests/${id}`),
  updateStatus:       (id, s)    => request('PUT',  `/requests/${id}/status`, { status: s }),
  getEta:             (id)       => request('GET',  `/requests/${id}/eta`),
  getDriverRequests:  ()         => request('GET',  '/requests/driver/assigned'),
  getHospitalRequests:()         => request('GET',  '/requests/hospital/incoming'),

  // Ambulances
  getAmbulances:      ()         => request('GET',  '/ambulances'),
  getMyAmbulance:     ()         => request('GET',  '/ambulances/my'),
  updateAmbulanceStatus:(id, s)  => request('PUT',  `/ambulances/${id}/status`, { status: s }),

  // Hospitals
  getHospitals:       ()         => request('GET',  '/hospitals'),
  updateBeds:         (id, n)    => request('PUT',  `/hospitals/${id}/beds`, { availableBeds: n }),

  // Admin
  adminDashboard:     ()         => request('GET',  '/admin/dashboard'),
  adminRequests:      ()         => request('GET',  '/admin/requests'),
  adminAmbulances:    ()         => request('GET',  '/admin/ambulances'),
  adminUsers:         ()         => request('GET',  '/admin/users'),
};
