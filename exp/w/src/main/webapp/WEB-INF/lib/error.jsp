<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>注册错误</title>
    <style>
        /* 简单样式，让页面更友好 */
        .error-box {
            width: 400px;
            margin: 50px auto;
            padding: 20px;
            border: 1px solid #ff4444;
            border-radius: 5px;
            text-align: center;
        }
        .error-msg {
            color: #ff4444;
            font-size: 18px;
            margin: 20px 0;
        }
        .back-btn {
            display: inline-block;
            padding: 8px 20px;
            background: #4285f4;
            color: white;
            text-decoration: none;
            border-radius: 3px;
        }
    </style>
</head>
<body>
    <div class="error-box">
        <h2>注册失败</h2>
        <!-- 显示从Servlet传递过来的错误信息 -->
        <div class="error-msg"><%= request.getAttribute("errorMsg") %></div>
        <!-- 跳转回注册页 -->
        <a href="regist.jsp" class="back-btn">返回注册页</a>
    </div>
</body>
</html>