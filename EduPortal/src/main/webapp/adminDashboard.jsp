<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<title>Admin Dashboard | EduConnect</title>
<style>
body {
	font-family: Arial;
	background-image:url("https://img.freepik.com/premium-photo/back-school-background-with-elements-left_960396-396830.jpg?semt=ais_hybrid&w=740&q=80");
	background-size: cover; /* stretches image to full screen */
	background-repeat : no-repeat; /* stops repetition */
	background-position : center;
	margin: 0;
}

.navbar {
	padding: 15px;
	color: white;
	text-align: center;
	font-size: 24px;
	font-weight: bold;
}

.logout {
	float: right;
	margin-top: -45px;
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
	width: 70%;
	margin: 40px auto;
	background: rgba(0, 0, 0, 0.4);
	padding: 35px;
	border-radius: 10px;
	color: white;
}

.btn {
	display: block;
	width: 60%;
	margin: 12px auto;
	background: #c9b142;
	text-align: center;
	padding: 14px;
	color: white;
	text-decoration: none;
	border-radius: 5px;
	font-size: 17px;
}

.btn:hover {
	background: #ab9638;
}
</style>
</head>
<body>

	<div class="navbar">Admin Dashboard</div>
	<a href="logout" class="logout">Logout</a>

	<div class="container">
		<h2>
			Welcome Admin,
			<c:out value="${admin.name}" />
		</h2>

		<a href="registerStudent.jsp" class="btn">Add New Student</a> <a
			href="registerFaculty.jsp" class="btn">Add New Faculty</a> <a
			href="viewAllStudents" class="btn">View All Students</a> <a
			href="viewAllFaculty" class="btn">View All Faculty</a>
	</div>
</body>
</html>
