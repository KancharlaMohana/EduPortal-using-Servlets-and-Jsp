<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<!DOCTYPE html>
<html>
<head>
<title>Marks | EduConnect</title>
<style>
body {
	font-family: Arial;
	background-image:url("https://static.vecteezy.com/system/resources/thumbnails/029/257/209/small/school-background-with-doodles-illustration-in-hand-drawn-style-rulers-triangles-school-supplies-illustration-vector.jpg");
	background-size: cover; /* stretches image to full screen */
	background-repeat : no-repeat; /* stops repetition */
	background-position : center;
}

.container {
	width: 60%;
	margin: 40px auto;
	background: #0c3316;
	padding: 25px;
	border-radius: 8px;
	box-shadow: rgba(0, 0, 0, 0.2) 0 0 10px;
}

h2 {
	text-align: center;
	margin-bottom: 20px;
	color: white;
}

table {
	width: 100%;
	border-collapse: collapse;
	font-size: 18px;
}

th, td {
	padding: 12px;
	border-bottom: 1px solid white;
	text-align: center;
	color: white;
}

th {
	color: white;
}

.back {
	display: inline-block;
	margin-top: 25px;
	padding: 12px 20px;
	background: white;
	color: black;
	border-radius: 5px;
	text-decoration: none;
}

.back:hover {
	background: #0c3316;
	color: white;
}
</style>
</head>
<body>

	<div class="container">
		<h2>Student Marks</h2>

		<c:if test="${empty marksList}">
			<h3 style="color: red; text-align: center;">No Marks Found</h3>
		</c:if>

		<c:if test="${not empty marksList}">
			<table>
				<tr>
					<th>Subject</th>
					<th>Marks</th>
				</tr>

				<c:forEach var="m" items="${marksList}">
					<tr>
						<td>${m.subject}</td>
						<td>${m.marks}</td>
					</tr>
				</c:forEach>
			</table>
		</c:if>

		<a href="studentDashboard" class="back"> Back to Dashboard</a>
	</div>

</body>
</html>
