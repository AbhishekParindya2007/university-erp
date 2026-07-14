/** Shared API configuration for local development and Azure hosting. */
const isLocal = ["localhost", "127.0.0.1"].includes(window.location.hostname);
const API_BASE_URL = isLocal
  ? "http://localhost:8080/api"
  : "https://university-erp-api-sithari-hzeeg3aph9bpcaas.eastasia-01.azurewebsites.net/api";
window.API_BASE_URL = API_BASE_URL;
window.apiFetch = (path, options = {}) => fetch(`${API_BASE_URL}${path}`, {
  credentials: "include",
  ...options,
  headers: { "Accept": "application/json", ...(options.headers || {}) }
});
console.log("UniERP API:", API_BASE_URL);
