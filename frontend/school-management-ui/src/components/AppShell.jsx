import { useState } from 'react'
import Navbar from './Navbar'
import Sidebar from './Sidebar'

export default function AppShell({ title, subtitle, actions, children }) {
  const [menuOpen, setMenuOpen] = useState(false)
  return <div className="app-shell"><Sidebar open={menuOpen} onClose={() => setMenuOpen(false)} /><div className="main-area"><Navbar onMenu={() => setMenuOpen(true)} /><main className="page-content"><div className="page-heading"><div><span className="eyebrow">EduPulse academy</span><h1>{title}</h1><p>{subtitle}</p></div>{actions}</div>{children}</main></div>{menuOpen && <button className="overlay" onClick={() => setMenuOpen(false)} aria-label="Close menu" />}</div>
}
