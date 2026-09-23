import { createContext, useContext, useEffect, useState } from 'react'
import { useNavigate } from 'react-router-dom'
import authService from '../services/authService'

const AuthContext = createContext(null)

const decodeJwtPayload = (token) => {
  if (!token) return null

  try {
    const base64Url = token.split('.')[1]
    if (!base64Url) return null

    const base64 = base64Url.replace(/-/g, '+').replace(/_/g, '/')
    const padded = base64.padEnd(base64.length + ((4 - (base64.length % 4)) % 4), '=')
    const json = decodeURIComponent(
      atob(padded)
        .split('')
        .map((char) => `%${`00${char.charCodeAt(0).toString(16)}`.slice(-2)}`)
        .join(''),
    )

    return JSON.parse(json)
  } catch {
    return null
  }
}

const buildUserFromToken = (token, fallbackUsername = 'User') => {
  const payload = decodeJwtPayload(token)
  if (!payload) return null

  return {
    username: payload.sub || payload.username || fallbackUsername,
    role: payload.role || payload.roles || 'FACULTY',
  }
}

export function AuthProvider({ children }) {
  const navigate = useNavigate()
  const [token, setToken] = useState(() => localStorage.getItem('school_token'))
  const [user, setUser] = useState(() => {
    const stored = localStorage.getItem('school_user')
    if (stored) {
      try {
        return JSON.parse(stored)
      } catch {
        return null
      }
    }

    const currentToken = localStorage.getItem('school_token')
    return buildUserFromToken(currentToken)
  })

  useEffect(() => {
    const expire = () => {
      setToken(null)
      setUser(null)
      navigate('/login', { replace: true })
    }
    window.addEventListener('auth-expired', expire)
    return () => window.removeEventListener('auth-expired', expire)
  }, [navigate])

  const login = async (credentials) => {
    const response = await authService.login(credentials)
    const nextToken = response.data.token
    const nextUser = buildUserFromToken(nextToken, credentials.username)
    localStorage.setItem('school_token', nextToken)
    localStorage.setItem('school_user', JSON.stringify(nextUser || { username: credentials.username, role: 'FACULTY' }))
    setToken(nextToken)
    setUser(nextUser || { username: credentials.username, role: 'FACULTY' })
    return response
  }

  const logout = () => {
    localStorage.removeItem('school_token')
    localStorage.removeItem('school_user')
    setToken(null)
    setUser(null)
    navigate('/login', { replace: true })
  }

  return <AuthContext.Provider value={{ token, user, isAuthenticated: Boolean(token), login, logout }}>{children}</AuthContext.Provider>
}

export const useAuth = () => useContext(AuthContext)
