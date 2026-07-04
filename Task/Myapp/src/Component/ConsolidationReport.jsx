// import React, { useState } from 'react';
// import { generateConsolidationReport } from "../services/Consolidationservices";
// import "../ConsolidationReport.css";

// const MONTHS = [
//   'April', 'May', 'June', 'July', 'August', 'September',
//   'October', 'November', 'December', 'January', 'February', 'March'
// ];

// const GROUP_TYPES = ['AllGroup', 'RegularGroup', 'DefunctGroup'];

// const FAST_OPTIONS = [
//   'Federation 12AA',
//   'Federation Mutuals',
//   'Federation AOP',
//   'SUHAM AOP',
// ];

// const REPORT_TYPES_DROPDOWN = ['01 - Consolidation Baseline'];
// const REPORT_FREQUENCY = ['Daily', 'Weekly', 'Monthly'];
// const INSTITUTION_TYPES = ['DataViz'];
// const BRANCH_TYPES = ['Dhanam', 'Jeevidam'];

// const today = new Date().toISOString().split('T')[0];

// const initialFilters = {
//   reportType: '01 - Consolidation Baseline',
//   groupType: 'AllGroup',
//   monthFrom: 'April',
//   monthTo: 'March',
//   fast: 'Federation 12AA',
//   backupDate: today,
//   reportGenerateDate: today,
//   reportFrequency: 'Monthly',
//   institutionType: 'DataViz',
//   branchType: 'Dhanam',
// };

// export default function ConsolidationReport() {
//   const [filters, setFilters] = useState(initialFilters);
//   const [reportData, setReportData] = useState([]);
//   const [loading, setLoading] = useState(false);
//   const [error, setError] = useState('');
//   const [generated, setGenerated] = useState(false);

//   const handleChange = (e) => {
//     setFilters({ ...filters, [e.target.name]: e.target.value });
//   };

//   const handleReset = () => {
//     setFilters(initialFilters);
//     setReportData([]);
//     setGenerated(false);
//     setError('');
//   };

//   const handleGenerateReport = async () => {
//     setLoading(true);
//     setError('');
//     try {
//       const data = await generateConsolidationReport(filters);
//       setReportData(data);
//       setGenerated(true);
//     } catch (err) {
//       setError(
//         err.response?.data?.message ||
//         'Failed to generate report. Please check if the backend server is running.'
//       );
//     } finally {
//       setLoading(false);
//     }
//   };

//   const renderNull = (val) => (val === null || val === undefined ? '-' : val);

//   return (
//     <div className="cr-page">
//       {/* Page Header */}
//       <div className="cr-header">
//         <div className="cr-header-left">
//           <h1 className="cr-title">Viz Consolidation KF</h1>
//           <p className="cr-subtitle">Consolidation Report System</p>
//         </div>
//       </div>

//       {/* Filter Panel */}
//       <div className="cr-filter-card">
//         <div className="cr-section-label">Report Configuration</div>

//         {/* Row 1: Report Type */}
//         <div className="cr-row">
//           <div className="cr-field cr-field-full">
//             <label>Select Report Type</label>
//             <select name="reportType" value={filters.reportType} onChange={handleChange}>
//               {REPORT_TYPES_DROPDOWN.map((r) => (
//                 <option key={r}>{r}</option>
//               ))}
//             </select>
//           </div>
//         </div>

//         {/* Row 2: Filter Configuration */}
//         <div className="cr-section-label cr-mt">Filter Configuration</div>
//         <div className="cr-row cr-row-3">
//           <div className="cr-field">
//             <label>Group Type</label>
//             <select name="groupType" value={filters.groupType} onChange={handleChange}>
//               {GROUP_TYPES.map((g) => (
//                 <option key={g}>{g}</option>
//               ))}
//             </select>
//           </div>
//           <div className="cr-field">
//             <label>Month From</label>
//             <select name="monthFrom" value={filters.monthFrom} onChange={handleChange}>
//               {MONTHS.map((m) => (
//                 <option key={m}>{m}</option>
//               ))}
//             </select>
//           </div>
//           <div className="cr-field">
//             <label>Month To</label>
//             <select name="monthTo" value={filters.monthTo} onChange={handleChange}>
//               {MONTHS.map((m) => (
//                 <option key={m}>{m}</option>
//               ))}
//             </select>
//           </div>
//         </div>

//         {/* Row 3: FAST */}
//         <div className="cr-row">
//           <div className="cr-field cr-field-half">
//             <label>FAST</label>
//             <select name="fast" value={filters.fast} onChange={handleChange}>
//               {FAST_OPTIONS.map((f) => (
//                 <option key={f}>{f}</option>
//               ))}
//             </select>
//           </div>
//         </div>

