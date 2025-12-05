<%@ page language="java" contentType="text/html; charset=ISO-8859-1" %>
<!DOCTYPE html>
<html>
<head>
    <title>Register</title>
</head>
<body>

<h2>User Registration</h2>

<form action="RegisterServlet" method="post">
    Name: <input type="text" name="name" required><br><br>
    Email: <input type="email" name="email" required><br><br>
    Password: <input type="password" name="password" required><br><br>
    
    Role:
    <select name="role">
        <option value="HR">HR</option>
        <option value="CANDIDATE">CANDIDATE</option>
    </select>
    <br><br>

    <input type="submit" value="Register">
</form>
</body>
</html>
