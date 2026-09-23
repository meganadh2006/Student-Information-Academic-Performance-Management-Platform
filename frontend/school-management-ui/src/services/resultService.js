import api from './api'

const resultService = {
  list: () => api.get('/api/results'),
  byStudent: (studentId) => api.get(`/api/results/student/${studentId}`),
  summary: (studentId) => api.get(`/api/results/student/${studentId}/summary`),
  get: (id) => api.get(`/api/results/${id}`),
  create: (result) => api.post('/api/results', result),
  update: (id, result) => api.put(`/api/results/${id}`, result),
  remove: (id) => api.delete(`/api/results/${id}`),
}

export default resultService
