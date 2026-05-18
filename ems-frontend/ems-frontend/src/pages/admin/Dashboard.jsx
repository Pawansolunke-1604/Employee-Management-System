import Cards from "../../components/admin/Cards";
import EmployeeTable from "../../components/admin/EmployeeTable";
import "../../styles/dashboard.css";

function Dashboard() {
  return (
    <div>
      <h2>Welcome back, Admin 👋</h2>

      <div className="mt-4">
        <Cards />
      </div>

      <div className="mt-4">
        <EmployeeTable />
      </div>
    </div>
  );
}

export default Dashboard;