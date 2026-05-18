import { useEffect, useState } from "react";
import {
  getDepartments,
  getDepartmentEmployees,
  addDepartment,
} from "../../services/departmentService";

function DepartmentPage() {
  const [departments, setDepartments] = useState([]);
  const [employees, setEmployees] = useState([]);
  const [selectedDept, setSelectedDept] = useState(null);

  const [showModal, setShowModal] = useState(false);
  const [formData, setFormData] = useState({
    name: "",
    description: "",
  });

  useEffect(() => {
    fetchDepartments();
  }, []);

  const fetchDepartments = async () => {
    try {
      const res = await getDepartments();
      setDepartments(res.data.data);
    } catch (err) {
      console.error(err);
    }
  };

  const handleViewEmployees = async (dept) => {
    try {
      const res = await getDepartmentEmployees(dept.id);
      setEmployees(res.data.data);
      setSelectedDept(dept);
    } catch (err) {
      console.error(err);
    }
  };

  const handleChange = (e) => {
    setFormData({
      ...formData,
      [e.target.name]: e.target.value,
    });
  };

const handleSubmit = async () => {
    console.log("FORM DATA:", formData);
  if (!formData.name.trim()) {
    alert("Department name is required");
    return;
  }

  try {
    await addDepartment(formData);

    alert("Department Added ✅");

    setShowModal(false);
    setFormData({ name: "", description: "" });
    fetchDepartments();

  } catch (err) {
    console.error(err);
    alert(err.response?.data?.message || "Error ❌");
  }
};

  return (
    <div className="container mt-4">

      {/* Header */}
      <div className="d-flex justify-content-between align-items-center">
        <h3>Departments</h3>

        <button
          className="btn btn-success"
          onClick={() => setShowModal(true)}
        >
          + Add Department
        </button>
      </div>

      {/* Department Table */}
      <table className="table table-bordered mt-3">
        <thead>
          <tr>
            <th>ID</th>
            <th>Name</th>
            <th>Description</th>
            <th>Action</th>
          </tr>
        </thead>

        <tbody>
          {departments.map((dept) => (
            <tr key={dept.id}>
              <td>{dept.id}</td>
              <td>{dept.name}</td>
              <td>{dept.description}</td>
              <td>
                <button
                  className="btn btn-primary btn-sm"
                  onClick={() => handleViewEmployees(dept)}
                >
                  View Employees
                </button>
              </td>
            </tr>
          ))}
        </tbody>
      </table>

      {/* Employees Section */}
      {selectedDept && (
        <div className="mt-4">
          <h4>Employees in {selectedDept.name}</h4>

          <table className="table table-striped mt-2">
            <thead>
              <tr>
                <th>ID</th>
                <th>Name</th>
                <th>Designation</th>
              </tr>
            </thead>

            <tbody>
              {employees.map((emp) => (
                <tr key={emp.id}>
                  <td>{emp.id}</td>
                  <td>
                    {emp.firstName} {emp.lastName}
                  </td>
                  <td>{emp.designation || "-"}</td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      )}

      {/* Modal */}
      {showModal && (
        <div className="modal d-block" tabIndex="-1">
          <div className="modal-dialog">
            <div className="modal-content">

              <div className="modal-header">
                <h5 className="modal-title">Add Department</h5>
                <button
                  className="btn-close"
                  onClick={() => setShowModal(false)}
                ></button>
              </div>

              <div className="modal-body">
                <input
                  type="text"
                  name="name"
                  placeholder="Department Name"
                  className="form-control mb-2"
                  value={formData.name}
                  onChange={handleChange}
                />

                <input
                  type="text"
                  name="description"
                  placeholder="Description"
                  className="form-control"
                  value={formData.description}
                  onChange={handleChange}
                />
              </div>

              <div className="modal-footer">
                <button
                  className="btn btn-secondary"
                  onClick={() => setShowModal(false)}
                >
                  Cancel
                </button>

                <button
                  className="btn btn-primary"
                  onClick={handleSubmit}
                >
                  Save
                </button>
              </div>

            </div>
          </div>
        </div>
      )}

    </div>
  );
}

export default DepartmentPage;