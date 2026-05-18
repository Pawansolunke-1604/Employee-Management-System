import { useEffect, useState } from "react";
import {
  getProjects,
  createProject,
  getProjectEmployees,
  assignEmployeeToProject
} from "../../services/ProjectService";

function ProjectPage() {

  const [projects, setProjects] = useState([]);
  const [employees, setEmployees] = useState([]);
  const [selectedProject, setSelectedProject] = useState(null);

  const [showModal, setShowModal] = useState(false);

  const [formData, setFormData] = useState({
    projectName: "",
    description: "",
    startDate: "",
    endDate: ""
  });

  const [employeeId, setEmployeeId] = useState("");

  // 🔥 Load Projects
  useEffect(() => {
    fetchProjects();
  }, []);

  const fetchProjects = async () => {
    try {
      const res = await getProjects();
      setProjects(res.data.data);
    } catch (err) {
      console.error(err);
    }
  };

  // 🔥 View Employees
  const handleViewEmployees = async (project) => {
    try {
      const res = await getProjectEmployees(project.id);
      setEmployees(res.data.data);
      setSelectedProject(project);
    } catch (err) {
      console.error(err);
    }
  };

  // 🔥 Add Project
  const handleSubmit = async () => {
    try {
      await createProject(formData);
      setShowModal(false);
      setFormData({
        projectName: "",
        description: "",
        startDate: "",
        endDate: ""
      });
      fetchProjects();
    } catch (err) {
      console.error(err);
    }
  };

  // 🔥 Assign Employee
  const handleAssign = async () => {
    if (!employeeId || !selectedProject) return;

    try {
      await assignEmployeeToProject(selectedProject.id, employeeId);
      alert("Employee Assigned ✅");

      // refresh employees
      handleViewEmployees(selectedProject);

      setEmployeeId("");
    } catch (err) {
      console.error(err);
    }
  };

  return (
    <div className="container mt-4">

      {/* Header */}
      <div className="d-flex justify-content-between">
        <h3>Projects</h3>
        <button className="btn btn-success" onClick={() => setShowModal(true)}>
          + Add Project
        </button>
      </div>

      {/* Table */}
      <table className="table table-bordered mt-3">
        <thead>
          <tr>
            <th>ID</th>
            <th>Project Name</th>
            <th>Status</th>
            <th>Action</th>
          </tr>
        </thead>

        <tbody>
          {projects.map((proj) => (
            <tr key={proj.id}>
              <td>{proj.id}</td>
              <td>{proj.projectName}</td>
              <td>{proj.status}</td>
              <td>
                <button
                  className="btn btn-primary btn-sm"
                  onClick={() => handleViewEmployees(proj)}
                >
                  View Employees
                </button>
              </td>
            </tr>
          ))}
        </tbody>
      </table>

      {/* Employees Section */}
      {selectedProject && (
        <div className="mt-4">
          <h4>Employees in {selectedProject.projectName}</h4>

          <table className="table table-striped">
            <thead>
              <tr>
                <th>ID</th>
                <th>Name</th>
              </tr>
            </thead>

            <tbody>
              {employees.map((emp) => (
                <tr key={emp.id}>
                  <td>{emp.id}</td>
                  <td>{emp.firstName} {emp.lastName}</td>
                </tr>
              ))}
            </tbody>
          </table>

          {/* Assign Employee */}
          <div className="d-flex mt-3">
            <input
              type="number"
              placeholder="Enter Employee ID"
              className="form-control me-2"
              value={employeeId}
              onChange={(e) => setEmployeeId(e.target.value)}
            />

            <button className="btn btn-success" onClick={handleAssign}>
              Assign
            </button>
          </div>
        </div>
      )}

      {/* Modal */}
      {showModal && (
        <div className="modal d-block">
          <div className="modal-dialog">
            <div className="modal-content">

              <div className="modal-header">
                <h5>Add Project</h5>
                <button className="btn-close" onClick={() => setShowModal(false)} />
              </div>

              <div className="modal-body">
                <input
                  type="text"
                  placeholder="Project Name"
                  className="form-control mb-2"
                  value={formData.projectName}
                  onChange={(e) =>
                    setFormData({ ...formData, projectName: e.target.value })
                  }
                />

                <input
                  type="text"
                  placeholder="Description"
                  className="form-control mb-2"
                  value={formData.description}
                  onChange={(e) =>
                    setFormData({ ...formData, description: e.target.value })
                  }
                />

                <input
                  type="date"
                  className="form-control mb-2"
                  value={formData.startDate}
                  onChange={(e) =>
                    setFormData({ ...formData, startDate: e.target.value })
                  }
                />

                <input
                  type="date"
                  className="form-control"
                  value={formData.endDate}
                  onChange={(e) =>
                    setFormData({ ...formData, endDate: e.target.value })
                  }
                />
              </div>

              <div className="modal-footer">
                <button className="btn btn-secondary" onClick={() => setShowModal(false)}>
                  Cancel
                </button>

                <button className="btn btn-primary" onClick={handleSubmit}>
                  Save
                </button>
              </div>

            </div>
          </div>
        </div>
      )}

    </div>
  );
}

export default ProjectPage;