import { Link } from 'react-router-dom'
import { Edit3, Eye, Trash2 } from 'lucide-react'

export default function StudentTable({ students, canManage, onEdit, onDelete }) {
  if (!students.length) return <div className="empty-state">No students found. Add the first student to get started.</div>
  return (
    <div className="table-wrap">
      <table>
        <thead>
          <tr>
            <th>Student</th>
            <th>Class</th>
            <th>Section</th>
            <th className="actions-col">Actions</th>
          </tr>
        </thead>
        <tbody>
          {students.map((student) => (
            <tr key={student.studentId}>
              <td>
                <Link to={`/students/${student.studentId}`} className="student-name-link">
                  <strong>{student.name}</strong>
                  <span className="muted">ID #{student.studentId}</span>
                </Link>
              </td>
              <td>{student.class}</td>
              <td>
                <span className="tag">{student.section}</span>
              </td>
              <td className="row-actions">
                <Link className="table-icon" to={`/students/${student.studentId}`} title="View Student Report">
                  <Eye size={16} />
                </Link>
                <button className="table-icon" disabled={!canManage} onClick={() => onEdit(student)} title={canManage ? 'Edit' : 'Administrator permission required'}>
                  <Edit3 size={16} />
                </button>
                <button className="table-icon danger" disabled={!canManage} onClick={() => onDelete(student.studentId)} title={canManage ? 'Delete' : 'Administrator permission required'}>
                  <Trash2 size={16} />
                </button>
              </td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  )
}
