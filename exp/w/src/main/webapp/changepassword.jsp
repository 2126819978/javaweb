<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>修改密码</title>
    <style>
        body {
            display: flex;
            justify-content: center;
            align-items: center;
            min-height: 100vh;
            margin: 0;
            background-color: #f5f5f5;
        }
        .form-box {
            background-color: #fff;
            padding: 25px;
            border: 1px solid #ddd;
            border-radius: 5px;
            width: 325px;
        }
        .form-group {
            margin-bottom: 15px;
            display: flex;
            align-items: center;
        }
        .form-group label {
            width: 80px;
            text-align: right;
            margin-right: 10px;
        }
        .form-group input {
            flex: 1;
            padding: 6px;
            border: 1px solid #ccc;
            border-radius: 3px;
        }
        .submit-area {
            text-align: center;
            margin-top: 10px;
        }
        button {
            padding: 6px 18px;
            background-color: #007bff;
            color: #fff;
            border: none;
            border-radius: 3px;
            cursor: pointer;
        }
        h2 {
            text-align: center;
            margin-bottom: 20px;
        }
    </style>
</head>
<body>
    <div class="form-box">
        <h2>修改密码</h2>
        <form action="${pageContext.request.contextPath}/changepassword" method="post">
            <input type="hidden" name="username" value="${sessionScope.username}">
            
            <div class="form-group">
                <label>旧密码：</label>
                <input type="password" name="oldPassword" required>
            </div>
            <div class="form-group">
                <label>新密码：</label>
                <input type="password" name="newPassword" required>
            </div>
            <div class="form-group">
                <label>确认新密码：</label>
                <input type="password" name="confirmPassword" required>
            </div>
            <div class="submit-area">
                <button type="submit">提交</button>
            </div>
        </form>
    </div>
</body>
</html>