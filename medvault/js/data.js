// ============================================================
// MedVault — Seed Data & localStorage Helpers
// ============================================================

const SEED_HOSPITALS = [
  { id:'h1', name:'Apollo Hospitals', type:'Multi Specialty', address:'Bangalore', rating:4.8, specialists:['Cardiology','Neurology','Oncology'], img:'🏥' },
  { id:'h2', name:'Manipal Hospitals', type:'Multi Specialty', address:'Bangalore', rating:4.7, specialists:['Orthopedics','Cardiology','Pediatrics'], img:'🏥' },
  { id:'h3', name:'Fortis Hospital', type:'Cardiology & Orthopedics', address:'Bangalore', rating:4.6, specialists:['Cardiology','Orthopedics'], img:'🏥' },
  { id:'h4', name:'Columbia Asia Hospital', type:'General Medicine', address:'Bangalore', rating:4.5, specialists:['General Medicine','Gynecology'], img:'🏥' },
  { id:'h5', name:'Narayana Health', type:'Multi Specialty', address:'Bangalore', rating:4.9, specialists:['Oncology','Cardiology','Pediatrics'], img:'🏥' },
  { id:'h6', name:'Aster CMI Hospital', type:'Neurology & Pediatrics', address:'Bangalore', rating:4.6, specialists:['Neurology','Pediatrics'], img:'🏥' },
];

const SEED_DOCTORS = [
  {
    id:'d1', name:'Dr. Sneha Deshmukh', specialty:'Gynecologist', hospitalId:'h4',
    hospitalName:'Columbia Asia Hospital', experience:'12 years',
    bio:'Dr. Sneha Deshmukh is a highly experienced and well-respected gynecologist and obstetrician. She specializes in women\'s reproductive health, high-risk pregnancies, fertility treatments, and menstrual disorders.',
    services:['High-Risk Pregnancy Management','Infertility Evaluation & Treatment','Polycystic Ovary Syndrome (PCOS) Management','Menstrual Disorders Treatment','Gynecological Surgeries','Cervical Cancer Screening & Vaccination'],
    availability:'Monday to Saturday (10:00 AM – 5:00 PM)',
    email:'sneha.doc@medvault.com', phone:'+91 9800000001',
    avatar:'👩‍⚕️', initial:'SD'
  },
  {
    id:'d2', name:'Dr. Arvind Kumar', specialty:'Oncologist', hospitalId:'h5',
    hospitalName:'Narayana Health', experience:'18 years',
    bio:'Dr. Arvind Kumar is a leading oncologist specializing in medical oncology with expertise in chemotherapy, targeted therapy, and immunotherapy.',
    services:['Cancer Diagnosis','Chemotherapy','Targeted Therapy','Immunotherapy','Palliative Care'],
    availability:'Monday to Friday (9:00 AM – 4:00 PM)',
    email:'arvind.doc@medvault.com', phone:'+91 9800000002',
    avatar:'👨‍⚕️', initial:'AK'
  },
  {
    id:'d3', name:'Dr. Priya Sharma', specialty:'Cardiologist', hospitalId:'h2',
    hospitalName:'Manipal Hospitals', experience:'14 years',
    bio:'Dr. Priya Sharma is an interventional cardiologist with specialization in coronary artery disease, heart failure, and advanced cardiac imaging.',
    services:['Echocardiography','Cardiac Catheterization','Angioplasty','Heart Failure Management','Preventive Cardiology'],
    availability:'Tuesday to Saturday (11:00 AM – 6:00 PM)',
    email:'priya.doc@medvault.com', phone:'+91 9800000003',
    avatar:'👩‍⚕️', initial:'PS'
  },
  {
    id:'d4', name:'Dr. Swathi Rao', specialty:'Pediatrician', hospitalId:'h6',
    hospitalName:'Aster CMI Hospital', experience:'10 years',
    bio:'Dr. Swathi Rao is a compassionate pediatrician dedicated to the health and well-being of children from newborns to adolescents.',
    services:['Well-Baby Checkups','Vaccinations','Growth & Development Monitoring','Pediatric Infections','Adolescent Medicine'],
    availability:'Monday to Saturday (9:00 AM – 5:00 PM)',
    email:'swathi.doc@medvault.com', phone:'+91 9800000004',
    avatar:'👩‍⚕️', initial:'SR'
  },
  {
    id:'d5', name:'Dr. Rajeev Menon', specialty:'Cardiologist', hospitalId:'h3',
    hospitalName:'Fortis Hospital', experience:'20 years',
    bio:'Dr. Rajeev Menon is a senior cardiologist with two decades of experience in managing complex heart conditions and performing advanced cardiac procedures.',
    services:['Cardiac Surgery','Electrophysiology','Pacemaker Implantation','Stress Testing','Holter Monitoring'],
    availability:'Monday to Friday (10:00 AM – 3:00 PM)',
    email:'rajeev.doc@medvault.com', phone:'+91 9800000005',
    avatar:'👨‍⚕️', initial:'RM'
  },
  {
    id:'d6', name:'Dr. Karthik Nair', specialty:'General Physician', hospitalId:'h4',
    hospitalName:'Columbia Asia Hospital', experience:'8 years',
    bio:'Dr. Karthik Nair provides comprehensive primary care for patients of all ages, focusing on preventive medicine and chronic disease management.',
    services:['General Consultations','Chronic Disease Management','Preventive Health Checkups','Minor Procedures','Health Certifications'],
    availability:'Monday to Saturday (8:00 AM – 4:00 PM)',
    email:'karthik.doc@medvault.com', phone:'+91 9800000006',
    avatar:'👨‍⚕️', initial:'KN'
  },
];