//         {/* Row 4: Dates */}
//         <div className="cr-section-label cr-mt">Dates &amp; Report Info</div>
//         <div className="cr-row cr-row-2">
//           <div className="cr-field">
//             <label>Backup Date</label>
//             <input
//               type="date"
//               name="backupDate"
//               value={filters.backupDate}
//               onChange={handleChange}
//             />
//           </div>
//           <div className="cr-field">
//             <label>Report Generate Date</label>
//             <input
//               type="date"
//               name="reportGenerateDate"
//               value={filters.reportGenerateDate}
//               onChange={handleChange}
//             />
//           </div>
//         </div>

//         {/* Row 5: Report Frequency, Institution, Branch */}
//         <div className="cr-row cr-row-3">
//           <div className="cr-field">
//             <label>Report Type (Frequency)</label>
//             <select name="reportFrequency" value={filters.reportFrequency} onChange={handleChange}>
//               {REPORT_FREQUENCY.map((r) => (
//                 <option key={r}>{r}</option>
//               ))}
//             </select>
//           </div>
//           <div className="cr-field">
//             <label>Institution Type</label>
//             <select name="institutionType" value={filters.institutionType} onChange={handleChange}>
//               {INSTITUTION_TYPES.map((i) => (
//                 <option key={i}>{i}</option>
//               ))}
//             </select>
//           </div>
//           <div className="cr-field">
//             <label>Branch Type</label>
//             <select name="branchType" value={filters.branchType} onChange={handleChange}>
//               {BRANCH_TYPES.map((b) => (
//                 <option key={b}>{b}</option>
//               ))}
//             </select>
//           </div>
//         </div>

//         {/* Action Buttons */}
//         <div className="cr-actions">
//           <button className="cr-btn-reset" onClick={handleReset}>
//             ↺ Reset
//           </button>
//           <button
//             className="cr-btn-generate"
//             onClick={handleGenerateReport}
//             disabled={loading}
//           >
//             {loading ? (
//               <span className="cr-spinner">⟳ Generating...</span>
//             ) : (
//               '⚙ Generate Report'
//             )}
//           </button>
//         </div>
//       </div>

//       {/* Error */}
//       {error && (
//         <div className="cr-error">
//           <span>⚠</span> {error}
//         </div>
//       )}

//       {/* Report Table */}
//       {generated && reportData.length > 0 && (
//         <div className="cr-report-section">
//           <div className="cr-report-header">
//             <div>
//               <div className="cr-section-label">Consolidation Baseline Report</div>
//               <div className="cr-report-meta">
//                 Generated: {filters.reportGenerateDate} &nbsp;|&nbsp;
//                 Backup: {filters.backupDate} &nbsp;|&nbsp;
//                 Branch: {filters.branchType} &nbsp;|&nbsp;
//                 Period: {filters.monthFrom} – {filters.monthTo}
//               </div>
//             </div>
//             <div className="cr-count-badge">{reportData.length} Records</div>
//           </div>

