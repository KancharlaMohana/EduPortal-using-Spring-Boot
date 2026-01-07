<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Update Faculty | EduConnect</title>

<style>
body {
    font-family: Arial, sans-serif;
    background-image:
        url("https://media.istockphoto.com/id/2166497067/video/back-to-school-abstract-blackboard-blue-board-with-hand-drawn-chalk-school-supplies-frame.jpg?s=640x640&k=20&c=_q-cGe0OJOiz9ntFgg5OmjXgvVph2OmfxOKr_F6I-7E=");
    margin: 2% 0% 0% 29%;
    padding: 0;
}

.container {
    width: 460px;
    background: rgba(0, 0, 0, 0.25);
    padding: 30px;
    border-radius: 10px;
}

h2 {
    text-align: center;
    color: white;
    margin-bottom: 20px;
}

input, select {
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

    <div class="success">${success}</div>
    <div class="error">${error}</div>

    <form action="updateFaculty" method="post">

        <input type="hidden" name="id" value="${faculty.id}" />

        <input type="text" name="name"
               value="${faculty.name}"
               placeholder="Faculty Name" required />

        <input type="email" name="email"
               value="${faculty.email}"
               placeholder="Email" required />

        <input type="text" name="department"
               value="${faculty.department}"
               placeholder="Department" required />

        <input type="text" name="subject"
               value="${faculty.subject}"
               placeholder="Subject" required />

        <input type="text" name="mobile"
               value="${faculty.mobile}"
               placeholder="Mobile Number" required />

        <button type="submit">Update Faculty</button>
    </form>

    <br>
    <a href="${pageContext.request.contextPath}/viewAllFac" class="back">Back</a>
</div>

</body>
</html>
