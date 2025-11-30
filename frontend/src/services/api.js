import axios from 'axios';

const API_BASE_URL = 'http://localhost:8080/api';

const api = axios.create({
  baseURL: API_BASE_URL,
  headers: {
    'Content-Type': 'application/json',
  },
});

// Request interceptor to add token
api.interceptors.request.use(
  (config) => {
    const token = localStorage.getItem('token');
    if (token) {
      config.headers.Authorization = `Bearer ${token}`;
    }
    return config;
  },
  (error) => {
    return Promise.reject(error);
  }
);

// Response interceptor to handle errors
api.interceptors.response.use(
  (response) => response,
  (error) => {
    if (error.response?.status === 401) {
      localStorage.removeItem('token');
      localStorage.removeItem('user');
      window.location.href = '/login';
    }
    return Promise.reject(error);
  }
);

// Auth API
export const authAPI = {
  register: (data) => api.post('/auth/register', data),
  login: (data) => api.post('/auth/login', data),
};

// Student API
export const studentAPI = {
  getDashboard: () => api.get('/student/dashboard'),
  getProfile: () => api.get('/student/profile'),
  updateProfile: (data) => api.put('/student/profile', data),
  getMarks: () => api.get('/student/marks'),
  getAttendance: () => api.get('/student/attendance'),
  getPerformance: () => api.get('/student/performance'),
};

// Teacher API
export const teacherAPI = {
  getAllStudents: (page = 0, size = 10) => 
    api.get(`/teacher/students?page=${page}&size=${size}`),
  getStudentPerformance: (studentId) => 
    api.get(`/teacher/students/${studentId}/performance`),
  generateReport: (studentId) => 
    api.post(`/teacher/students/${studentId}/generate-report`),
  addMarks: (data) => api.post('/teacher/marks', data),
  updateMarks: (data) => api.put('/teacher/marks', data),
  deleteMarks: (studentId, subjectId) => 
    api.delete(`/teacher/marks?studentId=${studentId}&subjectId=${subjectId}`),
  getStudentMarks: (studentId) => 
    api.get(`/teacher/marks/students/${studentId}`),
  addAttendance: (data) => api.post('/teacher/attendance', data),
  getStudentAttendance: (studentId) => 
    api.get(`/teacher/attendance/students/${studentId}`),
  getAttendancePercentage: (studentId, subjectId) => 
    api.get(`/teacher/attendance/students/${studentId}/subjects/${subjectId}/percentage`),
};

// Admin API
export const adminAPI = {
  getAllUsers: (page = 0, size = 10) => 
    api.get(`/admin/users?page=${page}&size=${size}`),
  getStudents: (page = 0, size = 10) => 
    api.get(`/admin/students?page=${page}&size=${size}`),
  getAttendanceSummary: (subjectId) => 
    api.get(`/admin/attendance/subjects/${subjectId}`),
  getMarksSummary: (subjectId) => 
    api.get(`/admin/marks/subjects/${subjectId}`),
  getOverallPerformance: () => api.get('/admin/performance'),
};

// Public API
export const publicAPI = {
  getCourses: () => api.get('/courses'),
  getSubjects: () => api.get('/subjects'),
};

export default api;

