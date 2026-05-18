import { Link } from "react-router-dom";

function Sidebar() {
  return (
    <aside className="sidebar">
      <div className="logo">
        EMS<span>Panel</span>
      </div>

      <div className="nav">
      <Link to="/admin/dashboard">
  <i className="fas fa-home"></i> Dashboard
</Link>

<Link to="/admin/employees">
  <i className="fas fa-users"></i> Employees
</Link>

<Link to="/admin/departments">
  <i className="fas fa-building"></i> Departments
</Link>

<Link to="/admin/attendance">
  <i className="fas fa-calendar-check"></i> Attendance
</Link>

<Link to="/admin/projects">
  <i className="fas fa-folder"></i> Projects
</Link>

<Link to="/admin/leaves">
  <i className="fas fa-calendar-minus"></i> Leaves
</Link>

        {/* Optional */}
        {/* <Link to="#">Reports</Link>
        <Link to="#">Settings</Link> */}
      </div>
    </aside>
  );
}

export default Sidebar;