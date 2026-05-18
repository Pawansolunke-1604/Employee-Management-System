import API from "./api";

//APPLY LEAVE 
export const applyLeave = (data) =>{
    return API.post("/leaves/apply",data);
}

export const getMyLeaves = () => {
  return API.get("/leaves/my");
};

export const updateLeaveStatus = (id, status) => {
  if (status === "APPROVED") {
    return API.put(`/leaves/${id}/approve?comment=Approved by admin`);
  } else {
    return API.put(`/leaves/${id}/reject?comment=Rejected by admin`);
  }
};

// Get All Leaves (Admin)
export const getAllLeaves = () => {
  return API.get("/leaves/all");
};

// Approve
export const approveLeave = (id, comment) => {
  return API.put(`/leaves/${id}/approve?comment=${comment}`);
};

// Reject
export const rejectLeave = (id, comment) => {
  return API.put(`/leaves/${id}/reject?comment=${comment}`);
};