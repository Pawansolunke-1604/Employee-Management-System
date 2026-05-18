import { useEffect, useState } from "react";
import { getEmployees } from "../../services/employeeService";

function EmployeeTable() {

  const [employees, setEmployees] = useState([]);

  useEffect(() => {
    getEmployees()
      .then(res => {
        console.log("DATA:", res.data);

        // ✅ Fix: ensure we always set array
        if (Array.isArray(res.data)) {
          setEmployees(res.data);
        } else if (Array.isArray(res.data.data)) {
          setEmployees(res.data.data);
        } else if (Array.isArray(res.data.employees)) {
          setEmployees(res.data.employees);
        } else {
          setEmployees([]);
        }
      })
      .catch(err => {
        console.log("ERROR:", err);
      });
  }, []);

  return (
    <div className="table-card">
      <h3>Employees</h3>

      <table>
        <thead>
          <tr >
            <th  className="fw-bold  text-primary">employeeId</th>
            <th className="fw-bold  text-primary">FirstName</th>
            <th  className="fw-bold  text-primary">LastName</th>
            <th  className="fw-bold  text-primary">Email</th>
            <th  className="fw-bold  text-primary">phone</th>
            <th  className="fw-bold  text-primary">salary</th>
            <th  className="fw-bold  text-primary">designation</th>
            <th  className="fw-bold  text-primary">JoiningDate</th>
          </tr>
        </thead>

        <tbody>
          {employees.length > 0 ? (
            employees.map(emp => (
              <tr key={emp.id}>
                <td>{emp.id}</td>
                <td>{emp.firstName}</td>
                <td>{emp.lastName}</td>
                <td>{emp.email}</td>
                <td>{emp.phone}</td>
                <td>{emp.salary}</td>
                <td>{emp.designation}</td>
                <td>{emp.joiningDate}</td>
                
              </tr>
            ))
          ) : (
            <tr>
              <td colSpan="3">No Employees Found</td>
            </tr>
          )}
        </tbody>
      </table>
    </div>
  );
}

export default EmployeeTable;