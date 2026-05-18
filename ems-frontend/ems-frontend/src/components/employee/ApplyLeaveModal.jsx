import { useState } from "react";
import { applyLeave } from "../../services/LeaveService";

function ApplyLeaveModal({ onClose }) {
  const [form, setForm] = useState({
    startDate: "",
    endDate: "",
    reason: "",
  });

  const handleChange = (e) => {
    setForm({ ...form, [e.target.name]: e.target.value });
  };

  const handleSubmit = async () => {
    try {
      await applyLeave(form);
      alert("Leave applied successfully");
      onClose();
      window.location.reload(); // simple refresh
    } catch (err) {
      console.error("Error applying leave", err);
    }
  };

  return (
    <div className="modal d-block" tabIndex="-1">
      <div className="modal-dialog">
        <div className="modal-content">

          <div className="modal-header">
            <h5 className="modal-title">Apply Leave</h5>
            <button className="btn-close" onClick={onClose}></button>
          </div>

          <div className="modal-body">
            <input
              type="date"
              name="startDate"
              className="form-control mb-2"
              onChange={handleChange}
            />

            <input
              type="date"
              name="endDate"
              className="form-control mb-2"
              onChange={handleChange}
            />

            <textarea
              name="reason"
              className="form-control"
              placeholder="Reason"
              onChange={handleChange}
            />
          </div>

          <div className="modal-footer">
            <button className="btn btn-secondary" onClick={onClose}>
              Cancel
            </button>

            <button className="btn btn-primary" onClick={handleSubmit}>
              Submit
            </button>
          </div>

        </div>
      </div>
    </div>
  );
}

export default ApplyLeaveModal;