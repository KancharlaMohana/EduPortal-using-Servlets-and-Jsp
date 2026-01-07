<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<title>Add Attendance</title>
<style>
body {
	font-family: Arial;
	background-image:
		url("https://static.vecteezy.com/system/resources/thumbnails/029/257/209/small/school-background-with-doodles-illustration-in-hand-drawn-style-rulers-triangles-school-supplies-illustration-vector.jpg");
	background-size: cover; /* stretches image to full screen */
	background-repeat: no-repeat; /* stops repetition */
	background-position: center;
}

.container {
	width: 450px;
	margin: 90px auto 0px auto;
	padding: 25px;
	border-radius: 8px;
	box-shadow: 0 0 12px rgba(0, 0, 0, 0.6);
}

label {

	color:white;
}

input, select, button {
	width: 90%;
	padding: 12px;
	margin-top: 12px;
	border: 1px solid #999;
	border-radius: 5px;
}

button {
	background: #174f26;
	color: white;
	cursor: pointer;
}

button:hover {
	background: #12401e;
}
</style>
</head>
<body>

	<div class="container">
		<h2 style="color: white;">Add Attendance</h2>

		<form action="addAttendance" method="get">

			<label><b>Student ID</b></label> <input type="number"
				name="studentId" placeholder="Enter Student ID" required> <label><b>Date</b></label>
			<input type="date" name="date" required> <label><b>Status</b></label>
			<select name="status" required>
				<option value="">--Select--</option>
				<option value="Present">Present</option>
				<option value="Absent">Absent</option>
			</select>

			<button type="submit">Submit Attendance</button>
		</form>
	</div>

</body>
</html>
