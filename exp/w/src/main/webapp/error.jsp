<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>错误提示</title>
    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }
        
        body {
            min-height: 100vh;
            display: flex;
            flex-direction: column;
            justify-content: center;
            align-items: center;
            background-color: #f5f5f5;
            font-family: "Microsoft YaHei", sans-serif;
        }
        
        .error-container {
            text-align: center;
            padding: 40px 60px;
            background-color: white;
            border-radius: 8px;
            box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);
        }
        
        .error-icon {
            color: #ff4d4f;
            font-size: 60px;
            margin-bottom: 20px;
        }
        
        .error-message {
            font-size: 18px;
            color: #333;
            margin-bottom: 20px;
            line-height: 1.5;
        }
        
        .countdown {
            color: #666;
            font-size: 14px;
        }
        
        .redirect-link {
            margin-top: 15px;
            font-size: 14px;
        }
        
        .redirect-link a {
            color: #1890ff;
            text-decoration: none;
        }
        
        .redirect-link a:hover {
            text-decoration: underline;
        }
    </style>
</head>
<body>
    <div class="error-container">
        <div class="error-icon">⚠️</div>
        <div class="error-message" id="errorMsg">
            <%-- 从request中获取错误信息，如果没有则显示默认信息 --%>
            <%= request.getAttribute("errorMsg") != null ? 
                request.getAttribute("errorMsg") : "验证码错误" %>
        </div>
        <div class="countdown">
            页面将在 <span id="countdown">3</span> 秒后自动跳转到主页
        </div>
        <div class="redirect-link">
            如果没有自动跳转，请 <a href="index.jsp">点击这里</a>
        </div>
    </div>

    <script>
        // 倒计时功能实现
        let seconds = 3;
        const countdownElement = document.getElementById('countdown');
        const timer = setInterval(() => {
            seconds--;
            countdownElement.textContent = seconds;
            
            if (seconds <= 0) {
                clearInterval(timer);
                // 跳转到主页
                window.location.href = 'index.jsp';
            }
        }, 1000);
    </script>
</body>
</html>