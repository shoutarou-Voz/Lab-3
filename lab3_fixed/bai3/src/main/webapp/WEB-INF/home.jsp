<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="com.lab3.model.User" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Trang Chủ</title>
    <style>
        body { font-family: Arial, sans-serif; background: #f0f2f5;
               display: flex; justify-content: center; align-items: center; min-height: 100vh; }
        .card { background: #fff; padding: 40px; border-radius: 8px;
                box-shadow: 0 2px 10px rgba(0,0,0,.15); text-align: center; }
        h2 { color: #2ecc71; margin-bottom: 12px; }
        p  { color: #555; margin-bottom: 20px; }
        a  { color: #e74c3c; text-decoration: none; font-weight: bold; }
        a:hover { text-decoration: underline; }
    </style>
</head>
<body>
<%
    User user = (User) session.getAttribute("loggedUser");
    if (user == null) { response.sendRedirect(request.getContextPath() + "/login"); return; }
%>
<div class="card">
    <h2>Đăng nhập thành công!</h2>
    <p>Xin chào, <strong><%= user.getFullName() %></strong>!</p>
    <p>Vai trò: <strong><%= user.getRole() %></strong></p>
    <a href="${pageContext.request.contextPath}/logout">Đăng xuất</a>
</div>
</body>
</html>
