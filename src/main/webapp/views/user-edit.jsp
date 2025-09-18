<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Chỉnh sửa User</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
	<div class="container">
		<h2>✏️ Chỉnh sửa User</h2>

		<form action="${pageContext.request.contextPath}/admin/user/edit" method="post">
			<input type="hidden" name="id" value="${user.id}">

			<label>Username:</label>
			<input type="text" name="username" value="${user.username}" required><br>

			<label>Fullname:</label>
			<input type="text" name="fullname" value="${user.fullname}" required><br>

			<label>Email:</label>
			<input type="email" name="email" value="${user.email}" required><br>

			<label>Password:</label>
			<input type="password" name="password" value="${user.password}" required><br>
