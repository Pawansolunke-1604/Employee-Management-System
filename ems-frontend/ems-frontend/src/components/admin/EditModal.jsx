import { useState, useEffect } from "react";
import { updateEmployee } from "../../services/employeeService";

function EditModal({ employee, refresh }) {

  const [formData, setFormData] = useState(employee);

  useEffect(() => {
    setFormData(employee);
  }, [employee]);

  const handleChange = (e) => {
    setFormData({
      ...formData,
      [e.target.name]: e.target.value
    });
  };

  const handleUpdate = async () => {
    try {
      await updateEmployee(formData.id, formData);
      refresh();
    } catch (error) {
      console.error("Update failed:", error);
    }
  };

  return (
    <div className="modal fade" id="editModal" tabIndex="-1">
      <div className="modal-dialog modal-lg">
        <div className="modal-content">

          <div className="modal-header">
            <h5>Edit Employee</h5>
            <button className="btn-close" data-bs-dismiss="modal"></button>
          </div>

          <div className="modal-body">
            <div className="row">

              <div className="col-md-6 mb-3">
                <input name="firstName" value={formData.firstName} className="form-control" onChange={handleChange} />
              </div>

              <div className="col-md-6 mb-3">
                <input name="lastName" value={formData.lastName} className="form-control" onChange={handleChange} />
              </div>

              <div className="col-md-6 mb-3">
                <input name="email" value={formData.email} className="form-control" onChange={handleChange} />
              </div>

              <div className="col-md-6 mb-3">
                <input name="phone" value={formData.phone} className="form-control" onChange={handleChange} />
              </div>

              <div className="col-md-6 mb-3">
                <input name="salary" value={formData.salary} className="form-control" onChange={handleChange} />
              </div>

              <div className="col-md-6 mb-3">
                <input name="designation" value={formData.designation} className="form-control" onChange={handleChange} />
              </div>

              <div className="col-md-6 mb-3">
                <input type="date" name="joiningDate" value={formData.joiningDate} className="form-control" onChange={handleChange} />
              </div>

            </div>
          </div>

          <div className="modal-footer">
            <button className="btn btn-secondary" data-bs-dismiss="modal">
              Cancel
            </button>

            <button className="btn btn-primary" onClick={handleUpdate}>
              Update
            </button>
          </div>

        </div>
      </div>
    </div>
  );
}

export default EditModal;