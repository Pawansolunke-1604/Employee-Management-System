import { Link } from "react-router-dom";

function EmployeeSidebar() {
  return (
   <aside className="sidebar">
     <div className="logo">
        EMS<span>Panel</span>
      </div>
    <div
      style={{
        // width: "220px",
        // height: "100vh",
        // background: "#343a40",
        // color: "white",
        // padding: "20px",
        // position: "fixed"
      }}
    >
      <h4 className="ps-2">Employee Panel</h4>

      <ul style={{ listStyle: "none", padding: 0 }}>
        <li>
          <Link to="/employee/dashboard" style={{ color: "black"}}>
            Dashboard
          </Link>
        </li>

        <li>
          <Link to="/employee/leaves" style={{ color: "black" }}>
            My Leaves
          </Link>
        </li>
      </ul>
    </div>
    </aside>
  );
}

export default EmployeeSidebar;