<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Đăng ký</title>
<style>
body {
	font-family: Arial, sans-serif;
	background: #f0f2f5;
}

.box {
	width: 450px;
	margin: 80px auto;
	padding: 25px;
	background: white;
	border-radius: 8px;
	box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
}

h2 {
	text-align: center;
	color: #333;
}

.form-group {
	margin-bottom: 15px;
}

label {
	font-weight: bold;
}

input[type=text], input[type=password], input[type=email] {
	width: 100%;
	padding: 10px;
	border: 1px solid #ccc;
	border-radius: 5px;
	margin-top: 5px;
}

.btn {
	width: 100%;
	padding: 10px;
	background: #28a745;
	border: none;
	color: white;
	border-radius: 5px;
	font-size: 16px;
	cursor: pointer;
}

.btn:hover {
	background: #218838;
}
</style>
</head>
<body>
	<div class="box">
		<h2>📝 Đăng ký tài khoản</h2>
		<form action="${pageContext.request.contextPath}/register"
			method="post">
			<div class="form-group">
				<label>Email</label> <input type="email" name="email" required>
			</div>
			<div class="form-group">
				<label>Tên đăng nhập</label> <input type="text" name="username"
					required>
			</div>
			<div class="form-group">
				<label>Mật khẩu</label> <input type="password" name="password"
					required>
			</div>
			<div class="form-group">
				<label>Họ tên</label> <input type="text" name="fullname">
			</div>
			<button type="submit" class="btn">Đăng ký</button>
		</form>
	</div>
</body>
</html>
