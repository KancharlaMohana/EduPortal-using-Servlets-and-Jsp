<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Select Registration Type - EduConnect</title>
<style>
    body {
        margin: 0;
        padding: 0;
        font-family: Arial, sans-serif;
        background-image:url("https://s3.us-west-2.amazonaws.com/images.unsplash.com/small/unsplash-premium-photos-production/premium_photo-1682125773446-259ce64f9dd7");
        background-size: cover;      /* stretches image to full screen */
   		background-repeat: no-repeat; /* stops repetition */
   		background-position: center; 
        color: Black;
    }
    .container {
        width: 480px;
        margin: 7% auto;
        background: rgba(255, 255, 255, 0.3);
        padding: 35px;
        border-radius: 12px;
        box-shadow: 0 0 15px rgba(0, 0, 0, 0.45);
        text-align: center;
        backdrop-filter: blur(6px);
    }
    h1 {
        font-size: 30px;
        margin-bottom: 25px;
        font-weight: bold;
    }
    button {
        width: 90%;
        padding: 12px;
        font-size: 17px;
        border: none;
        border-radius: 6px;
        margin-top: 18px;
        cursor: pointer;
        background: #ffcb42;
        color: black;
        font-weight: bold;
        transition: 0.3s;
    }
    button:hover {
        background: #f3b311;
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
        <h1>Select Registration Type</h1>

        <form method="get">
            <button formaction="registerStudent.jsp">Register as Student</button>
            <button formaction="registerFaculty.jsp">Register as Faculty</button>
            <button formaction="registerAdmin.jsp">Register as Admin</button>
        </form>

        <footer>College Management System © EDUCONNECT</footer>
    </div>
</body>
</html>