//           <div className="cr-table-wrapper">
//             <table className="cr-table">
//               <thead>
//                 <tr>
//                   <th rowSpan="2">Si.No</th>
//                   <th rowSpan="2">Folder Name</th>
//                   <th rowSpan="2">Fed Code</th>
//                   <th rowSpan="2">Fed Name</th>
//                   <th rowSpan="2">Age (Yrs)</th>
//                   <th rowSpan="2">Panchayat</th>
//                   <th rowSpan="2">Village</th>
//                   <th colSpan="4" className="cr-group-header">Cluster</th>
//                   <th colSpan="4" className="cr-group-header">Regular Groups</th>
//                   <th colSpan="2" className="cr-group-header">Defunct Groups</th>
//                   <th rowSpan="2">Total Group</th>
//                   <th colSpan="4" className="cr-group-header">Regular Member</th>
//                   <th rowSpan="2">Locked Member</th>
//                   <th rowSpan="2">Total Members</th>
//                 </tr>
//                 <tr>
//                   {/* Cluster */}
//                   <th>As on Mar</th><th>Add</th><th>Drop</th><th>As on 04</th>
//                   {/* Regular Groups */}
//                   <th>As on Mar</th><th>Add</th><th>Drop</th><th>As on 04</th>
//                   {/* Defunct Groups */}
//                   <th>Add</th><th>Members</th>
//                   {/* Regular Member */}
//                   <th>As on Mar</th><th>Add</th><th>Drop</th><th>As on 04</th>
//                 </tr>
//               </thead>
//               <tbody>
//                 {reportData.map((row, idx) => (
//                   <tr key={row.fedCode} className={idx % 2 === 0 ? 'cr-row-even' : 'cr-row-odd'}>
//                     <td className="cr-td-center">{row.siNo}</td>
//                     <td className="cr-td-folder">{row.folderName}</td>
//                     <td className="cr-td-code">{row.fedCode}</td>
//                     <td className="cr-td-name">{row.fedName || '-'}</td>
//                     <td className="cr-td-center">{row.age}</td>
//                     <td className="cr-td-center">{row.panchayatCount}</td>
//                     <td className="cr-td-center">{row.villageCount}</td>
//                     {/* Cluster */}
//                     <td className="cr-td-center">{renderNull(row.clusterAsOnMarch)}</td>
//                     <td className="cr-td-center">{renderNull(row.clusterAdd)}</td>
//                     <td className="cr-td-center">{renderNull(row.clusterDrop)}</td>
//                     <td className="cr-td-center">{renderNull(row.clusterAsOn04)}</td>
//                     {/* Regular Groups */}
//                     <td className="cr-td-center">{renderNull(row.regularGroupsAsOnMarch)}</td>
//                     <td className="cr-td-center">{renderNull(row.regularGroupsAdd)}</td>
//                     <td className="cr-td-center">{renderNull(row.regularGroupsDrop)}</td>
//                     <td className="cr-td-center">{renderNull(row.regularGroupsAsOn04)}</td>
//                     {/* Defunct Groups */}
//                     <td className="cr-td-center">{renderNull(row.defunctGroupsAdd)}</td>
//                     <td className="cr-td-center">{renderNull(row.defunctGroupsMembers)}</td>
//                     {/* Total Members */}
//                     <td className="cr-td-center">{renderNull(row.totalGroups)}</td>
//                     {/* Regular Member */}
//                     <td className="cr-td-center">{renderNull(row.regularMemberAsOnMarch)}</td>
//                     <td className="cr-td-center">{renderNull(row.regularMemberAdd)}</td>
//                     <td className="cr-td-center">{renderNull(row.regularMemberDrop)}</td>
//                     <td className="cr-td-center">{renderNull(row.regularMemberAsOn04)}</td>
//                     {/* Locked / Total */}
//                     <td className="cr-td-center">{renderNull(row.lockedMember)}</td>
//                     <td className="cr-td-center">{renderNull(row.totalMembersLocked)}</td>
//                   </tr>
//                 ))}
//               </tbody>
//             </table>
//           </div>
//         </div>
//       )}

//       {generated && reportData.length === 0 && (
//         <div className="cr-empty">No data found for selected filters.</div>
//       )}
//     </div>
//   );
// }

import React, { useState } from 'react';
import { generateConsolidationReport } from "../services/Consolidationservices";
import "../ConsolidationReport.css";

const MONTHS = [
  'April', 'May', 'June', 'July', 'August', 'September',
  'October', 'November', 'December', 'January', 'February', 'March'
];

const GROUP_TYPES = ['AllGroup', 'RegularGroup', 'DefunctGroup'];

const FAST_OPTIONS = [
  'Federation 12AA',
  'Federation Mutuals',
  'Federation AOP',
  'SUHAM AOP',
];

const REPORT_TYPES_DROPDOWN = ['01 - Consolidation Baseline'];
const REPORT_FREQUENCY = ['Daily', 'Weekly', 'Monthly'];
const INSTITUTION_TYPES = ['DataViz'];
const BRANCH_TYPES = ['Dhanam', 'Jeevidam'];

const today = new Date().toISOString().split('T')[0];

const initialFilters = {
  reportType: '01 - Consolidation Baseline',
  groupType: 'AllGroup',
  monthFrom: 'April',
  monthTo: 'March',
  fast: 'Federation 12AA',
  backupDate: today,
  reportGenerateDate: today,
  reportFrequency: 'Monthly',
  institutionType: 'DataViz',
  branchType: 'Dhanam',
};

