import { Link } from "react-router-dom";
function Cards() {
  return (
    <div className="dashboard-cards">

      <div className="card-box">
        <div className="card-icon emp">👥</div>
        <div>
          <h3>5</h3>
      <Link to="/admin/employees"><a href="/admin/employees">Employees</a></Link>
        </div>
      </div>
      <div className="card-box">
        <div className="card-icon dept">🏢</div>
        <div>
          <h3>3</h3>
         <Link to= "/admin/departments"><a href="/admin/departments">Departments</a></Link>
        </div>
      </div>
       <div className="card-box">
        <div className="card-icon emp">👥</div>
        <div>
          <h3>4</h3>
        <Link to= "/admin/projects"><a href="/admin/projects">projects</a></Link>
        </div>
      </div>
       <div className="card-box">
        <div className="card-icon emp">👥</div>
        <div>
          <h3>12</h3>
          <Link to="/admin/attendance"><a href="/admin/attendance">Attendance</a> </Link>
        </div>
      </div>
      <div className="card-box">
        <div className="card-icon emp">👥</div>
        <div>
          <h3>3</h3>
          <Link to="/admin/leaves"><a href="/admin/leaves">Leave</a> </Link>
        </div>
      </div>

      

    </div>
  );
}

export default Cards;