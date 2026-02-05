<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
<title>Login - ClassConnect</title>
</head>
<body>

<h2>Login</h2>

<form action="LoginServlet" method="post">

Email: <input type="email" name="email" required><br><br>
Password: <input type="password" name="password" required><br><br>

<button type="submit">Login</button>

</form>

<br>
New user? <a href="register.jsp">Register here</a>

</body>
</html>
