import API from "./api";

// get all departments
export const getDepartments = () => API.get("/departments");

// get employees by department
export const getDepartmentEmployees = (id) =>
  API.get(`/departments/${id}/employees`);

//add departments api
export const addDepartment = (data) =>
    API.post("/departments",data);