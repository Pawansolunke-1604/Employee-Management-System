import { useEffect, useState } from "react";
import { useNavigate } from "react-router-dom"; 
import { getMyLeaves } from "../../services/LeaveService";
import EmployeeTopbar from "../../components/employee/EmployeeTopbar";

function EmployeeDashboard() {
  const [leaves, setLeaves] = useState([]);
  const navigate = useNavigate(); 

  useEffect(() => {
    fetchLeaves();
  }, []);

  const fetchLeaves = async () => {
    try {
      const res = await getMyLeaves();
      setLeaves(res.data.data || []); 
    } catch (err) {
      console.error("Error fetching leaves", err);
    }
  };

  const totalLeaves = leaves.length;
  const approvedLeaves = leaves.filter(l => l.status === "APPROVED").length;
  const pendingLeaves = leaves.filter(l => l.status === "PENDING").length;

  return (
    <>
      <EmployeeTopbar /> {/* ✅ Topbar added */}

      <div className="container mt-4">

        {/* DASHBOARD CARDS */}
        <div className="row mb-4">
          <div className="col-md-4">
            <div className="card shadow-sm p-3 text-center">
              <h5>Total Leaves</h5>
              <h3>{totalLeaves}</h3>
            </div>
          </div>

          <div className="col-md-4">
            <div className="card shadow-sm p-3 text-center">
              <h5>Approved</h5>
              <h3 className="text-success">{approvedLeaves}</h3>
            </div>
          </div>

          <div className="col-md-4">
            <div className="card shadow-sm p-3 text-center">
              <h5>Pending</h5>
              <h3 className="text-warning">{pendingLeaves}</h3>
            </div>
          </div>
        </div>

        {/* QUICK ACTION */}
        <div className="card mb-4 shadow-sm p-3">
          <h5>Quick Actions</h5>
          <button
            className="btn btn-primary mt-2"
            onClick={() => navigate("/employee/leaves")}
          >
            ➕ Apply Leave
          </button>
        </div>

        {/* RECENT LEAVES */}
        <div className="card shadow-sm">
          <div className="card-header">
            <h5>My Recent Leaves</h5>
          </div>

          <div className="card-body">
            <table className="table table-bordered text-center">
              <thead className="table-dark">
                <tr>
                  <th>Start</th>
                  <th>End</th>
                  <th>Status</th>
                </tr>
              </thead>

              <tbody>
                {leaves.slice(0, 5).map((leave) => (
                  <tr key={leave.id}>
                    <td>{leave.startDate}</td>
                    <td>{leave.endDate}</td>
                    <td>
                      <span
                        className={
                          leave.status === "APPROVED"
                            ? "badge bg-success"
                            : leave.status === "REJECTED"
                            ? "badge bg-danger"
                            : "badge bg-warning text-dark"
                        }
                      >
                        {leave.status}
                      </span>
                    </td>
                  </tr>
                ))}
              </tbody>
            </table>

            {leaves.length === 0 && (
              <p className="text-muted">No leaves found</p>
            )}
          </div>
        </div>

      </div>
    </>
  );
}

export default EmployeeDashboard;