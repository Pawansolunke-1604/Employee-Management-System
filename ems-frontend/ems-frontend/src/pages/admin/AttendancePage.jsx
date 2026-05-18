import { useEffect, useState } from "react";
import { markAttendance, getAllAttendance } from "../../services/attendanceService";
import { getEmployees } from "../../services/employeeService";

function AttendancePage() {

  const [attendance, setAttendance] = useState([]);
  const [employees, setEmployees] = useState([]);

  const [formData, setFormData] = useState({
    employeeId: "",
    date: "",
    status: "",
    checkIn: "",
    checkOut: ""
  });

  // 🔥 Load data
  useEffect(() => {
    fetchAttendance();
    fetchEmployees();
  }, []);

  const fetchAttendance = async () => {
    try {
      const res = await getAllAttendance();
      setAttendance(res.data.data);
    } catch (err) {
      console.error(err);
    }
  };

  const fetchEmployees = async () => {
    try {
      const res = await getEmployees();
      setEmployees(res.data.data);
    } catch (err) {
      console.error(err);
    }
  };

  const handleChange = (e) => {
    setFormData({
      ...formData,
      [e.target.name]: e.target.value
    });
  };

  const handleSubmit = async (e) => {
    e.preventDefault();

   const payload = {
  employeeId: Number(formData.employeeId),
  date: formData.date,
  status: formData.status,
  checkIn: formData.checkIn ? formData.checkIn : null,
  checkOut: formData.checkOut ? formData.checkOut : null
};

    try {
      await markAttendance(payload);
      alert("Attendance Marked ✅");

      setFormData({
        employeeId: "",
        date: "",
        status: "",
        checkIn: "",
        checkOut: ""
      });

      fetchAttendance();
    } catch (err) {
      console.error(err);
      alert("Error ❌");
    }
  };

  return (
    <div className="container mt-4">

      <h3>Attendance</h3>

      {/* FORM */}
      <form onSubmit={handleSubmit} className="card p-3 mt-3">

        <div className="row">

          {/* Employee */}
          <div className="col-md-3 mb-2">
            <select
              name="employeeId"
              className="form-control"
              value={formData.employeeId}
              onChange={handleChange}
              required
            >
              <option value="">Select Employee</option>
              {employees.map((emp) => (
                <option key={emp.id} value={emp.id}>
                  {emp.firstName} {emp.lastName}
                </option>
              ))}
            </select>
          </div>

          {/* Date */}
          <div className="col-md-2 mb-2">
            <input
              type="date"
              name="date"
              className="form-control"
              value={formData.date}
              onChange={handleChange}
              required
            />
          </div>

          {/* Status */}
          <div className="col-md-2 mb-2">
            <select
              name="status"
              className="form-control"
              value={formData.status}
              onChange={handleChange}
              required
            >
              <option value="">Status</option>
              <option value="PRESENT">Present</option>
              <option value="ABSENT">Absent</option>
            </select>
          </div>

          {/* Check In */}
          <div className="col-md-2 mb-2">
            <input
              type="time"
              name="checkIn"
              className="form-control"
              value={formData.checkIn}
              onChange={handleChange}
            />
          </div>

          {/* Check Out */}
          <div className="col-md-2 mb-2">
            <input
              type="time"
              name="checkOut"
              className="form-control"
              value={formData.checkOut}
              onChange={handleChange}
            />
          </div>

          {/* Button */}
          <div className="col-md-1 mb-2">
            <button type="submit" className="btn btn-success w-100">
              Add
            </button>
          </div>

        </div>

      </form>

      {/* TABLE */}
      <table className="table table-bordered mt-4">
        <thead>
          <tr>
            <th>ID</th>
            <th>Employee</th>
            <th>Date</th>
            <th>Status</th>
            <th>Check In</th>
            <th>Check Out</th>
          </tr>
        </thead>

        <tbody>
          {attendance.map((att) => (
            <tr key={att.id}>
              <td>{att.id}</td>
              <td>{att.employeeName || att.employeeId}</td>
              <td>{att.date}</td>
              <td>{att.status}</td>
              <td>{att.checkIn || "-"}</td>
              <td>{att.checkOut || "-"}</td>
            </tr>
          ))}
        </tbody>
      </table>

    </div>
  );
}

export default AttendancePage;