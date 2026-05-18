import { useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";
import { getEmployees, deleteEmployee, updateEmployee } from "../../services/employeeService";

function EmployeePage() {

  const [employees, setEmployees] = useState([]);
  const [showModal, setShowModal] = useState(false);
  const [selectedEmployee, setSelectedEmployee] = useState(null);

  const navigate = useNavigate();

  useEffect(() => {
    fetchEmployees();
  }, []);

  const fetchEmployees = async () => {
    try {
      const res = await getEmployees();

      const data =
        res.data.content ||
        res.data.data ||
        res.data ||
        [];

      setEmployees(data);
    } catch (error) {
      console.error("Error fetching employees:", error);
      setEmployees([]);
    }
  };

  const handleDelete = async (id) => {
    await deleteEmployee(id);
    fetchEmployees();
  };

  // 🔥 OPEN MODAL
  const handleEdit = (emp) => {
    setSelectedEmployee(emp);
    setShowModal(true);
  };

  // 🔥 HANDLE INPUT CHANGE
  const handleModalChange = (e) => {
    setSelectedEmployee({
      ...selectedEmployee,
      [e.target.name]: e.target.value
    });
  };

  // 🔥 UPDATE EMPLOYEE
  const handleUpdate = async (e) => {
    e.preventDefault();

    const payload = {
      ...selectedEmployee,
      salary: selectedEmployee.salary
        ? Number(selectedEmployee.salary)
        : null
    };

    try {
      await updateEmployee(selectedEmployee.id, payload);
      setShowModal(false);
      fetchEmployees(); // refresh table
    } catch (error) {
      console.error("Update failed:", error);
    }
  };

  return (
    <div className="container mt-4 ">

      <h4 className="mb-4">Employees</h4>

      <button
        className="btn btn-primary mb-3"
        onClick={() => navigate("/admin//add-employee")}
      >
        Add Employee
      </button>

      <table className="table table-bordered table-hover">
        <thead>
          <tr>
            <th>ID</th>
            <th>Name</th>
            <th>Email</th>
            <th>Phone</th>
            <th>Salary</th>
            <th>Designation</th>
            <th>Joining Date</th>
            <th>Actions</th>
          </tr>
        </thead>

        <tbody>
          {employees.length > 0 ? (
            employees.map((emp) => (
              <tr key={emp.id}>
                <td>{emp.id}</td>
                <td>{emp.firstName} {emp.lastName}</td>
                <td>{emp.email}</td>
                <td>{emp.phone}</td>
                <td>₹ {emp.salary}</td>
                <td>{emp.designation}</td>
                <td>{emp.joiningDate}</td>

                <td>
                  <button
                    className="btn btn-sm btn-warning me-2"
                    onClick={() => handleEdit(emp)}
                  >
                    Edit
                  </button>

                  <button
                    className="btn btn-sm btn-danger"
                    onClick={() => handleDelete(emp.id)}
                  >
                    Delete
                  </button>
                </td>
              </tr>
            ))
          ) : (
            <tr>
              <td colSpan="8" className="text-center">
                No Employees Found
              </td>
            </tr>
          )}
        </tbody>
      </table>

      {/* 🔥 EDIT MODAL */}
      {showModal && selectedEmployee && (
        <>
          <div className="modal fade show d-block">
            <div className="modal-dialog modal-lg">
              <div className="modal-content">

                <div className="modal-header">
                  <h5 className="modal-title">Edit Employee</h5>
                  <button
                    className="btn-close"
                    onClick={() => setShowModal(false)}
                  ></button>
                </div>

                <div className="modal-body">
                  <form onSubmit={handleUpdate}>

                    <div className="row">
                      <div className="col-md-6 mb-3">
                        <label>First Name</label>
                        <input
                          type="text"
                          name="firstName"
                          className="form-control"
                          value={selectedEmployee.firstName || ""}
                          onChange={handleModalChange}
                        />
                      </div>

                      <div className="col-md-6 mb-3">
                        <label>Last Name</label>
                        <input
                          type="text"
                          name="lastName"
                          className="form-control"
                          value={selectedEmployee.lastName || ""}
                          onChange={handleModalChange}
                        />
                      </div>
                    </div>

                    <div className="mb-3">
                      <label>Email</label>
                      <input
                        type="email"
                        name="email"
                        className="form-control"
                        value={selectedEmployee.email || ""}
                        onChange={handleModalChange}
                      />
                    </div>

                    <div className="mb-3">
                      <label>Phone</label>
                      <input
                        type="text"
                        name="phone"
                        className="form-control"
                        value={selectedEmployee.phone || ""}
                        onChange={handleModalChange}
                      />
                    </div>

                    <div className="row">
                      <div className="col-md-6 mb-3">
                        <label>Salary</label>
                        <input
                          type="number"
                          name="salary"
                          className="form-control"
                          value={selectedEmployee.salary || ""}
                          onChange={handleModalChange}
                        />
                      </div>

                      <div className="col-md-6 mb-3">
                        <label>Designation</label>
                        <input
                          type="text"
                          name="designation"
                          className="form-control"
                          value={selectedEmployee.designation || ""}
                          onChange={handleModalChange}
                        />
                      </div>
                    </div>

                    <div className="mb-3">
                      <label>Joining Date</label>
                      <input
                        type="date"
                        name="joiningDate"
                        className="form-control"
                        value={selectedEmployee.joiningDate || ""}
                        onChange={handleModalChange}
                      />
                    </div>

                    <div className="modal-footer">
                      <button
                        type="button"
                        className="btn btn-secondary"
                        onClick={() => setShowModal(false)}
                      >
                        Cancel
                      </button>

                      <button type="submit" className="btn btn-primary">
                        Update
                      </button>
                    </div>

                  </form>
                </div>

              </div>
            </div>
          </div>

          <div className="modal-backdrop fade show"></div>
        </>
      )}

    </div>
  );
}

export default EmployeePage;