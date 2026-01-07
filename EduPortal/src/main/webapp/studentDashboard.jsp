<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Student Dashboard | EduConnect</title>

<style>
body {
	margin: 0;
	font-family: Arial, sans-serif;
	background-image:url("https://img.freepik.com/premium-photo/back-school-background-with-elements-left_960396-396830.jpg?semt=ais_hybrid&w=740&q=80");
	background-size: cover; /* stretches image to full screen */
	background-repeat : no-repeat; /* stops repetition */
	background-position : center;
	
}

.navbar {
	padding: 15px;
	color: #fff;
	text-align: center;
	font-size: 24px;
	font-weight: bold;
}

.logout {
	float: right;
	margin-top: -46px;
	margin-right: 20px;
	background: white;
	padding: 8px 15px;
	border-radius: 5px;
	color: black;
	text-decoration: none;
}

.logout:hover {
	background: red;
}

.container {
	margin: 1% 0% 0% 25%;
	width: 50%;
	background: rgba(0, 0, 0, 0.4);
	border-radius: 10px;
	padding: 35px;
	color: white;
}

table {
	font-size: 18px;
	width: 70%;
	margin-bottom: 35px;
}

td {
	padding: 10px;
}

.btn {
	text-decoration: none;
	display: inline-block;
	margin: 12px;
	padding: 12px 25px;
	background: #c9b142;
	color: #fff;
	border-radius: 5px;
	transition: 0.3s;
}

.btn:hover {
	background: #ab9638;
}
</style>

</head>
<body>

	<div class="navbar">Student Dashboard</div>
	<a href="logout" class="logout">Logout</a>

	<div class="container">

		<h2>
			Welcome,
			<c:out value="${student.name}" />
		</h2>

		<table>
			<tr>
				<td><b>Roll Number:</b></td>
				<td><c:out value="${student.rollNo}" /></td>
			</tr>
			<tr>
				<td><b>Department:</b></td>
				<td><c:out value="${student.department}" /></td>
			</tr>
			<tr>
				<td><b>Year:</b></td>
				<td><c:out value="${student.year}" /></td>
			</tr>
			<tr>
				<td><b>Email:</b></td>
				<td><c:out value="${student.email}" /></td>
			</tr>
			<tr>
				<td><b>Mobile:</b></td>
				<td><c:out value="${student.mobile}" /></td>
			</tr>
		</table>

		<a href="viewAttendance" class="btn">View Attendance</a> <a
			href="viewMarks" class="btn">View Marks</a>

	</div>
</body>
</html>
