<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<title>Attendance Details</title>
<style>
body {
	background-image:url("https://static.vecteezy.com/system/resources/thumbnails/029/257/209/small/school-background-with-doodles-illustration-in-hand-drawn-style-rulers-triangles-school-supplies-illustration-vector.jpg");
	background-size: cover; /* stretches image to full screen */
	background-repeat : no-repeat; /* stops repetition */
	background-position : center;
	font-family: Arial;
	margin: 0;
}

.navbar {
	padding: 2% 0% 2% 42% ;
	color: white;
	font-size: 24px;
}

.container {
	width: 80%;
	margin: 1% 0% 0% 10%;
	background: #0c3316;
	padding: 25px;
	border-radius: 8px;
	color: white;
	
}

table {
	width: 100%;
	border-collapse: collapse;
	margin-top: 20px;
}

th, td {
	border: 1px solid #ccc;
	padding: 12px;
	text-align: center;
}

th {
	background: #0c3316;
	color: white;
}

.btn {
	text-decoration: none;
	padding: 10px 25px;
	margin-top: 15px;
	display: inline-block;
	background: white;
	color: black;
	border-radius: 5px;
}
</style>
</head>
<body>

	<div class="navbar"">Attendance Report</div>

	<div class="container">
		<h2>Attendance Summary</h2>

		<table>
			<tr>
				<th>Date</th>
				<th>Status</th>
			</tr>

			<c:forEach var="att" items="${attendanceList}">
				<tr>
					<td>${att.date}</td>
					<td><c:choose>
							<c:when test="${att.status eq 'Present'}">
                            ✔ Present
                        </c:when>
							<c:otherwise>
                            ✖ Absent
                        </c:otherwise>
						</c:choose></td>
				</tr>
			</c:forEach>
		</table>

		<a href="studentDashboard" class="btn">Back to Dashboard</a>
	</div>

</body>
</html>
