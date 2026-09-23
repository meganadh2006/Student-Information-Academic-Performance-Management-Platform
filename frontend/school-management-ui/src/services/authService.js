import api from './api'

const authService = {
  login: (credentials) => api.post('/api/auth/login', credentials),
  register: (user) => api.post('/api/auth/register', user),
}

export default authService
