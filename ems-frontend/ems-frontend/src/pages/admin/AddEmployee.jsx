import { useState, useEffect } from "react";
import { useNavigate } from "react-router-dom";
import { createEmployee } from "../../services/employeeService";
import { getDepartments } from "../../services/departmentService";

function AddEmployee() {
  const [showPassword, setShowPassword] = useState(false);
  const navigate = useNavigate();

  const [departments, setDepartments] = useState([]);

  const [employee, setEmployee] = useState({
    firstName: "",
    lastName: "",
    email: "",
    phone: "",
    salary: "",
    designation: "",
    joiningDate: "",
    password: "",
    departmentId: ""
  });

  // ✅ Fetch departments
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

  const handleChange = (e) => {
    setEmployee({
      ...employee,
      [e.target.name]: e.target.value
    });
  };

  const handleSubmit = async (e) => {
    e.preventDefault();

    const payload = {
      firstName: employee.firstName,
      lastName: employee.lastName,
      email: employee.email,
      phone: employee.phone,
      departmentId: Number(employee.departmentId),
      designation: employee.designation,
      salary: employee.salary ? Number(employee.salary) : null,
      joiningDate: employee.joiningDate,
      password: employee.password,
      status: "ACTIVE"
    };

    console.log("Payload:", payload);

    try {
      await createEmployee(payload);
      navigate("/employees");
    } catch (error) {
      console.error("Create failed:", error.response?.data || error.message);
    }
  };

  return (
    <div className="container mt-5">
      <div className="card shadow-lg p-4" style={{ maxWidth: "700px", margin: "auto" }}>
        
        {/* Header */}
        <div className="d-flex justify-content-between align-items-center mb-3">
          <h4 className="mb-0">Add Employee</h4>
          <button className="btn-close" onClick={() => navigate("/employees")}></button>
        </div>

        <form onSubmit={handleSubmit}>

          {/* Row 1 */}
          <div className="row">
            <div className="col-md-6 mb-3">
              <label className="form-label">First Name</label>
              <input type="text" name="firstName" className="form-control" onChange={handleChange} required />
            </div>

            <div className="col-md-6 mb-3">
              <label className="form-label">Last Name</label>
              <input type="text" name="lastName" className="form-control" onChange={handleChange} required />
            </div>
          </div>

          {/* Email */}
          <div className="mb-3">
            <label className="form-label">Email</label>
            <input type="email" name="email" className="form-control" onChange={handleChange} required />
          </div>

          {/* ✅ FIXED DEPARTMENT DROPDOWN */}
          <div className="mb-3">
            <label className="form-label">Department</label>
            <select
              name="departmentId"
              className="form-control"
              onChange={handleChange}
              required
            >
              <option value="">Select Department</option>

              {departments.map((dept) => (
                <option key={dept.id} value={dept.id}>
                  {dept.name}
                </option>
              ))}
            </select>
          </div>

          {/* Password */}
          <div className="mb-3">
            <label className="form-label">Password</label>

            <div className="input-group">
              <input
                type={showPassword ? "text" : "password"}
                name="password"
                className="form-control"
                onChange={handleChange}
                required
              />

              <span
                className="input-group-text"
                style={{ cursor: "pointer" }}
                onClick={() => setShowPassword(!showPassword)}
              >
                {showPassword ? "🙈" : "👁"}
              </span>
            </div>
          </div>

          {/* Phone */}
          <div className="mb-3">
            <label className="form-label">Phone</label>
            <input type="text" name="phone" className="form-control" onChange={handleChange} />
          </div>

          {/* Row 2 */}
          <div className="row">
            <div className="col-md-6 mb-3">
              <label className="form-label">Salary</label>
              <input type="number" name="salary" className="form-control" onChange={handleChange} />
            </div>

            <div className="col-md-6 mb-3">
              <label className="form-label">Designation</label>
              <input type="text" name="designation" className="form-control" onChange={handleChange} />
            </div>
          </div>

          {/* Joining Date */}
          <div className="mb-3">
            <label className="form-label">Joining Date</label>
            <input type="date" name="joiningDate" className="form-control" onChange={handleChange} />
          </div>

          {/* Buttons */}
          <div className="d-flex justify-content-end mt-4">
            <button
              type="button"
              className="btn btn-outline-secondary me-2"
              onClick={() => navigate("/employees")}
            >
              Cancel
            </button>

            <button type="submit" className="btn btn-primary">
              Add
            </button>
          </div>

        </form>
      </div>
    </div>
  );
}

export default AddEmployee;