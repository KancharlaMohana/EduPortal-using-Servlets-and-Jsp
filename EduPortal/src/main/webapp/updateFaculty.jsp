<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Update Faculty | EduConnect</title>

<style>
body {
	font-family: Arial, sans-serif;
	background-image:url("https://media.istockphoto.com/id/2166497067/video/back-to-school-abstract-blackboard-blue-board-with-hand-drawn-chalk-school-supplies-frame.jpg?s=640x640&k=20&c=_q-cGe0OJOiz9ntFgg5OmjXgvVph2OmfxOKr_F6I-7E=");
	margin: 2% 0% 0% 29%;
	padding: 0;
}
.container {
	width: 460px;
	background: rgba(0,0,0,0.25);
	padding: 30px;
	border-radius: 10px;
}
h2 {
	text-align: center;
	color: white;
	margin-bottom: 20px;
}
input, select,placeholder {
	width: 92%;
	padding: 12px;
	margin-top: 12px;
	border-radius: 5px;
	border: 1px solid #999;
}
button {
	width: 97%;
	padding: 12px;
	border: none;
	background: #20354f;
	border-radius: 5px;
	margin-top: 20px;
	cursor: pointer;
	font-size: 16px;
	font-weight: bold;
	color: white;
}
button:hover {
	background: #232863;
}
.back {
	display: inline-block;
	margin-top: 15px;
	text-decoration: none;
	color: white;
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
	<h2>Update Faculty</h2>

	<!-- success or error message if needed -->
	<div class="success">${success}</div>
	<div class="error">${error}</div>

	<form action="updateFaculty" method="get">
		<input type="hidden" name="id" value="${student.id}" />

		<input type="text" name="name" value="${student.name}" placeholder="Full Name" required>
		<input type="email" name="email" value="${student.email}" placeholder="Email" required>
		<input type="text" name="department" value="${student.department}" placeholder="Department" required>
		<input type="text" name="subject" value="${student.subject}" placeholder="Year" required>
		<input type="text" name="mobile" value="${student.mobile}" placeholder="Mobile Number" required>
		
		<button type="submit">Update Faculty</button>
	</form>

	<br>
	<a href="viewAllFaculty" class="back">Back</a>
</div>

</body>
</html>
