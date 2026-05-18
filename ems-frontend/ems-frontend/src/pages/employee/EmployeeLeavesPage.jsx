import { useState } from "react";
import ApplyLeaveModal from "../../components/employee/ApplyLeaveModal";
import MyLeavesTable from "../../components/employee/MyLeavesTable";

function EmployeeLeavesPage() {
  const [showModal, setShowModal] = useState(false);

  return (
    <div className="container mt-4">

      {/* 🔥 Header */}
      <div className="d-flex justify-content-between align-items-center mb-3">
        <h3>My Leaves</h3>

        <button
          className="btn btn-primary"
          onClick={() => setShowModal(true)}
        >
          ➕ Apply Leave
        </button>
      </div>

      {/* 🔥 Leaves Table */}
      <div className="card shadow-sm">
        <div className="card-body">
          <MyLeavesTable />
        </div>
      </div>

      {/* 🔥 Modal */}
      {showModal && (
        <ApplyLeaveModal onClose={() => setShowModal(false)} />
      )}
    </div>
  );
}

export default EmployeeLeavesPage;