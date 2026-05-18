import { BrowserRouter as Router, Routes, Route, Navigate } from "react-router-dom";
import { useState, useEffect } from "react";

// Pages
import Login from "./pages/Login";

// Admin
import Dashboard from "./pages/admin/Dashboard";
import EmployeePage from "./pages/admin/EmployeePage";
import AddEmployee from "./pages/admin/AddEmployee";
import DepartmentPage from "./pages/admin/DepartmentPage";
import ProjectPage from "./pages/admin/ProjectPage";
import AttendancePage from "./pages/admin/AttendancePage";
import LeavePage from "./pages/admin/LeavePage";
import AdminLayout from "./components/admin/Layout";

// Employee
import EmployeeDashboard from "./pages/employee/EmployeeDashboard";
import EmployeeLeavesPage from "./pages/employee/EmployeeLeavesPage";
import EmployeeLayout from "./components/employee/EmployeeLayout";

// Protected Route
import ProtectedRoute from "./components/ProtectedRoute";

function App() {

  const [role, setRole] = useState(null);

  useEffect(() => {
    setRole(localStorage.getItem("role"));
  }, []);

  return (
    <Router>
      <Routes>

        {/* Public */}
        <Route path="/" element={<Navigate to="/login" />} />
        <Route path="/login" element={<Login />} />

        {/* Dashboard redirect */}
        <Route
          path="/dashboard"
          element={
            role === "ROLE_ADMIN"
              ? <Navigate to="/admin/dashboard" />
              : role === "ROLE_EMPLOYEE"
              ? <Navigate to="/employee/dashboard" />
              : <Navigate to="/login" />
          }
        />

        {/* ================= ADMIN ROUTES ================= */}
        <Route
          path="/admin"
          element={
            <ProtectedRoute roleRequired="ROLE_ADMIN">
              <AdminLayout />
            </ProtectedRoute>
          }
        >
          <Route path="dashboard" element={<Dashboard />} />
          <Route path="employees" element={<EmployeePage />} />
          <Route path="add-employee" element={<AddEmployee />} />
          <Route path="departments" element={<DepartmentPage />} />
          <Route path="projects" element={<ProjectPage />} />
          <Route path="attendance" element={<AttendancePage />} />
          <Route path="leaves" element={<LeavePage />} />
        </Route>

        {/* ================= EMPLOYEE ROUTES ================= */}
        <Route
          path="/employee"
          element={
            <ProtectedRoute roleRequired="ROLE_EMPLOYEE">
              <EmployeeLayout />
            </ProtectedRoute>
          }
        >
          <Route path="dashboard" element={<EmployeeDashboard />} />
          <Route path="leaves" element={<EmployeeLeavesPage />} />
        </Route>

        {/* Fallback */}
        <Route path="*" element={<Navigate to="/login" />} />

      </Routes>
    </Router>
  );
}

export default App;