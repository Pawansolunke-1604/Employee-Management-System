import { Outlet } from "react-router-dom";
import EmployeeSidebar from "./EmployeeSidebar";

function EmployeeLayout() {
  return (
    <div style={{ display: "flex" }}>
      
      {/* Sidebar */}
      <EmployeeSidebar />

      {/* Main Content */}
      <div style={{ marginLeft: "220px", width: "100%", padding: "20px" }}>
        <Outlet />
      </div>

    </div>
  );
}

export default EmployeeLayout;