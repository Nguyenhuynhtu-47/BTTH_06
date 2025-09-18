<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Danh sách Video</title>
<style>
body {
	font-family: "Segoe UI", Tahoma, Geneva, Verdana, sans-serif;
	background: #f0f2f5;
	margin: 0;
	padding: 0;
}
h2 {
	text-align: center;
	margin: 30px 0;
	color: #333;
}
.container {
	width: 90%;
	max-width: 1100px;
	margin: auto;
}
.add-btn {
	display: inline-block;
	margin-bottom: 15px;
	background: #28a745;
	color: white;
	padding: 10px 18px;
	border-radius: 6px;
	text-decoration: none;
	font-weight: bold;
	transition: 0.3s;
}
.add-btn:hover {
	background: #218838;
}
table {
	width: 100%;
	border-collapse: collapse;
	background: white;
	border-radius: 8px;
	overflow: hidden;
	box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
}
th, td {
	padding: 12px 15px;
	text-align: center;
}
th {
	background: #007bff;
	color: white;
	font-size: 15px;
}
tr:nth-child(even) {
	background: #f8f9fa;
}
tr:hover {
	background: #e9f5ff;
}
.actions a {
	text-decoration: none;
	padding: 6px 12px;
	border-radius: 5px;
	margin: 0 3px;
	font-size: 14px;
	color: white;
	transition: 0.3s;
}
.edit { background: #17a2b8; }
.edit:hover { background: #138496; }
.delete { background: #dc3545; }
.delete:hover { background: #c82333; }
</style>
</head>
<body>
	<div class="container">
		<h2>🎬 Danh sách Video</h2>

		<a href="${pageContext.request.contextPath}/admin/video-add" class="add-btn">+ Thêm Video</a>

		<table>
			<tr>
				<th>STT</th>
				<th>ID</th>
				<th>Tiêu đề</th>
				<th>Mô tả</th>
				<th>URL</th>
				<th>Thumbnail</th>
				<th>Hành động</th>
			</tr>
			<c:forEach items="${listvideo}" var="v" varStatus="stt">
				<tr>
					<td>${stt.index + 1}</td>
					<td>${v.videoId}</td>
					<td>${v.title}</td>
					<td>${v.description}</td>
					<td>${v.url}</td>
					<td>
						<c:if test="${not empty v.thumbnail}">
							<img src="${v.thumbnail}" alt="thumbnail" width="80">
						</c:if>
					</td>
					<td class="actions">
						<a href="${pageContext.request.contextPath}/admin/video-edit?id=${v.videoId}" class="edit">✏️ Sửa</a>
						<a href="${pageContext.request.contextPath}/admin/video-delete?id=${v.videoId}" class="delete"
						   onclick="return confirm('Bạn có chắc muốn xóa video này không?');">🗑️ Xóa</a>
					</td>
				</tr>
			</c:forEach>
		</table>
	</div>
</body>
</html>
