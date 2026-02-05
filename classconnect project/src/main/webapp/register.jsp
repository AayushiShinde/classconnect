<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
<title>Register - ClassConnect</title>
</head>
<body>

<h2>Student Registration</h2>

<form action="RegisterServlet" method="post">

Name: 
<input type="text" name="name" required><br><br>

Email: 
<input type="email" name="email" required><br><br>

Password: 
<input type="password" name="password" required><br><br>

PRN: 
<input type="text" name="prn" required><br><br>

<button type="submit">Register</button>

</form>

<br>
Already have an account? <a href="login.jsp">Login here</a>

</body>
</html>
