import React from 'react'

export default function GradeSheet({ student, results = [], summary = {}, attendance = {} }) {
  const dateFormatted = new Date().toLocaleDateString('en-US', {
    year: 'numeric',
    month: 'long',
    day: 'numeric',
  })

  const attendancePct = attendance?.percentage ?? 100
  const eligibilityStatus = attendance?.eligibilityStatus || (attendancePct >= 85 ? 'ELIGIBLE' : attendancePct >= 75 ? 'CONDONATION_REQUIRED' : 'DETAINED')

  return (
    <div className="grade-sheet-container">
      <div className="grade-sheet-header">
        <div className="academy-brand">
          <h1>EDUPULSE ACADEMY</h1>
          <p className="academy-subtitle">OFFICIAL GRADE SHEET / MARK SHEET</p>
          <div className="academy-divider"></div>
        </div>
      </div>

      <div className="grade-sheet-info-block">
        <div className="info-title">Student Information</div>
        <div className="info-grid">
          <div className="info-item">
            <span className="label">Student ID:</span>
            <strong className="value">#{student?.studentId}</strong>
          </div>
          <div className="info-item">
            <span className="label">Student Name:</span>
            <strong className="value">{student?.name}</strong>
          </div>
          <div className="info-item">
            <span className="label">Course / Class:</span>
            <strong className="value">{student?.class} ({student?.section || 'A'})</strong>
          </div>
          <div className="info-item">
            <span className="label">Academic Year:</span>
            <strong className="value">{student?.academicYear || '2025-2026'}</strong>
          </div>
          <div className="info-item">
            <span className="label">Attendance:</span>
            <strong className="value">{attendancePct}% ({attendance.presentDays || 0}/{attendance.totalWorkingDays || 0} days)</strong>
          </div>
          <div className="info-item">
            <span className="label">Attendance Status:</span>
            <strong className={`value status-text-${eligibilityStatus.toLowerCase()}`}>
              {eligibilityStatus === 'ELIGIBLE' && 'CLEAN / UNRESTRICTED (>= 85%)'}
              {eligibilityStatus === 'CONDONATION_REQUIRED' && 'CONDONATION REQUIRED (75% - 85%)'}
              {eligibilityStatus === 'DETAINED' && 'DETAINED (< 75%)'}
            </strong>
          </div>
        </div>
      </div>

      <div className="grade-sheet-table-wrap">
        <table className="grade-sheet-table">
          <thead>
            <tr>
              <th>Subject</th>
              <th>Internal Marks</th>
              <th>External Marks</th>
              <th>Total</th>
              <th>Maximum</th>
              <th>Grade</th>
              <th>Result</th>
            </tr>
          </thead>
          <tbody>
            {results.length > 0 ? (
              results.map((item, idx) => (
                <tr key={item.resultId || idx}>
                  <td className="subject-name">{item.subject}</td>
                  <td>{item.internalMarks ?? (item.marks ? Math.min(item.marks, 40) : 0)}</td>
                  <td>{item.externalMarks ?? (item.marks ? Math.max(0, item.marks - 40) : 0)}</td>
                  <td><strong>{item.totalMarks ?? item.marks ?? 0}</strong></td>
                  <td>{item.maximumMarks || 100}</td>
                  <td>
                    <span className="grade-pill">{item.grade || 'F'}</span>
                  </td>
                  <td>
                    <span className={`result-tag ${(item.result || (item.marks >= 40 ? 'PASS' : 'FAIL')) === 'PASS' ? 'pass' : 'fail'}`}>
                      {item.result || (item.marks >= 40 ? 'PASS' : 'FAIL')}
                    </span>
                  </td>
                </tr>
              ))
            ) : (
              <tr>
                <td colSpan="7" className="text-center muted">No subject marks recorded.</td>
              </tr>
            )}
          </tbody>
        </table>
      </div>

      <div className="grade-sheet-summary">
        <div className="summary-box">
          <div className="summary-row">
            <span>Grand Total Marks Obtained:</span>
            <strong>{summary?.totalMarks ?? 0}</strong>
          </div>
          <div className="summary-row">
            <span>Maximum Marks:</span>
            <strong>{summary?.maximumMarks ?? 0}</strong>
          </div>
          <div className="summary-row">
            <span>Overall Percentage:</span>
            <strong>{summary?.percentage ?? 0}%</strong>
          </div>
          <div className="summary-row">
            <span>Overall Grade:</span>
            <strong className="grade-highlight">{summary?.grade || 'N/A'}</strong>
          </div>
          <div className="summary-row final-result-row">
            <span>Final Result:</span>
            <strong className={`final-result ${(summary?.result || 'FAIL') === 'PASS' ? 'pass' : 'fail'}`}>
              {summary?.result || 'N/A'}
            </strong>
          </div>
        </div>
      </div>

      <div className="grade-sheet-signatures">
        <div className="sig-block">
          <div className="sig-line">___________________________</div>
          <span>Class Teacher</span>
        </div>
        <div className="sig-block">
          <div className="sig-line">___________________________</div>
          <span>Authorized Officer</span>
        </div>
        <div className="sig-block">
          <div className="sig-date">{dateFormatted}</div>
          <span>Date</span>
        </div>
      </div>
    </div>
  )
}
