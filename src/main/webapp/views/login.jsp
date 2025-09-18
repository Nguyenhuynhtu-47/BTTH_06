<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Đăng nhập</title>
<style>
    body { 
        font-family: Arial, sans-serif; 
        background: linear-gradient(135deg, #667eea, #764ba2); 
        display: flex; justify-content: center; align-items: center; 
        height: 100vh; margin: 0;
    }
    .login-box {
        width: 380px; padding: 30px;
        background: #fff; border-radius: 12px;
        box-shadow: 0 8px 20px rgba(0,0,0,0.15);
        animation: fadeIn 0.4s ease-in-out;
    }
    h2 { 
        text-align: center; color: #333; 
        margin-bottom: 20px;
    }
    .form-group { margin-bottom: 15px; }
    label { font-weight: bold; color: #444; }
    input[type=text], input[type=password] {
        width: 100%; padding: 12px; margin-top: 6px;
        border: 1px solid #ccc; border-radius: 6px;
        font-size: 14px; transition: 0.3s;
    }
    input:focus {
        border-color: #667eea;
        box-shadow: 0 0 6px rgba(102,126,234,0.4);
        outline: none;
    }
    .btn {
        width: 100%; padding: 12px;
        background: linear-gradient(135deg, #667eea, #764ba2);
        border: none; color: white; border-radius: 6px;
        font-size: 16px; font-weight: bold;
        cursor: pointer; transition: 0.3s;
    }
    .btn:hover { opacity: 0.9; transform: scale(1.02); }
    .links { margin-top: 18px; text-align: center; }
    .links a { 
        margin: 0 8px; text-decoration: none; 
        color: #667eea; font-weight: 500;
    }
    .links a:hover { text-decoration: underline; }
    .error {
        color: #d9534f; background: #f8d7da; 
        border: 1px solid #f5c6cb;
        padding: 10px; border-radius: 6px;
        margin-bottom: 15px; text-align: center;
    }
    @keyframes fadeIn {
        from { opacity: 0; transform: translateY(-20px); }
        to { opacity: 1; transform: translateY(0); }
    }
</style>
</head>
<body>
    <div class="login-box">
        <h2>🔑 Đăng nhập</h2>

        <!-- Hiển thị thông báo lỗi nếu có -->
        <c:if test="${not empty error}">
            <div class="error">${error}</div>
        </c:if>

        <form action="${pageContext.request.contextPath}/login" method="post">
            <div class="form-group">
                <label>Tên đăng nhập</label>
                <input type="text" name="username" placeholder="Nhập tên đăng nhập..." required>
            </div>
            <div class="form-group">
                <label>Mật khẩu</label>
                <input type="password" name="password" placeholder="Nhập mật khẩu..." required>
            </div>
            <button type="submit" class="btn">Đăng nhập</button>
        </form>

        <div class="links">
            <a href="${pageContext.request.contextPath}/register.jsp">Đăng ký</a> | 
            <a href="${pageContext.request.contextPath}/forgot.jsp">Quên mật khẩu?</a>
        </div>
    </div>
</body>
</html>
