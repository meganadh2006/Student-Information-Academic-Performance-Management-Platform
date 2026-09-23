import { useEffect, useState } from 'react'

export default function ResultForm({ students = [], result, onSubmit, onCancel, saving }) {
  const [form, setForm] = useState({ className: '', studentId: '', subject: '', internalMarks: '', externalMarks: '' })
  const classes = [...new Set(students.map((student) => student.class))].sort((first, second) => Number(first) - Number(second))
  const classStudents = students.filter((student) => student.class === form.className)
  useEffect(() => { const selected = result && students.find((student) => student.studentId === result.studentId); setForm(result ? { className: selected?.class || '', studentId: result.studentId, subject: result.subject, internalMarks: result.internalMarks ?? '', externalMarks: result.externalMarks ?? '' } : { className: '', studentId: '', subject: '', internalMarks: '', externalMarks: '' }) }, [result, students])
  const change = (event) => { const { name, value } = event.target; setForm({ ...form, [name]: value, ...(name === 'className' ? { studentId: '' } : {}) }) }
  return <form className="form-grid attendance-form-grid" onSubmit={(event) => { event.preventDefault(); const internalMarks = Number(form.internalMarks); const externalMarks = Number(form.externalMarks); onSubmit({ ...form, studentId: Number(form.studentId), internalMarks, externalMarks, marks: internalMarks + externalMarks }) }}>
    <label>Class<select name="className" value={form.className} onChange={change} required><option value="">Select class</option>{classes.map((className) => <option key={className} value={className}>Class {className}</option>)}</select></label>
    <label>Student<select name="studentId" value={form.studentId} onChange={change} required disabled={!form.className}><option value="">{form.className ? 'Select student' : 'Select class first'}</option>{classStudents.map((student) => <option key={student.studentId} value={student.studentId}>{student.name} (#{student.studentId})</option>)}</select></label>
    <label>Subject<input name="subject" value={form.subject} onChange={change} required placeholder="e.g. Mathematics" /></label>
    <label>Internal marks (out of 40)<input type="number" min="0" max="40" name="internalMarks" value={form.internalMarks} onChange={change} required placeholder="0 - 40" /></label>
    <label>External marks (out of 60)<input type="number" min="0" max="60" name="externalMarks" value={form.externalMarks} onChange={change} required placeholder="0 - 60" /></label>
    <div className="form-actions"><button className="button button-primary" disabled={saving}>{saving ? 'Saving...' : result ? 'Update result' : 'Add result'}</button>{result && <button type="button" className="button button-ghost" onClick={onCancel}>Cancel</button>}</div>
  </form>
}
