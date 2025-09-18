<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Thêm User</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
	<div class="container">
		<h2>➕ Thêm User</h2>

		<form action="${pageContext.request.contextPath}/admin/user/insert" method="post">
			<label>Username:</label>
			<input type="text" name="username" required><br>

			<label>Fullname:</label>
			<input type="text" name="fullname" required><br>

			<label>Email:</label>
			<input type="email" name="email" required><br>

			<label>Password:</label>
			<input type="password" name="password" required><br>

			<label>Role:</label>
			<select name="roleid">
				<option value="1">User</option>
				<option value="2">Manager</option>
				<option value="3">Admin</option>
			</select><br><br>

			<button type="submit" class="add-btn">Lưu</button>
		</form>
	</div>
</