export default function ConsolidationReport() {
  const [filters, setFilters] = useState(initialFilters);
  const [reportData, setReportData] = useState([]);
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState('');
  const [generated, setGenerated] = useState(false);

  const handleChange = (e) => {
    setFilters({ ...filters, [e.target.name]: e.target.value });
  };

  const handleReset = () => {
    setFilters(initialFilters);
    setReportData([]);
    setGenerated(false);
    setError('');
  };

  const handleGenerateReport = async () => {
    setLoading(true);
    setError('');
    try {
      const data = await generateConsolidationReport(filters);
      setReportData(data);
      setGenerated(true);
    } catch (err) {
      setError(
        err.response?.data?.message ||
        'Failed to generate report. Please check if the backend server is running.'
      );
    } finally {
      setLoading(false);
    }
  };

  const renderNull = (val) => (val === null || val === undefined ? '-' : val);

  return (
    <div className="cr-page">
      {/* Page Header */}
      <div className="cr-header">
        <div className="cr-header-left">
          <h1 className="cr-title">Viz Consolidation KF</h1>
          <p className="cr-subtitle">Consolidation Report System</p>
        </div>
      </div>

      {/* Filter Panel */}
      <div className="cr-filter-card">
        <div className="cr-section-label">Report Configuration</div>

        {/* Row 1: Report Type */}
        <div className="cr-row">
          <div className="cr-field cr-field-full">
            <label>Select Report Type</label>
            <select name="reportType" value={filters.reportType} onChange={handleChange}>
              {REPORT_TYPES_DROPDOWN.map((r) => (
                <option key={r}>{r}</option>
              ))}
            </select>
          </div>
        </div>

        {/* Row 2: Filter Configuration */}
        <div className="cr-section-label cr-mt">Filter Configuration</div>
        <div className="cr-row cr-row-3">
          <div className="cr-field">
            <label>Group Type</label>
            <select name="groupType" value={filters.groupType} onChange={handleChange}>
              {GROUP_TYPES.map((g) => (
                <option key={g}>{g}</option>
              ))}
            </select>
          </div>
          <div className="cr-field">
            <label>Month From</label>
            <select name="monthFrom" value={filters.monthFrom} onChange={handleChange}>
              {MONTHS.map((m) => (
                <option key={m}>{m}</option>
              ))}
            </select>
          </div>
          <div className="cr-field">
            <label>Month To</label>
            <select name="monthTo" value={filters.monthTo} onChange={handleChange}>
              {MONTHS.map((m) => (
                <option key={m}>{m}</option>
              ))}
            </select>
          </div>
        </div>

        {/* Row 3: FAST */}
        <div className="cr-row">
          <div className="cr-field cr-field-half">
            <label>FAST</label>
            <select name="fast" value={filters.fast} onChange={handleChange}>
              {FAST_OPTIONS.map((f) => (
                <option key={f}>{f}</option>
              ))}
            </select>
          </div>
        </div>

        {/* Row 4: Dates */}
        <div className="cr-section-label cr-mt">Dates &amp; Report Info</div>
        <div className="cr-row cr-row-2">
          <div className="cr-field">
            <label>Backup Date</label>
            <input
              type="date"
              name="backupDate"
              value={filters.backupDate}
              onChange={handleChange}
            />
          </div>
          <div className="cr-field">
            <label>Report Generate Date</label>
            <input
              type="date"
              name="reportGenerateDate"
              value={filters.reportGenerateDate}
              onChange={handleChange}
            />
          </div>
        </div>

        {/* Row 5: Report Frequency, Institution, Branch */}
        <div className="cr-row cr-row-3">
          <div className="cr-field">
            <label>Report Type (Frequency)</label>
            <select name="reportFrequency" value={filters.reportFrequency} onChange={handleChange}>
              {REPORT_FREQUENCY.map((r) => (
                <option key={r}>{r}</option>
              ))}
            </select>
          </div>
          <div className="cr-field">
            <label>Institution Type</label>
            <select name="institutionType" value={filters.institutionType} onChange={handleChange}>
              {INSTITUTION_TYPES.map((i) => (
                <option key={i}>{i}</option>
              ))}
            </select>
          </div>
          <div className="cr-field">
            <label>Branch Type</label>
            <select name="branchType" value={filters.branchType} onChange={handleChange}>
              {BRANCH_TYPES.map((b) => (
                <option key={b}>{b}</option>
              ))}
            </select>
          </div>
        </div>

        {/* Action Buttons */}
        <div className="cr-actions">
          <button className="cr-btn-reset" onClick={handleReset}>
            ↺ Reset
          </button>
          <button
            className="cr-btn-generate"
            onClick={handleGenerateReport}
            disabled={loading}
          >
            {loading ? (
              <span className="cr-spinner">⟳ Generating...</span>
            ) : (
              '⚙ Generate Report'
            )}
          </button>
        </div>
      </div>

      {/* Error */}
      {error && (
        <div className="cr-error">
          <span>⚠</span> {error}
        </div>
      )}

      {/* Report Table */}
      {generated && reportData.length > 0 && (
        <div className="cr-report-section">
          <div className="cr-report-header">
            <div>
              <div className="cr-section-label">Consolidation Baseline Report</div>
              <div className="cr-report-meta">
                Generated: {filters.reportGenerateDate} &nbsp;|&nbsp;
                Backup: {filters.backupDate} &nbsp;|&nbsp;
                Branch: {filters.branchType} &nbsp;|&nbsp;
                Period: {filters.monthFrom} – {filters.monthTo}
              </div>
            </div>
            <div className="cr-count-badge">{reportData.length} Records</div>
          </div>

          <div className="cr-table-wrapper">
            <table className="cr-table">
              <thead>
                <tr>
                  <th rowSpan="2">Si.No</th>
                  <th rowSpan="2">Folder Name</th>
                  <th rowSpan="2">Fed Code</th>
                  <th rowSpan="2">Fed Name</th>
                  <th rowSpan="2">Age (Yrs)</th>
                  <th rowSpan="2">Panchayat</th>
                  <th rowSpan="2">Village</th>
                  <th colSpan="4" className="cr-group-header">Cluster</th>
                  <th colSpan="4" className="cr-group-header">Regular Groups</th>
                  <th colSpan="2" className="cr-group-header">Defunct Groups</th>
                  <th rowSpan="2">Total Members</th>
                  <th colSpan="4" className="cr-group-header">Regular Member</th>
                  <th rowSpan="2">Locked Member</th>
                  <th rowSpan="2">Total Members</th>
                </tr>
                <tr>
                  {/* Cluster */}
                  <th>As on Mar</th><th>Add</th><th>Drop</th><th>As on 04</th>
                  {/* Regular Groups */}
                  <th>As on Mar</th><th>Add</th><th>Drop</th><th>As on 04</th>
                  {/* Defunct Groups */}
                  <th>Add</th><th>Members</th>
                  {/* Regular Member */}
                  <th>As on Mar</th><th>Add</th><th>Drop</th><th>As on 04</th>
                </tr>
              </thead>
              <tbody>
                {reportData.map((row, idx) => (
                  <tr key={row.fedCode} className={idx % 2 === 0 ? 'cr-row-even' : 'cr-row-odd'}>
                    <td className="cr-td-center">{row.siNo}</td>
                    <td className="cr-td-folder">{row.folderName}</td>
                    <td className="cr-td-code">{row.fedCode}</td>
                    <td className="cr-td-name">{row.fedName || '-'}</td>
                    <td className="cr-td-center">{row.age}</td>
                    <td className="cr-td-center">{row.panchayatCount}</td>
                    <td className="cr-td-center">{row.villageCount}</td>
                    {/* Cluster */}
                    <td className="cr-td-center">{renderNull(row.clusterAsOnMarch)}</td>
                    <td className="cr-td-center">{renderNull(row.clusterAdd)}</td>
                    <td className="cr-td-center">{renderNull(row.clusterDrop)}</td>
                    <td className="cr-td-center">{renderNull(row.clusterAsOn04)}</td>
                    {/* Regular Groups */}
                    <td className="cr-td-center">{renderNull(row.regularGroupAsOnMarch)}</td>
                    <td className="cr-td-center">{renderNull(row.regularGroupAdd)}</td>
                    <td className="cr-td-center">{renderNull(row.regularGroupDrop)}</td>
                    <td className="cr-td-center">{renderNull(row.regularGroupAsOn04)}</td>
                    {/* Defunct Groups */}
                    <td className="cr-td-center">{renderNull(row.defunctGroupAdd)}</td>
                    <td className="cr-td-center">{renderNull(row.defunctGroupMembers)}</td>
                    {/* Total Members */}
                    <td className="cr-td-center">{renderNull(row.totalMembers)}</td>
                    {/* Regular Member */}
                    <td className="cr-td-center">{renderNull(row.regularMemberAsOnMarch)}</td>
                    <td className="cr-td-center">{renderNull(row.regularMemberAdd)}</td>
                    <td className="cr-td-center">{renderNull(row.regularMemberDrop)}</td>
                    <td className="cr-td-center">{renderNull(row.regularMemberAsOn04)}</td>
                    {/* Locked / Total */}
                    <td className="cr-td-center">{renderNull(row.lockedMember)}</td>
                    <td className="cr-td-center">{renderNull(row.totalMembersSecond)}</td>
                  </tr>
                ))}

              </tbody>
            </table>
          </div>
        </div>
      )}

      {generated && reportData.length === 0 && (
        <div className="cr-empty">No data found for selected filters.</div>
      )}
    </div>
  );
}



