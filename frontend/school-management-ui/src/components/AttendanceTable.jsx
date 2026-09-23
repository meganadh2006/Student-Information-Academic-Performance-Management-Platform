import { Edit3, Trash2 } from 'lucide-react'

export default function AttendanceTable({ records, canDelete, onEdit, onDelete }) {
  if (!records.length) return <div className="empty-state">No attendance records match this view.</div>
  return <div className="table-wrap"><table><thead><tr><th>Student ID</th><th>Date</th><th>Status</th><th className="actions-col">Actions</th></tr></thead><tbody>{records.map((record) => <tr key={record.attendanceId}><td><strong>#{record.studentId}</strong></td><td>{record.date}</td><td><span className={`status ${record.status === 'PRESENT' ? 'status-present' : 'status-absent'}`}>{record.status}</span></td><td className="row-actions"><button className="table-icon" onClick={() => onEdit(record)} title="Edit"><Edit3 size={16} /></button><button className="table-icon danger" disabled={!canDelete} onClick={() => onDelete(record.attendanceId)} title={canDelete ? 'Delete' : 'Administrator permission required'}><Trash2 size={16} /></button></td></tr>)}</tbody></table></div>
}