const SEED_USERS = [
  {
    id:'u1', name:'Ananya Iyer', email:'patient@medvault.com', password:'Patient@123',
    role:'patient', phone:'+91 9876543211', dob:'1995-05-14',
    bloodGroup:'O+', address:'Koramangala, Bangalore',
    allergies:'Penicillin', conditions:'PCOS',
    createdAt: '2025-01-10T10:00:00Z'
  },
  {
    id:'u2', name:'Richa Mehta', email:'richa@medvault.com', password:'Patient@123',
    role:'patient', phone:'+91 9988776655', dob:'1992-08-22',
    bloodGroup:'A+', address:'Indiranagar, Bangalore',
    allergies:'None', conditions:'Pregnancy',
    createdAt: '2025-01-15T10:00:00Z'
  },
  {
    id:'d1u', name:'Dr. Sneha Deshmukh', email:'sneha.doc@medvault.com', password:'Doctor@123',
    role:'doctor', doctorId:'d1', phone:'+91 9800000001',
    createdAt: '2025-01-01T10:00:00Z'
  },
  {
    id:'d2u', name:'Dr. Arvind Kumar', email:'arvind.doc@medvault.com', password:'Doctor@123',
    role:'doctor', doctorId:'d2', phone:'+91 9800000002',
    createdAt: '2025-01-01T10:00:00Z'
  },
  {
    id:'d3u', name:'Dr. Priya Sharma', email:'priya.doc@medvault.com', password:'Doctor@123',
    role:'doctor', doctorId:'d3', phone:'+91 9800000003',
    createdAt: '2025-01-01T10:00:00Z'
  },
  {
    id:'admin1', name:'MedVault Admin', email:'admin@medvault.com', password:'Admin@123',
    role:'admin',
    createdAt: '2025-01-01T10:00:00Z'
  },
];

const SEED_APPOINTMENTS = [
  {
    id:'apt1', patientId:'u1', patientName:'Ananya Iyer',
    patientEmail:'patient@medvault.com', patientPhone:'+91 9876543211',
    doctorId:'d1', doctorName:'Dr. Sneha Deshmukh', hospitalName:'Columbia Asia Hospital',
    date:'2025-03-15', time:'11:00 AM',
    reason:'I have been experiencing irregular menstrual cycles and severe cramps. I would like to consult Dr. Sneha to understand the cause and possible treatment options.',
    status:'pending', createdAt:'2025-03-10T09:00:00Z', reports:[]
  },
  {
    id:'apt2', patientId:'u2', patientName:'Richa Mehta',
    patientEmail:'richa.mehta@gmail.com', patientPhone:'+91 9988776655',
    doctorId:'d1', doctorName:'Dr. Sneha Deshmukh', hospitalName:'Columbia Asia Hospital',
    date:'2025-03-18', time:'2:00 PM',
    reason:'I am currently 5 months pregnant and need a routine check-up. I would like to discuss prenatal care and any necessary tests.',
    status:'pending', createdAt:'2025-03-11T10:00:00Z', reports:[]
  },
  {
    id:'apt3', patientId:'u1', patientName:'Ananya Iyer',
    patientEmail:'patient@medvault.com', patientPhone:'+91 9876543211',
    doctorId:'d3', doctorName:'Dr. Priya Sharma', hospitalName:'Manipal Hospitals',
    date:'2025-02-20', time:'3:00 PM',
    reason:'Routine cardiac checkup as recommended by my GP.',
    status:'completed', createdAt:'2025-02-15T09:00:00Z', reports:[]
  },
];

