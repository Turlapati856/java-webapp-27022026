

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

<jsp:useBean class="com.codegnan.javawebapp27022026.entity.Employee" id="EMPLOYEE" scope="session"/>

		<h2>
			<font color="green">
				Welcome <jsp:getProperty name="EMPLOYEE" property="firstName"/> <jsp:getProperty name="EMPLOYEE" property="lastName"/>
			</font>
		</h2>
		<a href="change-password-process.html">Update Password</a><br/>
		<a href="change-emailid-process.html">Update Email ID</a>
</body>
</html>
			
			

