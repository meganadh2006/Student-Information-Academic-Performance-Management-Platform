import { useEffect, useState } from 'react'

export default function AttendanceForm({ students = [], record, onSubmit, onCancel, saving }) {
  const [form, setForm] = useState({ className: '', studentId: '', date: new Date().toISOString().slice(0, 10), status: 'PRESENT' })
  const classes = [...new Set(students.map((student) => student.class))].sort((first, second) => Number(first) - Number(second))
  const classStudents = students.filter((student) => student.class === form.className)
  useEffect(() => { const selected = record && students.find((student) => student.studentId === record.studentId); setForm(record ? { className: selected?.class || '', studentId: record.studentId, date: record.date, status: record.status } : { className: '', studentId: '', date: new Date().toISOString().slice(0, 10), status: 'PRESENT' }) }, [record, students])
  const change = (event) => { const { name, value } = event.target; setForm({ ...form, [name]: value, ...(name === 'className' ? { studentId: '' } : {}) }) }
  return <form className="form-grid attendance-form-grid" onSubmit={(event) => { event.preventDefault(); onSubmit({ ...form, studentId: Number(form.studentId) }) }}>
    <label>Class<select name="className" value={form.className} onChange={change} required><option value="">Select class</option>{classes.map((className) => <option key={className} value={className}>Class {className}</option>)}</select></label>
    <label>Student<select name="studentId" value={form.studentId} onChange={change} required disabled={!form.className}><option value="">{form.className ? 'Select student' : 'Select class first'}</option>{classStudents.map((student) => <option key={student.studentId} value={student.studentId}>{student.name} (#{student.studentId})</option>)}</select></label>
    <label>Date<input type="date" name="date" value={form.date} onChange={change} required /></label>
    <label>Status<select name="status" value={form.status} onChange={change}><option value="PRESENT">Present</option><option value="ABSENT">Absent</option></select></label>
    <div className="form-actions"><button className="button button-primary" disabled={saving}>{saving ? 'Saving...' : record ? 'Update attendance' : 'Mark attendance'}</button>{record && <button type="button" className="button button-ghost" onClick={onCancel}>Cancel</button>}</div>
  </form>
}
