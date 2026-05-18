import { Outlet } from "react-router-dom";
import Sidebar from "./Sidebar";
import Topbar from "./Topbar";

function Layout() {
  return (
    <div>

      <Sidebar />

      <div
        style={{
          marginLeft: "250px",
          width: "calc(100% - 250px)"
        }}
      >
        <Topbar />

        <div className="p-4">
          <Outlet />
        </div>
      </div>

    </div>
  );
}

export default Layout;