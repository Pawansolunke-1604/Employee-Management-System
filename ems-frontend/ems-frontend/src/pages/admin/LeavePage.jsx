import AdminLeaveTable from "../../components/admin/AdminLeaveTable";

function LeavePage() {
  return (
    <div style={{ padding: "20px" }}>
      <h2>Leave Management (Admin)</h2>

      <AdminLeaveTable />
    </div>
  );
}

export default LeavePage;