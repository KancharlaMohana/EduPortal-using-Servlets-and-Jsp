<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<title>Login | EduConnect</title>
<style>
body {
	font-family: Arial;
	background: #1c1e4d;
	color: white;
	text-align: center;
	background-image: url("https://wallpapercave.com/wp/wp3474508.jpg");
	background-size: cover; /* stretches image to full screen */
	background-repeat : no-repeat; /* stops repetition */
	background-position : center;
}

.container {
	width: 430px;
	margin: 5% auto;
	background: rgba(255, 255, 255, 0.09);
	padding: 35px;
	border-radius: 12px;
}

input, select, button {
	width: 90%;
	padding: 12px;
	margin-top: 15px;
	border: none;
	border-radius: 5px;
}

button {
	background: #ffcb42;
	font-weight: bold;
	cursor: pointer;
}

button:hover {
	background: #e0b339;
}

.error {
	color: yellow;
	margin-top: 10px;
	font-weight: bold;
}

a {
	color: #ffcb42;
	text-decoration: none;
}
</style>
</head>
<body>

	<div class="container">
		<h1>EduConnect Login</h1>

		<form method="get" action="login">
			<select name="role" required>
				<option value="">-- Select Role --</option>
				<option value="student">Student</option>
				<option value="faculty">Faculty</option>
				<option value="admin">Admin</option>
			</select> <input type="email" name="email" placeholder="Enter Email" required>
			<input type="password" name="password" placeholder="Enter Password"
				required>
			<button type="submit">Login</button>
		</form>

		<c:if test="${not empty message}">
			<div class="error">${message}</div>
		</c:if>

		<br> <a href="registerSelect.jsp">New User? Register</a>
	</div>

</body>
</html>
