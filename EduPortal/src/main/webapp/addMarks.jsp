<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<title>Add Marks | EduConnect</title>
<style>
body {
	background-image:
		url("https://static.vecteezy.com/system/resources/thumbnails/029/257/209/small/school-background-with-doodles-illustration-in-hand-drawn-style-rulers-triangles-school-supplies-illustration-vector.jpg");
	background-size: cover; /* stretches image to full screen */
	background-repeat: no-repeat; /* stops repetition */
	background-position: center;
	font-family: Arial;
	color: white;
}

.box {
	width: 450px;
	margin: 6% auto;
	background: rgba(255, 255, 255, 0.1);
	padding: 30px;
	border-radius: 12px;
}

input, button {
	width: 92%;
	padding: 12px;
	margin-top: 15px;
	border: none;
	border-radius: 5px;
}

button {
	background: #084d19;
	cursor: pointer;
	font-weight: bold;
	color: white;
}

button:hover {
	background: #12301a;
	color: white;
}
</style>
</head>
<body>

	<div class="box">
		<h2>Add Marks</h2>

		<form action="addMarks" method="get">

			<input type="number" name="studentId" placeholder="Enter Student ID"
				required> <input type="text" name="subject"
				placeholder="Enter Subject" required> <input type="number"
				name="marks" placeholder="Enter Marks" required>

			<button type="submit">Add Marks</button>
		</form>
	</div>

</body>
</html>
