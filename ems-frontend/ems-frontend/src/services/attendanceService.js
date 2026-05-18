import API from "./api";

//mark attendance 
export const markAttendance =(data) =>{
   return API.post("/attendance",data);
}

//get all attendance
export const getAllAttendance =() =>{
   return API.get("/attendance");
}

//get by employee
export const getAttendanceByEmployee =(employeeId) =>{
   return API.get(`/attendance/employees/${employeeId}`);
}

export const getMyAttendance = () =>
  API.get("/attendance/me");



