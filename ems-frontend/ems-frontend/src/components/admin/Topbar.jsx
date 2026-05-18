import { useNavigate } from "react-router-dom";

function Topbar() {

  const navigate = useNavigate();

  const handleLogout = () => {
    localStorage.removeItem("token");
    localStorage.removeItem("role"); // 🔥 important

    navigate("/login");// ✅ clean redirect
  };

  return (
    <div className="topbar">
      <div className="topbar-title">Dashboard</div>

      <div className="topbar-right">
        <span>{new Date().toLocaleTimeString()}</span>

        <button
          className="btn btn-primary ms-2"
          onClick={handleLogout}
        >
          Logout
        </button>
      </div>
    </div>
  );
}

export default Topbar;