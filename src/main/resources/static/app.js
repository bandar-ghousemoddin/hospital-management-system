const API = '/api';

// ---- Tab switching ----
document.querySelectorAll('.tab-btn').forEach(btn => {
  btn.addEventListener('click', () => {
    document.querySelectorAll('.tab-btn').forEach(b => b.classList.remove('active'));
    document.querySelectorAll('.tab-content').forEach(c => c.classList.remove('active'));
    btn.classList.add('active');
    document.getElementById(btn.dataset.tab).classList.add('active');
  });
});

// ================= PATIENTS =================
async function loadPatients() {
  const res = await fetch(`${API}/patients`);
  const patients = await res.json();
  const tbody = document.getElementById('patientTable');
  tbody.innerHTML = '';
  patients.forEach(p => {
    tbody.innerHTML += `<tr>
      <td>${p.id}</td><td>${p.name}</td><td>${p.age}</td><td>${p.gender || ''}</td><td>${p.phoneNumber || ''}</td>
      <td>
        <button class="edit-btn" onclick='editPatient(${JSON.stringify(p)})'>Edit</button>
        <button class="delete-btn" onclick="deletePatient(${p.id})">Delete</button>
      </td>
    </tr>`;
  });
  return patients;
}

document.getElementById('patientForm').addEventListener('submit', async (e) => {
  e.preventDefault();
  const id = document.getElementById('patientId').value;
  const patient = {
    name: document.getElementById('patientName').value,
    age: parseInt(document.getElementById('patientAge').value),
    gender: document.getElementById('patientGender').value,
    phoneNumber: document.getElementById('patientPhone').value,
    address: document.getElementById('patientAddress').value,
    medicalHistory: document.getElementById('patientHistory').value,
  };
  const url = id ? `${API}/patients/${id}` : `${API}/patients`;
  const method = id ? 'PUT' : 'POST';
  await fetch(url, { method, headers: {'Content-Type':'application/json'}, body: JSON.stringify(patient) });
  document.getElementById('patientForm').reset();
  document.getElementById('patientId').value = '';
  loadPatients();
  loadDoctorAndPatientDropdowns();
});

document.getElementById('patientCancel').addEventListener('click', () => {
  document.getElementById('patientForm').reset();
  document.getElementById('patientId').value = '';
});

function editPatient(p) {
  document.getElementById('patientId').value = p.id;
  document.getElementById('patientName').value = p.name;
  document.getElementById('patientAge').value = p.age;
  document.getElementById('patientGender').value = p.gender || 'Male';
  document.getElementById('patientPhone').value = p.phoneNumber || '';
  document.getElementById('patientAddress').value = p.address || '';
  document.getElementById('patientHistory').value = p.medicalHistory || '';
}

async function deletePatient(id) {
  if (!confirm('Delete this patient?')) return;
  await fetch(`${API}/patients/${id}`, { method: 'DELETE' });
  loadPatients();
  loadDoctorAndPatientDropdowns();
}

// ================= DOCTORS =================
async function loadDoctors() {
  const res = await fetch(`${API}/doctors`);
  const doctors = await res.json();
  const tbody = document.getElementById('doctorTable');
  tbody.innerHTML = '';
  doctors.forEach(d => {
    tbody.innerHTML += `<tr>
      <td>${d.id}</td><td>${d.name}</td><td>${d.specialization}</td><td>${d.phoneNumber || ''}</td>
      <td>
        <button class="edit-btn" onclick='editDoctor(${JSON.stringify(d)})'>Edit</button>
        <button class="delete-btn" onclick="deleteDoctor(${d.id})">Delete</button>
      </td>
    </tr>`;
  });
  return doctors;
}

