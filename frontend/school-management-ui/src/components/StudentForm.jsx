import { useEffect, useState } from 'react'

const empty = { name: '', class: '', section: '' }

export default function StudentForm({ student, onSubmit, onCancel, saving }) {
  const [form, setForm] = useState(student ? { name: student.name || '', class: student.class || '', section: student.section || '' } : empty)
  useEffect(() => setForm(student ? { name: student.name || '', class: student.class || '', section: student.section || '' } : empty), [student])
  const change = (event) => setForm({ ...form, [event.target.name]: event.target.value })
  return <form className="form-grid" onSubmit={(event) => { event.preventDefault(); onSubmit(form) }}>
    <label>Full name<input name="name" value={form.name} onChange={change} required placeholder="e.g. Maya Patel" /></label>
    <label>Class<input name="class" value={form.class} onChange={change} required placeholder="e.g. 8" /></label>
    <label>Section<input name="section" value={form.section} onChange={change} required placeholder="e.g. A" /></label>
    <div className="form-actions"><button className="button button-primary" disabled={saving}>{saving ? 'Saving...' : student ? 'Update student' : 'Add student'}</button>{student && <button type="button" className="button button-ghost" onClick={onCancel}>Cancel</button>}</div>
  </form>
}
