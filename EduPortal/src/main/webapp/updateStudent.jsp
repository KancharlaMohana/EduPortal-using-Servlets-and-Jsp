<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Update Student | EduConnect</title>

<style>
body {
	font-family: Arial, sans-serif;
	background: #f0f4ff;
	margin: 0;
	padding: 0;
}
.container {
	width: 460px;
	margin: 4% auto;
	background: white;
	padding: 30px;
	border-radius: 10px;
	box-shadow: 0 0 15px rgba(0,0,0,0.25);
}
h2 {
	text-align: center;
	color: #003b76;
	margin-bottom: 20px;
}
input, select {
	width: 92%;
	padding: 12px;
	margin-top: 12px;
	border-radius: 5px;
	border: 1px solid #999;
}
button {
	width: 97%;
	padding: 12px;
	background: #0078ff;
	color: white;
	border: none;
	border-radius: 5px;
	margin-top: 20px;
	cursor: pointer;
	font-size: 16px;
	font-weight: bold;
}
button:hover {
	background: #0056c1;
}
.back {
	display: inline-block;
	margin-top: 15px;
	text-decoration: none;
	color: #0078ff;
	font-weight: bold;
}
.back:hover {
	text-decoration: underline;
}
.success {
	color: green;
	text-align: center;
	margin-bottom: 10px;
	font-weight: bold;
}
.error {
	color: red;
	text-align: center;
	margin-bottom: 10px;
	font-weight: bold;
}
</style>
</head>
<body>

<div class="container">
	<h2>Update Student</h2>

	<!-- success or error message if needed -->
	<div class="success">${success}</div>
	<div class="error">${error}</div>

	<form action="updateStudent" method="get">
		<input type="hidden" name="id" value="${student.id}" />

		<input type="text" name="name" value="${student.name}" placeholder="Full Name" required>
		<input type="email" name="email" value="${student.email}" placeholder="Email" required>
		<input type="text" name="department" value="${student.department}" placeholder="Department" required>
		<input type="text" name="year" value="${student.year}" placeholder="Year" required>
		<input type="text" name="rollNo" value="${student.rollNo}" placeholder="Roll Number" required>
		<input type="text" name="mobile" value="${student.mobile}" placeholder="Mobile Number" required>
		
		<button type="submit">Update Student</button>
	</form>

	<br>
	<a href="viewAllStudents" class="back">Back</a>
</div>

</body>
</html>
