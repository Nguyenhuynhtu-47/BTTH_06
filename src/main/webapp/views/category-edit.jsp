<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Sửa Category</title>
<style>
body {
	font-family: "Poppins", sans-serif;
	background: linear-gradient(135deg, #667eea, #764ba2);
	display: flex;
	justify-content: center;
	align-items: center;
	height: 100vh;
	margin: 0;
}

.form-container {
	width: 400px;
	padding: 30px;
	background: rgba(255, 255, 255, 0.95);
	border-radius: 15px;
	box-shadow: 0 10px 25px rgba(0, 0, 0, 0.2);
	animation: popUp 0.6s ease;
	text-align: center;
}

h2 {
	margin-bottom: 20px;
	color: #333;
	font-size: 22px;
	letter-spacing: 1px;
}

label {
	display: block;
	margin-bottom: 8px;
	font-weight: 600;
	text-align: left;
	color: #444;
}

input[type="text"] {
	width: 100%;
	padding: 12px;
	margin-bottom: 18px;
	border: 2px solid #ddd;
	border-radius: 10px;
	font-size: 15px;
	transition: 0.3s;
}

input[type="text"]:focus {
	border-color: #667eea;
	box-shadow: 0 0 8px rgba(102, 126, 234, 0.4);
	outline: none;
}

button {
	width: 100%;
	padding: 12px;
	background: linear-gradient(135deg, #667eea, #764ba2);
	color: white;
	border: none;
	border-radius: 50px;
	font-size: 16px;
	font-weight: bold;
	cursor: pointer;
	transition: 0.3s;
}

button:hover {
	background: linear-gradient(135deg, #5a67d8, #6b46c1);
	transform: scale(1.05);
}

.back-link {
	display: inline-block;
	margin-top: 15px;
	text-decoration: none;
	color: #667eea;
	font-weight: 500;
	transition: 0.3s;
}

.back-link:hover {
	color: #764ba2;
	text-decoration: underline;
}

@
keyframes popUp {from { transform:scale(0.8);
	opacity: 0;
}

to {
	transform: scale(1);
	opacity: 1;
}
}
</style>
</head>
<body>
	<div class="form-container">
		<h2>✨ Sửa Category ✨</h2>
		<form action="${pageContext.request.contextPath}/admin/edit"
			method="post">
			<input type="hidden" name="cateId" value="${cate.cateId}"> <label
				for="categoryName">Tên Category:</label> <input type="text"
				id="categoryName" name="categoryName" value="${cate.categoryName}"
				required> <label for="icon">Icon:</label> <input type="text"
				id="icon" name="icon" value="${cate.icon}">

			<button type="submit">🚀 Cập nhật</button>
		</form>

		<a href="${pageContext.request.contextPath}/admin/categories"
			class="back-link">← Quay lại danh sách</a>
	</div>
</body>
</html>
