import { useState } from 'react'
import { Menu, Bell, LogOut } from 'lucide-react'
import { useAuth } from '../context/AuthContext'

export default function Navbar({ onMenu }) {
  const [notificationsOpen, setNotificationsOpen] = useState(false)
  const { user, logout } = useAuth()
  return (
    <header className="topbar">
      <button className="icon-button mobile-menu" onClick={onMenu} aria-label="Open menu"><Menu size={20} /></button>
      <div className="topbar-title"><span className="eyebrow">School operations</span><strong>Good morning, {user?.username || 'there'}</strong></div>
      <div className="topbar-actions"><div className="notification-wrap"><button className="icon-button" onClick={() => setNotificationsOpen((open) => !open)} aria-label="Notifications" aria-expanded={notificationsOpen}><Bell size={19} /></button>{notificationsOpen && <div className="notification-popover"><strong>Notifications</strong><p>You're all caught up.</p></div>}</div><button className="logout-button" onClick={logout}><LogOut size={17} /> Log out</button></div>
    </header>
  )
}
