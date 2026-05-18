import { Navigate } from "react-router-dom";

const ProtectedRoute =({children,roleReqried}) =>{
    const token =localStorage.getItem("token");
    const role =localStorage.getItem("role");

    //not logged in 
    if(!token){
        return <Navigate to="/login"/>
    }

    //wrong role
    if(roleReqried && role !==roleReqried){
        return <Navigate to="/login"/>
    }

    //allowed
    return children;
};
export default ProtectedRoute;