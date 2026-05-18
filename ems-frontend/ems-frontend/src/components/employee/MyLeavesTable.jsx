import { useEffect, useState } from "react";
import { getMyLeaves } from "../../services/LeaveService";

function MyLeavesTable() {
  const [leaves, setLeaves] = useState([]);

  useEffect(() => {
    fetchLeaves();
  }, []);

  const fetchLeaves = async () => {
    try {
      const res = await getMyLeaves();
      setLeaves(res.data.data);
    } catch (err) {
      console.error("Error fetching leaves", err);
    }
  };

  const getStatusBadge = (status) => {
    if (status === "APPROVED") return "badge bg-success";
    if (status === "REJECTED") return "badge bg-danger";
    return "badge bg-warning text-dark";
  };

  return (
    <table className="table table-hover text-center">
      <thead className="table-dark">
        <tr>
          <th>Start Date</th>
          <th>End Date</th>
          <th>Status</th>
          <th>Reason</th>
        </tr>
      </thead>

      <tbody>
        {leaves.map((leave) => (
          <tr key={leave.id}>
            <td>{leave.startDate}</td>
            <td>{leave.endDate}</td>
            <td>
              <span className={getStatusBadge(leave.status)}>
                {leave.status}
              </span>
            </td>
            <td>{leave.reason}</td>
          </tr>
        ))}
      </tbody>
    </table>
  );
}

export default MyLeavesTable;