document.getElementById('doctorForm').addEventListener('submit', async (e) => {
  e.preventDefault();
  const id = document.getElementById('doctorId').value;
  const doctor = {
    name: document.getElementById('doctorName').value,
    specialization: document.getElementById('doctorSpecialization').value,
    phoneNumber: document.getElementById('doctorPhone').value,
    email: document.getElementById('doctorEmail').value,
    availableDays: document.getElementById('doctorDays').value,
  };
  const url = id ? `${API}/doctors/${id}` : `${API}/doctors`;
  const method = id ? 'PUT' : 'POST';
  await fetch(url, { method, headers: {'Content-Type':'application/json'}, body: JSON.stringify(doctor) });
  document.getElementById('doctorForm').reset();
  document.getElementById('doctorId').value = '';
  loadDoctors();
  loadDoctorAndPatientDropdowns();
});

document.getElementById('doctorCancel').addEventListener('click', () => {
  document.getElementById('doctorForm').reset();
  document.getElementById('doctorId').value = '';
});

function editDoctor(d) {
  document.getElementById('doctorId').value = d.id;
  document.getElementById('doctorName').value = d.name;
  document.getElementById('doctorSpecialization').value = d.specialization;
  document.getElementById('doctorPhone').value = d.phoneNumber || '';
  document.getElementById('doctorEmail').value = d.email || '';
  document.getElementById('doctorDays').value = d.availableDays || '';
}

async function deleteDoctor(id) {
  if (!confirm('Delete this doctor?')) return;
  await fetch(`${API}/doctors/${id}`, { method: 'DELETE' });
  loadDoctors();
  loadDoctorAndPatientDropdowns();
}

// ================= APPOINTMENTS =================
async function loadDoctorAndPatientDropdowns() {
  const patients = await (await fetch(`${API}/patients`)).json();
  const doctors = await (await fetch(`${API}/doctors`)).json();
  const patientSelect = document.getElementById('appointmentPatient');
  const doctorSelect = document.getElementById('appointmentDoctor');
  patientSelect.innerHTML = patients.map(p => `<option value="${p.id}">${p.name}</option>`).join('');
  doctorSelect.innerHTML = doctors.map(d => `<option value="${d.id}">${d.name} (${d.specialization})</option>`).join('');
}

async function loadAppointments() {
  const res = await fetch(`${API}/appointments`);
  const appointments = await res.json();
  const tbody = document.getElementById('appointmentTable');
  tbody.innerHTML = '';
  appointments.forEach(a => {
    tbody.innerHTML += `<tr>
      <td>${a.id}</td>
      <td>${a.patient ? a.patient.name : ''}</td>
      <td>${a.doctor ? a.doctor.name : ''}</td>
      <td>${a.appointmentDate || ''}</td>
      <td>${a.appointmentTime || ''}</td>
      <td>${a.status || ''}</td>
      <td>
        <button class="delete-btn" onclick="deleteAppointment(${a.id})">Delete</button>
      </td>
    </tr>`;
  });
}

document.getElementById('appointmentForm').addEventListener('submit', async (e) => {
  e.preventDefault();
  const appointment = {
    patient: { id: parseInt(document.getElementById('appointmentPatient').value) },
    doctor: { id: parseInt(document.getElementById('appointmentDoctor').value) },
    appointmentDate: document.getElementById('appointmentDate').value,
    appointmentTime: document.getElementById('appointmentTime').value,
    status: document.getElementById('appointmentStatus').value,
    reason: document.getElementById('appointmentReason').value,
  };
  await fetch(`${API}/appointments`, { method: 'POST', headers: {'Content-Type':'application/json'}, body: JSON.stringify(appointment) });
  document.getElementById('appointmentForm').reset();
  loadAppointments();
});

document.getElementById('appointmentCancel').addEventListener('click', () => {
  document.getElementById('appointmentForm').reset();
});

async function deleteAppointment(id) {
  if (!confirm('Delete this appointment?')) return;
  await fetch(`${API}/appointments/${id}`, { method: 'DELETE' });
  loadAppointments();
}

// ---- Initial load ----
loadPatients();
loadDoctors();
loadAppointments();
loadDoctorAndPatientDropdowns();
