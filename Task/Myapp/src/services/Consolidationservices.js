// import axios from 'axios';

// const BASE_URL = import.meta.env.VITE_API_URL || "http://localhost:8080/api/consolidation";

// const api = axios.create({
//   baseURL: BASE_URL,
//   headers: { 'Content-Type': 'application/json' },
// });

// export const generateConsolidationReport = async (filterData) => {
//   const response = await api.post('/consolidation/generate-report', filterData);
//   return response.data;
// };

// export const checkHealth = async () => {
//   const response = await api.get('/consolidation/health');
//   return response.data;
// };



// import axios from 'axios';

// /**
//  * When Vite proxy is active (dev), use relative URL → proxy forwards to :8080
//  * In production build, set VITE_API_URL env var to the real backend URL.
//  */
// const BASE_URL = import.meta.env?.VITE_API_URL ?? '/api';

// const api = axios.create({
//   baseURL: BASE_URL,           // e.g.  /api  →  http://localhost:8080/api  (via Vite proxy)
//   headers: { 'Content-Type': 'application/json' },
// });

// // Final URL: /api  +  /consolidation/generate-report
// //          = /api/consolidation/generate-report   ✓  (no duplicate segment)
// export const generateConsolidationReport = async (filterData) => {
//   const response = await api.post('/consolidation/generate-report', filterData);
//   return response.data.data; // unwrap the actual array from ReportResponse
// };

// export const checkHealth = async () => {
//   const response = await api.get('/consolidation/health');
//   return response.data;
// };



import axios from 'axios';

/**
 * When Vite proxy is active (dev), use relative URL → proxy forwards to :8080
 * In production build, set VITE_API_URL env var to the real backend URL.
 */
const BASE_URL = import.meta.env?.VITE_API_URL ?? '/api';

const api = axios.create({
  baseURL: BASE_URL,           // e.g.  /api  →  http://localhost:8080/api  (via Vite proxy)
  headers: { 'Content-Type': 'application/json' },
});

// Final URL: /api  +  /consolidation/generate-report
//          = /api/consolidation/generate-report   ✓  (no duplicate segment)
export const generateConsolidationReport = async (filterData) => {
  const response = await api.post('/consolidation/generate-report', filterData);
  return response.data.data; // unwrap the actual array from ReportResponse
};

export const checkHealth = async () => {
  const response = await api.get('/consolidation/health');
  return response.data;
};







