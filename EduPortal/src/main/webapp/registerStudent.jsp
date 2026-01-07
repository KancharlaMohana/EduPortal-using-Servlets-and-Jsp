<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Student Registration - EduConnect</title>

<style>
body {
	font-family: Arial, sans-serif;
	background-image:
		url("https://img.freepik.com/premium-photo/close-up-books-table-against-black-background_1048944-16386428.jpg?semt=ais_hybrid&w=740&q=80");
	background-size: cover; /* stretches image to full screen */
	background-repeat: no-repeat; /* stops repetition */
	background-position: center;
	color: white;
}

.container {
	width: 500px;
	margin: 2% 6% 0% 6%;
	border-radius: 12px;
	box-shadow: 0 0 15px rgba(0, 0, 0, 0.45);
	text-align: center;
	backdrop-filter: blur(6px);
}

h1 {
	font-size: 32px;
	margin-bottom: 20px;
	font-weight: bold;
}

input, select {
	width: 90%;
	padding: 12px;
	border-radius: 6px;
	border: none;
	margin-top: 12px;
	font-size: 15px;
}

button {
	width: 90%;
	padding: 12px;
	margin-top: 20px;
	border: none;
	background: #ffcb42;
	color: black;
	cursor: pointer;
	font-weight: bold;
	border-radius: 6px;
	transition: 0.3s;
}

button:hover {
	background: #f3b311;
}

a {
	color: #ffcb42;
	font-size: 15px;
	display: block;
	margin-top: 12px;
}
</style>
</head>

<body>
	<div class="container">
		<h1>Student Registration</h1>

		<form action="registerStudent" method="get">
			<input type="text" name="name" placeholder="Enter Full Name" required>
			<input type="email" name="email" placeholder="Enter Email" required>
			<input type="password" name="password" placeholder="Enter Password"
				required> <input type="text" name="department"
				placeholder="Enter Department" required> <input type="text"
				name="year" placeholder="Enter Year" required> <input
				type="text" name="rollno" placeholder="Enter Roll No" required>
			<input type="text" name="mobile" placeholder="Enter Mobile Number"
				required>

			<button type="submit">Register</button>
		</form>

		<a href="login.jsp">Already have an account? Login</a>
	</div>
</body>
</html>
