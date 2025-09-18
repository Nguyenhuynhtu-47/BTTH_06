<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Thêm Video</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
	<div class="container">
		<h2>➕ Thêm Video</h2>

		<form action="${pageContext.request.contextPath}/admin/video/insert" method="post">
			<label>Tiêu đề:</label>
			<input type="text" name="title" required><br>

			<label>Mô tả:</label>
			<textarea name="description" rows="3" required></textarea><br>

			<label>URL:</label>
			<input type="text" name="url" required><br><br>

			<button type="submit" class="add-btn">Lưu</button>
		</form>
	</div>
</body>
</html>
