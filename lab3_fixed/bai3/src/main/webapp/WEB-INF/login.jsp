<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Đăng Nhập</title>
    <style>
        * { box-sizing: border-box; margin: 0; padding: 0; }
        body { font-family: Arial, sans-serif; background: #f0f2f5;
               display: flex; justify-content: center; align-items: center; min-height: 100vh; }
        .card { background: #fff; padding: 40px; border-radius: 8px;
                box-shadow: 0 2px 10px rgba(0,0,0,.15); width: 360px; }
        h2 { text-align: center; margin-bottom: 24px; color: #333; }
        .error { background: #fde8e8; color: #c0392b; padding: 10px 14px;
                 border-radius: 4px; margin-bottom: 16px; font-size: 14px; }
        label { display: block; margin-bottom: 6px; font-size: 14px; color: #555; }
        input[type=text], input[type=password] {
            width: 100%; padding: 10px 12px; border: 1px solid #ccc;
            border-radius: 4px; font-size: 14px; margin-bottom: 16px; }
        input:focus { outline: none; border-color: #3a5bd9; }
        button { width: 100%; padding: 12px; background: #3a5bd9; color: #fff;
                 border: none; border-radius: 4px; font-size: 16px; cursor: pointer; }
        button:hover { background: #2e4ab5; }
    </style>
</head>
<body>
<div class="card">
    <h2>Đăng Nhập</h2>

    <% String error = (String) request.getAttribute("error"); %>
    <% if (error != null) { %>
        <div class="error"><%= error %></div>
    <% } %>

    <form method="post" action="${pageContext.request.contextPath}/login">
        <label>Tên đăng nhập</label>
        <input type="text" name="username"
               value="${param.username}" placeholder="Nhập tên đăng nhập" required>

        <label>Mật khẩu</label>
        <input type="password" name="password" placeholder="Nhập mật khẩu" required>

        <button type="submit">Đăng nhập</button>
    </form>
</div>
</body>
</html>
