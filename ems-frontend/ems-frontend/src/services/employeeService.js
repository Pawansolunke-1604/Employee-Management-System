import API from "./api";

// 🔥 helper to attach token
const getAuthHeader = () => {
  const token = localStorage.getItem("token");
  return {
    headers: {
      Authorization: `Bearer ${token}`
    }
  };
};

// ✅ get all employees
export const getEmployees = () => {
  return API.get("/employees", getAuthHeader());
};

// ✅ delete employee
export const deleteEmployee = (id) => {
  return API.delete(`/employees/${id}`, getAuthHeader());
};

// ✅ update employee
export const updateEmployee = (id, data) => {
  return API.put(`/employees/${id}`, data, getAuthHeader());
};

// ✅ create employee (NEW 🔥)
export const createEmployee = (data) => {
  return API.post("/employees", data, getAuthHeader());
};