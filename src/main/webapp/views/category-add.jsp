<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Thêm Category</title>
<style>
body {
	font-family: "Segoe UI", Tahoma, sans-serif;
	background: #f0f2f5;
	margin: 0;
	padding: 0;
}

.form-container {
	width: 420px;
	margin: 60px auto;
	padding: 25px;
	background: #fff;
	border-radius: 12px;
	box-shadow: 0 6px 18px rgba(0, 0, 0, 0.1);
	animation: fadeIn 0.4s ease;
}

h2 {
	text-align: center;
	margin-bottom: 20px;
	color: #333;
}

label {
	display: block;
	margin-bottom: 8px;
	font-weight: 600;
	color: #444;
}

input[type="text"] {
	width: 100%;
	padding: 10px 12px;
	margin-bottom: 18px;
	border: 1px solid #ccc;
	border-radius: 6px;
	font-size: 15px;
	transition: 0.3s;
}

input[type="text"]:focus {
	border-color: #007bff;
	box-shadow: 0 0 5px rgba(0, 123, 255, 0.3);
	outline: none;
}

button {
	width: 100%;
	padding: 12px;
	background: #28a745;
	color: white;
	border: none;
	border-radius: 6px;
	font-size: 16px;
	font-weight: bold;
	cursor: pointer;
	transition: 0.3s;
}

button:hover {
	background: #218838;
}

.back-link {
	display: block;
	text-align: center;
	margin-top: 18px;
	text-decoration: none;
	color: #007bff;
	font-weight: 500;
	transition: 0.3s;
}

.back-link:hover {
	color: #0056b3;
}

@
keyframes fadeIn {from { opacity:0;
	transform: translateY(-20px);
}

to {
	opacity: 1;
	transform: translateY(0);
}
}
</style>
</head>
<body>
	<div class="form-container">
		<h2>➕ Thêm Category</h2>
		<form action="${pageContext.request.contextPath}/admin/insert"
			method="post">
			<label for="categoryName">Tên Category:</label> <input type="text"
				id="categoryName" name="categoryName" required> <label
				for="icon">Icon:</label> <input type="text" id="icon" name="icon">

			<button type="submit">➕ Thêm mới</button>
		</form>

		<a href="${pageContext.request.contextPath}/admin/categories"
			class="back-link">← Quay lại danh sách</a>
	</div>
</body>
</html>
