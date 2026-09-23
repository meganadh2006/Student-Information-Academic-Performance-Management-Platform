import api from './api'

const userService = {
  list: () => api.get('/api/auth/users'),
}

export default userService