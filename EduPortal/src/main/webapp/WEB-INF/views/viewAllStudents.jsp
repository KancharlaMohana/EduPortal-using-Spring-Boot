<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<title>All Students | Admin Dashboard</title>
<style>
body {
	background-image:
		url("https://png.pngtree.com/thumb_back/fh260/background/20220217/pngtree-blackboard-background-design-of-college-entrance-examination-book-stack-image_949244.jpg");
	background-size: cover;
	background-repeat: no-repeat;
	background-position: center;
	min-height: 100vh; /* ⭐ THIS LINE FIXES IT */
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
	<h2>All Students</h2>
	<table>
		<tr>
			<th>ID</th>
			<th>Name</th>
			<th>Email</th>
			<th>Roll No</th>
			<th>Dept</th>
			<th>Year</th>
			<th>Mobile</th>
			<th>Actions</th>
		</tr>

		<c:forEach var="s" items="${students}">
			<tr>
				<td>${s.id}</td>
				<td>${s.name}</td>
				<td>${s.email}</td>
				<td>${s.rollno}</td>
				<td>${s.department}</td>
				<td>${s.year}</td>
				<td>${s.mobile}</td>
				<td><a href="editStudent?id=${s.id}" class="btn update">Update</a>
					<a class="btn delete" href="deleteStudent?id=${s.id}">Delete</a></td>
			</tr>
		</c:forEach>
	</table>

	<br>
	<a href="${pageContext.request.contextPath}/adminDashboard" class="back"> Back to Dashboard</a>
</body>
</html>
