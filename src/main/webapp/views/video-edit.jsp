<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Chỉnh sửa Video</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
	<div class="container">
		<h2>✏️ Chỉnh sửa Video</h2>

		<form action="${pageContext.request.contextPath}/admin/video/edit" method="post">
			<input type="hidden" name="videoId" value="${video.videoId}">

			<label>Tiêu đề:</label>
			<input type="text" name="title" value="${video.title}" required><br>

			<label>Mô tả:</label>
			<textarea name="description" rows="3" required>${video.description}</textarea><br>

			<label>URL:</label>
			<input type="text" name="url" value="${video.url}" required><br><br>

			<button type="submit" class="edit">Cập nhật</button>
		</form>
	</div>
</body>
</html>
