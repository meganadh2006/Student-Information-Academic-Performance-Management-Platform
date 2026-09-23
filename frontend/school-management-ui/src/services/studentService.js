import api from './api'

const studentService = {
  list: () => api.get('/api/students'),
  get: (id) => api.get(`/api/students/${id}`),
  getReport: (id) => api.get(`/api/students/${id}/report`),
  create: (student) => api.post('/api/students', student),
  update: (id, student) => api.put(`/api/students/${id}`, student),
  remove: (id) => api.delete(`/api/students/${id}`),
  exists: (id) => api.get(`/api/students/${id}/exists`),
}

export default studentService
