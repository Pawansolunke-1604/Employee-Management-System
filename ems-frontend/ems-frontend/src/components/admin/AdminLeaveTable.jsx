import { useEffect, useState } from "react";
import { getAllLeaves, updateLeaveStatus } from "../../services/LeaveService";

function AdminLeaveTable() {
  const [leaves, setLeaves] = useState([]);

  useEffect(() => {
    fetchLeaves();
  }, []);

  const fetchLeaves = async () => {
    try {
      const res = await getAllLeaves();
      setLeaves(res.data.data);
    } catch (err) {
      console.error("Error fetching leaves", err);
    }
  };

  const handleStatus = async (id, status) => {
    try {
      await updateLeaveStatus(id, status);
      fetchLeaves();
    } catch (err) {
      console.error("Error updating leave", err);
    }
  };

  // 🔥 Status Badge Styling
  const getStatusBadge = (status) => {
    if (status === "APPROVED") return "badge bg-success";
    if (status === "REJECTED") return "badge bg-danger";
    return "badge bg-warning text-dark";
  };

  // 🔥 Get today's date
  const today = new Date().toISOString().split("T")[0];

  // 🔥 Filter employees on leave today
  const todayLeaves = leaves.filter((leave) => {
    return (
      leave.status === "APPROVED" &&
      leave.startDate <= today &&
      leave.endDate >= today
    );
  });

  return (
    <div className="container mt-4">

      {/* 🔥 Employees On Leave Today */}
      <div className="card mb-4 shadow-sm rounded-4">
        <div className="card-header bg-warning text-dark">
          <h5 className="mb-0">🟡 Employees On Leave Today</h5>
        </div>

        <div className="card-body">
          {todayLeaves.length === 0 ? (
            <p className="text-muted">No employees on leave today</p>
          ) : (
            <div className="d-flex flex-wrap gap-2">
              {todayLeaves.map((leave) => (
                <span key={leave.id} className="badge bg-warning text-dark p-2">
                  EMP-{leave.employeeId}
                </span>
              ))}
            </div>
          )}
        </div>
      </div>

      {/* 🔥 Main Leave Table */}
      <div className="card shadow-lg rounded-4">
        <div className="card-header bg-dark text-white">
          <h4 className="mb-0">📋 Employee Leave Requests</h4>
        </div>

        <div className="card-body">
          <table className="table table-hover align-middle text-center">
            <thead className="table-dark">
              <tr>
                <th>Employee</th>
                <th>Start Date</th>
                <th>End Date</th>
                <th>Status</th>
                <th>Reason</th>
                <th>Action</th>
              </tr>
            </thead>

            <tbody>
              {leaves.map((leave) => (
                <tr key={leave.id}>
                  <td>
                    <strong>EMP-{leave.employeeId}</strong>
                  </td>

                  <td>{leave.startDate}</td>
                  <td>{leave.endDate}</td>

                  <td>
                    <span className={getStatusBadge(leave.status)}>
                      {leave.status}
                    </span>
                  </td>

                  <td>{leave.reason}</td>

                  <td>
                    {leave.status === "PENDING" ? (
                      <>
                        <button
                          className="btn btn-success btn-sm me-2"
                          onClick={() =>
                            handleStatus(leave.id, "APPROVED")
                          }
                        >
                          ✔ Approve
                        </button>

                        <button
                          className="btn btn-danger btn-sm"
                          onClick={() =>
                            handleStatus(leave.id, "REJECTED")
                          }
                        >
                          ✖ Reject
                        </button>
                      </>
                    ) : (
                      <span className="text-muted">No Action</span>
                    )}
                  </td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      </div>

    </div>
  );
}

export default AdminLeaveTable;