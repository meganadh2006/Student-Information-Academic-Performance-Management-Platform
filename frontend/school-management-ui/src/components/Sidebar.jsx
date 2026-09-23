import { NavLink } from 'react-router-dom'
import { BarChart3, BookOpen, CalendarCheck, GraduationCap, LayoutDashboard, UserRound, Users, X } from 'lucide-react'
import { useAuth } from '../context/AuthContext'

const links = [
  { to: '/dashboard', label: 'Dashboard', icon: LayoutDashboard },
  { to: '/students', label: 'Students', icon: Users },
  { to: '/attendance', label: 'Attendance', icon: CalendarCheck },
  { to: '/results', label: 'Results', icon: BarChart3 },
]

export default function Sidebar({ open, onClose }) {
  const { user } = useAuth()
  return <aside className={`sidebar ${open ? 'sidebar-open' : ''}`}>
    <div className="brand"><div className="brand-mark"><GraduationCap size={22} /></div><div><strong>EduPulse</strong><span>{['FACULTY', 'TEACHER'].includes(user?.role) ? 'Faculty workspace' : 'Academy admin'}</span></div><button className="icon-button close-menu" onClick={onClose} aria-label="Close menu"><X size={19} /></button></div>
    <nav className="side-nav">{[...links, { to: '/register', label: 'User accounts', icon: UserRound }].map(({ to, label, icon: Icon }) => { const canOpen = user?.role === 'ADMIN' || to !== '/register'; return <NavLink key={to} to={canOpen ? to : '#'} onClick={(event) => { if (!canOpen) event.preventDefault(); onClose() }} aria-disabled={!canOpen} title={canOpen ? label : 'Administrator permission required'} className={({ isActive }) => `${isActive && canOpen ? 'active' : ''}${!canOpen ? ' disabled-link' : ''}`}><Icon size={18} />{label}</NavLink> })}</nav>
    <div className="sidebar-foot"><BookOpen size={18} /><div><span>Signed in as</span><strong>{user?.username || 'User'}</strong></div></div>
  </aside>
}
