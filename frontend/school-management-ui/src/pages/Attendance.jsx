import { useEffect, useState } from 'react'
import { useAuth } from '../context/AuthContext'
import AppShell from '../components/AppShell'
import AttendanceForm from '../components/AttendanceForm'
import AttendanceTable from '../components/AttendanceTable'
import attendanceService from '../services/attendanceService'
import studentService from '../services/studentService'
import { getErrorMessage } from '../services/api'

export default function Attendance() {
  const { user } = useAuth(); const isAdmin = user?.role === 'ADMIN'
  const [records, setRecords] = useState([]); const [editing, setEditing] = useState(null); const [showForm, setShowForm] = useState(false); const [studentFilter, setStudentFilter] = useState(''); const [loading, setLoading] = useState(true); const [saving, setSaving] = useState(false); const [error, setError] = useState('')
  const [students, setStudents] = useState([])
  const load = async () => { try { setLoading(true); const { data } = studentFilter ? await attendanceService.byStudent(studentFilter) : await attendanceService.list(); setRecords(data || []) } catch (err) { setError(getErrorMessage(err)) } finally { setLoading(false) } }
  useEffect(() => { load() }, [studentFilter])
  useEffect(() => { studentService.list().then(({ data }) => setStudents(data || [])).catch((err) => setError(getErrorMessage(err))) }, [])
  const save = async (form) => { try { setSaving(true); setError(''); if (editing) await attendanceService.update(editing.attendanceId, form); else await attendanceService.create(form); setEditing(null); setShowForm(false); await load() } catch (err) { setError(getErrorMessage(err)) } finally { setSaving(false) } }
  const remove = async (id) => { if (!window.confirm('Delete this attendance record?')) return; try { await attendanceService.remove(id); await load() } catch (err) { setError(getErrorMessage(err)) } }
  return <AppShell title="Attendance" subtitle="Record the day clearly, one learner at a time." actions={<button className="button button-primary" onClick={() => { setEditing(null); setShowForm(true) }}>+ Mark attendance</button>}>{error && <div className="alert alert-error">{error}</div>}{showForm && <section className="panel form-panel"><div className="panel-heading"><div><span className="eyebrow">Daily register</span><h2>{editing ? 'Edit attendance' : 'Mark attendance'}</h2></div></div><AttendanceForm students={students} record={editing} onSubmit={save} onCancel={() => { setEditing(null); setShowForm(false) }} saving={saving} /></section>}<section className="panel"><div className="panel-heading"><div><span className="eyebrow">Register</span><h2>Attendance records</h2></div><label className="inline-filter">Filter student<input type="number" min="1" placeholder="All" value={studentFilter} onChange={(e) => setStudentFilter(e.target.value)} /></label></div>{loading ? <div className="loading-state">Loading attendance...</div> : <AttendanceTable records={records} canDelete={isAdmin} onEdit={(record) => { setEditing(record); setShowForm(true) }} onDelete={remove} />}</section></AppShell>
}
