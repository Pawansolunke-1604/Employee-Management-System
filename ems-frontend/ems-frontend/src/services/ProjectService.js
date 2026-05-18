import API from "./api";

//get all projects
export const getProjects =() =>API.get("/projects");

//create new projects 
export const createProject =(data) => API.post("/projects",data);

// GET PROJECT EMPLOYEES
export const getProjectEmployees = (projectId) =>
  API.get(`/projects/${projectId}/employees`);

//assign employees
export const assignEmployeeToProject =(projectId,employeeId) => 
    API.post(`/projects/${projectId}/employees/${employeeId}`);