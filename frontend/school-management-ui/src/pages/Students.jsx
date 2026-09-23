import { useEffect, useState } from 'react'
import { useAuth } from '../context/AuthContext'
import AppShell from '../components/AppShell'
import StudentForm from '../components/StudentForm'
import StudentTable from '../components/StudentTable'
import studentService from '../services/studentService'
import { getErrorMessage } from '../services/api'

export default function Students() {
  const { user } = useAuth(); const isAdmin = user?.role === 'ADMIN'
  const [students, setStudents] = useState([]); const [editing, setEditing] = useState(null); const [showForm, setShowForm] = useState(false); const [loading, setLoading] = useState(true); const [saving, setSaving] = useState(false); const [error, setError] = useState('')
  const load = async () => { try { setLoading(true); const { data } = await studentService.list(); setStudents(data || []) } catch (err) { setError(getErrorMessage(err)) } finally { setLoading(false) } }
  useEffect(() => { load() }, [])
  const save = async (form) => { try { setSaving(true); setError(''); if (editing) await studentService.update(editing.studentId, form); else await studentService.create(form); setEditing(null); setShowForm(false); await load() } catch (err) { setError(getErrorMessage(err)) } finally { setSaving(false) } }
  const remove = async (id) => { if (!window.confirm('Delete this student and their record?')) return; try { await studentService.remove(id); await load() } catch (err) { setError(getErrorMessage(err)) } }
  return <AppShell title="Students" subtitle="Keep learner profiles accurate and easy to find." actions={<button className="button button-primary" disabled={!isAdmin} title={isAdmin ? 'Add student' : 'Administrator permission required'} onClick={() => { setEditing(null); setShowForm(true) }}>+ Add student</button>}>{error && <div className="alert alert-error">{error}</div>}{isAdmin && showForm && <section className="panel form-panel"><div className="panel-heading"><div><span className="eyebrow">{editing ? 'Edit record' : 'New record'}</span><h2>{editing ? 'Update student' : 'Add a student'}</h2></div></div><StudentForm student={editing} onSubmit={save} onCancel={() => { setEditing(null); setShowForm(false) }} saving={saving} /></section>}<section className="panel"><div className="panel-heading"><div><span className="eyebrow">Directory</span><h2>All students</h2></div><span className="count-badge">{students.length} records</span></div>{loading ? <div className="loading-state">Loading students...</div> : <StudentTable students={students} canManage={isAdmin} onEdit={(student) => { setEditing(student); setShowForm(true) }} onDelete={remove} />}</section></AppShell>
}
