import api from './api'

const attendanceService = {
  list: () => api.get('/api/attendance'),
  byStudent: (studentId) => api.get(`/api/attendance/student/${studentId}`),
  get: (id) => api.get(`/api/attendance/${id}`),
  create: (attendance) => api.post('/api/attendance', attendance),
  update: (id, attendance) => api.put(`/api/attendance/${id}`, attendance),
  remove: (id) => api.delete(`/api/attendance/${id}`),
}

export default attendanceService
