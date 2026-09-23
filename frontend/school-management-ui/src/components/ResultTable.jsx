import { Edit3, Trash2 } from 'lucide-react'

export default function ResultTable({ results, canEdit, canDelete, onEdit, onDelete }) {
  if (!results.length) return <div className="empty-state">No results match this view.</div>
  return <div className="table-wrap"><table><thead><tr><th>Student ID</th><th>Subject</th><th>Marks</th><th>Grade</th><th className="actions-col">Actions</th></tr></thead><tbody>{results.map((result) => <tr key={result.resultId}><td><strong>#{result.studentId}</strong></td><td>{result.subject}</td><td>{result.marks}/100</td><td><span className="grade">{result.grade || (result.marks >= 90 ? 'A+' : result.marks >= 80 ? 'A' : result.marks >= 70 ? 'B' : result.marks >= 60 ? 'C' : result.marks >= 50 ? 'D' : 'F')}</span></td><td className="row-actions"><button className="table-icon" disabled={!canEdit} onClick={() => onEdit(result)} title={canEdit ? 'Edit marks' : 'Teacher permission required'}><Edit3 size={16} /></button><button className="table-icon danger" disabled={!canDelete} onClick={() => onDelete(result.resultId)} title={canDelete ? 'Delete' : 'Administrator permission required'}><Trash2 size={16} /></button></td></tr>)}</tbody></table></div>
}
