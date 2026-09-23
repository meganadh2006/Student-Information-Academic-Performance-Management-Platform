import { useEffect, useState } from 'react'
import { useAuth } from '../context/AuthContext'
import AppShell from '../components/AppShell'
import ResultForm from '../components/ResultForm'
import ResultTable from '../components/ResultTable'
import resultService from '../services/resultService'
import studentService from '../services/studentService'
import { getErrorMessage } from '../services/api'

export default function Results() {
  const { user } = useAuth(); const isAdmin = user?.role === 'ADMIN'; const canManageMarks = ['FACULTY', 'TEACHER'].includes(user?.role)
  const [results, setResults] = useState([]); const [students, setStudents] = useState([]); const [editing, setEditing] = useState(null); const [showForm, setShowForm] = useState(false); const [studentFilter, setStudentFilter] = useState(''); const [loading, setLoading] = useState(true); const [saving, setSaving] = useState(false); const [error, setError] = useState('')
  const load = async () => { try { setLoading(true); const { data } = studentFilter ? await resultService.byStudent(studentFilter) : await resultService.list(); setResults(data || []) } catch (err) { setError(getErrorMessage(err)) } finally { setLoading(false) } }
  useEffect(() => { load() }, [studentFilter])
  useEffect(() => { studentService.list().then(({ data }) => setStudents(data || [])).catch((err) => setError(getErrorMessage(err))) }, [])
  const save = async (form) => { try { setSaving(true); setError(''); if (editing) await resultService.update(editing.resultId, form); else await resultService.create(form); setEditing(null); setShowForm(false); await load() } catch (err) { setError(getErrorMessage(err)) } finally { setSaving(false) } }
  const remove = async (id) => { if (!window.confirm('Delete this result?')) return; try { await resultService.remove(id); await load() } catch (err) { setError(getErrorMessage(err)) } }
  return <AppShell title="Results" subtitle="Turn marks into a clear view of progress." actions={<button className="button button-primary" disabled={!canManageMarks} title={canManageMarks ? 'Add result' : 'Teacher permission required'} onClick={() => { setEditing(null); setShowForm(true) }}>+ Add result</button>}>{error && <div className="alert alert-error">{error}</div>}{canManageMarks && showForm && <section className="panel form-panel"><div className="panel-heading"><div><span className="eyebrow">Academic record</span><h2>{editing ? 'Edit result' : 'Add a result'}</h2></div></div><ResultForm students={students} result={editing} onSubmit={save} onCancel={() => { setEditing(null); setShowForm(false) }} saving={saving} /></section>}<section className="panel"><div className="panel-heading"><div><span className="eyebrow">Gradebook</span><h2>All results</h2></div><label className="inline-filter">Search student<input type="number" min="1" placeholder="All" value={studentFilter} onChange={(e) => setStudentFilter(e.target.value)} /></label></div>{loading ? <div className="loading-state">Loading results...</div> : <ResultTable results={results} canEdit={canManageMarks} canDelete={isAdmin} onEdit={(result) => { setEditing(result); setShowForm(true) }} onDelete={remove} />}</section></AppShell>
}
