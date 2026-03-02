<%@ page import="com.codegnan.javawebapp27022026.entity.Employee" %>
<%@ page import="com.codegnan.javawebapp27022026.service.EmployeeService" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Change Password</title>
</head>
<body>

<%
    Employee employee = (Employee) session.getAttribute("EMPLOYEE");

    if(employee == null){
        response.sendRedirect("signin.html");
        return;
    }

    String newPassword = request.getParameter("newpass");

    EmployeeService employeeService = EmployeeService.getInstance();

    boolean passwordChangeStatus = employeeService
            .changeEmployeeLoginPassword(employee.getId(), newPassword);

    if(passwordChangeStatus){
        session.invalidate();
%>
        <h2 style="color:green;">Password successfully updated.</h2>
        <a href="signin.html">Sign In Again</a>
<%
    } else {
%>
        <h2 style="color:red;">Error updating password.</h2>
        <a href="signin.html">Try Again</a>
<%
    }
%>

</body>
</html>