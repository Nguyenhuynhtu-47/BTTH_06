<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Trang chủ</title>
<style>
body {
    font-family: Arial, sans-serif;
    background: #f0f2f5;
    margin: 0;
    padding: 0;
}
.container {
    width: 90%;
    margin: 30px auto;
}
h2 {
    text-align: center;
    color: #333;
    margin-bottom: 20px;
}
.menu {
    text-align: center;
    margin-bottom: 30px;
}
.menu a {
    display: inline-block;
    margin: 0 10px;
    padding: 10px 18px;
    background: #007bff;
    color: white;
    text-decoration: none;
    border-radius: 6px;
    transition: 0.3s;
    font-weight: bold;
}
.menu a:hover {
    background: #0056b3;
}
table {
    width: 100%;
    border-collapse: collapse;
    background: white;
    margin-top: 20px;
    border-radius: 8px;
    overflow: hidden;
    box-shadow: 0 4px 12px rgba(0,0,0,0.1);
}
th, td {
    padding: 12px;
    text-align: center;
}
th {
    background: #007bff;
    color: white;
}
tr:nth-child(even) {
    background: #f9f9f9;
}
tr:hover {
    background: #eef6ff;
}
</style>
</head>
<body>
    <div class="container">
        <h2>🏠 Trang chủ</h2>

        <!-- Menu điều hướng theo role -->
        <div class="menu">
            <c:if test="${sessionScope.user.roleid == 3}">
                <a href="${pageContext.request.contextPath}/admin/categories">📂 Quản lý Category</a>
                <a href="${pageContext.request.contextPath}/admin/user-list">👤 Quản lý User</a>
                <a href="${pageContext.request.contextPath}/admin/video-list">🎬 Quản lý Video</a>
            </c:if>

            <c:if test="${sessionScope.user.roleid == 2}">
                <a href="${pageContext.request.contextPath}/manager/categories">👨‍💼 Danh mục của tôi</a>
            </c:if>

            <c:if test="${sessionScope.user.roleid == 1}">
                <a href="${pageContext.request.contextPath}/user/categories">👥 Xem tất cả Category</a>
            </c:if>
        </div>

        <!-- Bảng danh sách category (chung cho tất cả role) -->
        <h3 style="text-align:center; color:#007bff;">📑 Danh sách Category</h3>
        <table>
            <tr>
                <th>STT</th>
                <th>ID</th>
                <th>Tên Category</th>
                <th>Người tạo</th>
                <th>Icon</th>
            </tr>
            <c:forEach items="${listcate}" var="cate" varStatus="stt">
                <tr>
                    <td>${stt.index + 1}</td>
                    <td>${cate.cateId}</td>
                    <td>${cate.categoryName}</td>
                    <td>${cate.user.fullname}</td>
                    <td>${cate.icon}</td>
                </tr>
            </c:forEach>
        </table>
    </div>
</body>
</html>
