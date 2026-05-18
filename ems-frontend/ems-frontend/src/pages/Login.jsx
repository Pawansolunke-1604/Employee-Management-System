import { useState } from "react";
import { useNavigate } from "react-router-dom";
import loginImage from "../assets/ems_project_2.jpg";
import bgImage from "../assets/ems_project_1.jpg";
import "../styles/Login.css";
import { loginUser } from "../services/authService";

function Login() {
  const navigate = useNavigate();

  const [email, setUsername] = useState("");
  const [password, setPassword] = useState("");

  const handleSubmit = async (e) => {
  e.preventDefault();

  try {
   const response = await loginUser({
  email,
  password,
});

console.log("Login response:", response.data);

const token = response.data.token;
const role = response.data.role;

console.log("TOKEN:", token);
console.log("ROLE:", role);

if (!role) {
  alert("Role not received from backend");
  return;
}

localStorage.setItem("token", token);
localStorage.setItem("role", role);

navigate("/dashboard");


  } catch (error) {
    console.error("Login failed", error);
    alert("Invalid credentials");
  }
};

  return (
    <div
      className="login-container"
      style={{ backgroundImage: `url(${bgImage})` }}
    >
      <div className="card shadow-lg login-card" style={{ width: "800px" }}>
        <div className="row g-0">

          <div className="col-md-6 login-image d-flex align-items-center justify-content-center bg-light">
            <img src={loginImage} alt="login" style={{ width: "80%" }} />
          </div>

          <div className="col-md-6 p-4 login-form">
            <h3 className="text-center mb-4">EMS Login</h3>

            <form onSubmit={handleSubmit}>

              <div className="mb-3">
                <label className="form-label">Email</label>
                <input
                  type="text"
                  className="form-control"
                  placeholder="Enter email"
                  value={email}
                  onChange={(e) => setUsername(e.target.value)}
                />
              </div>

              <div className="mb-4">
                <label className="form-label">Password</label>
                <input
                  type="password"
                  className="form-control"
                  placeholder="Enter password"
                  value={password}
                  onChange={(e) => setPassword(e.target.value)}
                />
              </div>

              <div className="d-grid">
                <button type="submit" className="btn btn-primary">
                  Login
                </button>
              </div>

            </form>
          </div>

        </div>
      </div>
    </div>
  );
}

export default Login;