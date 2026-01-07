<%@ page contentType="text/html; charset=UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>View All Faculty</title>

<style>
body {
	background-image:
		url("https://img.pikbest.com/back_our/bg/20200903/bg/1f567b0105221_397995.jpg!sw800");
	background-size: cover; /* stretches image to full screen */
	background-repeat: no-repeat; /* stops repetition */
	background-position: center;
}

table {
	width: 90%;
	margin: auto;
	border-collapse: collapse;
	font-size: 18px;
	background: rgba(227, 225, 216, 0.6)
}

th, td {
	padding: 10px;
	border: 1px solid #444;
	text-align: center;
}

h2 {
	text-align: center;
	color: white;
}

.btn {
	padding: 5px 12px;
	text-decoration: none;
	border-radius: 6px;
}

.update {
	background: #1a3ce8;
	color: black;
}

.delete {
	background: red;
	color: black;
}

.back {
	color: white;
	padding-left: 45%;
}
</style>
</head>
<body>

	<div class="container">
		<h2>All Faculty Members</h2>

		<table>
			<tr>
				<th>ID</th>
				<th>Name</th>
				<th>Email</th>
				<th>Department</th>
				<th>Subject</th>
				<th>Mobile</th>
				<th>Action</th>
			</tr>

			<c:forEach var="f" items="${facultyList}">
				<tr>
					<td>${f.id}</td>
					<td>${f.name}</td>
					<td>${f.email}</td>
					<td>${f.department}</td>
					<td>${f.subject}</td>
					<td>${f.mobile}</td>
					<td><a href="editFaculty?id=${f.id}" class="btn update">Update</a>
						<a href="deleteFaculty?id=${f.id}" class="btn delete">Delete</a></td>
				</tr>
			</c:forEach>
		</table>

		<br> <a href="adminDashboard" class="btn back"> Back to Dashboard</a>
	</div>

</body>
</html>