const SEED_RECORDS = [
  {
    id:'rec1', patientId:'u1', name:'Blood Test Report', category:'Lab Report',
    uploadedAt:'2025-02-10T10:00:00Z', size:'1.2 MB',
    hospital:'Apollo Hospitals', doctor:'Dr. Priya Sharma',
    consentGranted:false, icon:'🧪'
  },
  {
    id:'rec2', patientId:'u1', name:'PCOS Diagnosis Report', category:'Diagnosis',
    uploadedAt:'2025-01-25T10:00:00Z', size:'0.8 MB',
    hospital:'Columbia Asia Hospital', doctor:'Dr. Sneha Deshmukh',
    consentGranted:true, icon:'📋'
  },
  {
    id:'rec3', patientId:'u1', name:'Metformin Prescription', category:'Prescription',
    uploadedAt:'2025-01-25T11:00:00Z', size:'0.3 MB',
    hospital:'Columbia Asia Hospital', doctor:'Dr. Sneha Deshmukh',
    consentGranted:true, icon:'💊'
  },
];

const SEED_NOTIFICATIONS = [
  { id:'n1', title:'Appointment Confirmed', desc:'Your appointment with Dr. Sneha Deshmukh on March 15, 2025 at 11:00 AM has been confirmed.', time:'2 hours ago', type:'appointment', read:false },
  { id:'n2', title:'Prescription Refill Reminder', desc:'Your Metformin prescription is due for refill. Please consult your doctor.', time:'1 day ago', type:'prescription', read:false },
  { id:'n3', title:'Health Checkup Reminder', desc:'You are due for your annual health checkup. Book an appointment today!', time:'3 days ago', type:'checkup', read:true },
  { id:'n4', title:'Medical Record Shared', desc:'Dr. Priya Sharma has accessed your Blood Test Report with your consent.', time:'1 week ago', type:'record', read:true },
  { id:'n5', title:'New Doctor Available', desc:'Dr. Karthik Nair is now accepting appointments at Columbia Asia Hospital.', time:'2 weeks ago', type:'info', read:true },
];

// ── Storage Helpers ──────────────────────────────────────────
function initStorage() {
  if (!localStorage.getItem('mv_initialized')) {
    localStorage.setItem('mv_hospitals', JSON.stringify(SEED_HOSPITALS));
    localStorage.setItem('mv_doctors', JSON.stringify(SEED_DOCTORS));
    localStorage.setItem('mv_users', JSON.stringify(SEED_USERS));
    localStorage.setItem('mv_appointments', JSON.stringify(SEED_APPOINTMENTS));
    localStorage.setItem('mv_records', JSON.stringify(SEED_RECORDS));
    localStorage.setItem('mv_notifications', JSON.stringify(SEED_NOTIFICATIONS));
    localStorage.setItem('mv_initialized', '1');
  }
}

function getHospitals() { return JSON.parse(localStorage.getItem('mv_hospitals') || '[]'); }
function getDoctors() { return JSON.parse(localStorage.getItem('mv_doctors') || '[]'); }
function getUsers() { return JSON.parse(localStorage.getItem('mv_users') || '[]'); }
function setUsers(users) { localStorage.setItem('mv_users', JSON.stringify(users)); }
function getAppointments() { return JSON.parse(localStorage.getItem('mv_appointments') || '[]'); }
function setAppointments(apts) { localStorage.setItem('mv_appointments', JSON.stringify(apts)); }
function getRecords() { return JSON.parse(localStorage.getItem('mv_records') || '[]'); }
function setRecords(recs) { localStorage.setItem('mv_records', JSON.stringify(recs)); }
function getNotifications() { return JSON.parse(localStorage.getItem('mv_notifications') || '[]'); }
function setNotifications(ns) { localStorage.setItem('mv_notifications', JSON.stringify(ns)); }

function genId() { return '_' + Math.random().toString(36).substr(2,9); }

function formatDate(dateStr) {
  if(!dateStr) return '';
  const d = new Date(dateStr);
  return d.toLocaleDateString('en-IN', { day:'numeric', month:'long', year:'numeric' });
}

function timeAgo(dateStr) {
  const diff = Date.now() - new Date(dateStr).getTime();
  const min = Math.floor(diff/60000);
  if(min < 1) return 'just now';
  if(min < 60) return min + ' min ago';
  const h = Math.floor(min/60);
  if(h < 24) return h + ' hour' + (h>1?'s':'') + ' ago';
  const d = Math.floor(h/24);
  return d + ' day' + (d>1?'s':'') + ' ago';
}
