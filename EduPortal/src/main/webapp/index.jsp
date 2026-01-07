<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>EduConnect Portal</title>
<style>
body {
	margin-top: 10%;
	padding: 0;
	font-family: Arial, sans-serif;
	background-image:url("https://img.freepik.com/premium-photo/close-up-books-table-against-black-background_1048944-3324113.jpg?semt=ais_hybrid&w=740&q=80");
	background-size: cover; /* stretches image to full screen */
	background-repeat : no-repeat; /* stops repetition */
	background-position : center;
	color: white;
}

.container {
	width: 450px;
	margin: 7% auto;
	background: rgba(255, 255, 255, 0.09);
	padding: 35px;
	border-radius: 12px;
	box-shadow: 0 0 15px rgba(0, 0, 0, 0.45);
	text-align: center;
	backdrop-filter: blur(6px);
}

h1 {
	font-size: 34px;
	margin-bottom: 20px;
	font-weight: bold;
}

select, button {
	width: 90%;
	padding: 12px;
	font-size: 15px;
	border-radius: 6px;
	border: none;
	margin-top: 20px;
}

button {
	background: #ffcb42;
	color: black;
	cursor: pointer;
	font-weight: bold;
	transition: 0.3s;
}

button:hover {
	background: #f3b311;
}

.btn-group {
	display: flex;
	justify-content: space-between;
	gap: 10px;
}

.btn-group button {
	width: 45%;
}

footer {
	margin-top: 20px;
	font-size: 13px;
	opacity: 0.8;
}
</style>
</head>

<body>
	<div class="container">
		<h1>EduConnect Portal</h1>

		<form method="get">
			<div class="btn-group">
				<button type="submit" formaction="login.jsp">Login</button>
				<button type="submit" formaction="registerSelect.jsp">Register</button>
			</div>
		</form>

		<footer>College Management System © EDUCONNECT</footer>
	</div>
</body>
</html>
