<%@ page language="java" %>
<html>
<head>
    <title>Login</title>
</head>
<body>



<h2>Login Page</h2>

<form action="login" method="post">
    Username: <input type="text" name="username" id="userName" /><br/><br/>
    Password: <input type="password" name="password" /><br/><br/>
    <input type="submit" value="Login" />
</form>

<!-- EL expression -->
<p style="color:red">${error}</p>

</body>
</html>

