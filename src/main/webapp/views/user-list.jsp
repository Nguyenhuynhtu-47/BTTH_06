<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Danh sách User</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
	<div class="container">
		<h2>👤 Danh sách User</h2>

		<a href="${pageContext.request.contextPath}/admin/user-add" class="add-btn">+ Thêm User</a>

		<table>
			<tr>
				<th>STT</th>
				<th>ID</th>
				<th>Username</th>
				<th>Fullname</th>
				<th>Email</th>
				<th>Role</th>
				<th>Hành động</th>
			</tr>
			<c:forEach items="${listuser}" var="u" varStatus="stt">
				<tr>
					<td>${stt.index + 1}</td>
					<td>${u.id}</td>
					<td>${u.username}</td>
					<td>${u.fullname}</td>
					<td>${u.email}</td>
					<td>
						<c:choose>
							<c:when test="${u.roleid == 1}">User</c:when>
							<c:when test="${u.roleid == 2}">Manager</c:when>
							<c:when test="${u.roleid == 3}">Admin</c:when>
						</c:choose>
					</td>
					<td class="actions">
						<a href="${pageContext.request.contextPath}/admin/user-edit?id=${u.id}" class="edit">✏️ Sửa</a>
						<a href="${pageContext.request.contextPath}/admin/user-delete?id=${u.id}" class="delete"
						   onclick="return confirm('Bạn có chắc muốn xóa user này không?');">🗑️ Xóa</a>
					</td>
				</tr>
			</c:forEach>
		</table>
	</div>
</body>
</html>
