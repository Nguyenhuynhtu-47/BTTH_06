<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Quên mật khẩu</title>
<style>
    body { font-family: Arial, sans-serif; background: #f0f2f5; }
    .box { width: 400px; margin: 80px auto; padding: 25px; background: white; border-radius: 8px;
           box-shadow: 0 4px 12px rgba(0,0,0,0.1); }
    h2 { text-align: center; color: #333; }
    .form-group { margin-bottom: 15px; }
    label { font-weight: bold; }
    input[type=email] {
        width: 100%; padding: 10px; border: 1px solid #ccc;
        border-radius: 5px; margin-top: 5px;
    }
    .btn { width: 100%; padding: 10px; background: #ffc107; border: none; color: white;
           border-radius: 5px; font-size: 16px; cursor: pointer; }
    .btn:hover { background: #e0a800; }
</style>
</head>
<body>
    <div class="box">
        <h2>🔒 Quên mật khẩu</h2>
        <form action="${pageContext.request.contextPath}/forgot" method="post">
            <div class="form-group">
                <label>Nhập email để lấy lại mật khẩu</label>
                <input type="email" name="email" required>
            </div>
            <button type="submit" class="btn">Gửi yêu cầu</button>
        </form>
    </div>
</body>
</html>
