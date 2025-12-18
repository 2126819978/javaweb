<%@ page language="java" contentType="text/html; charset=UTF-8"
        pageEncoding="UTF-8"%>
<jsp:include page="menu.jsp" />
<!DOCTYPE html>
<html>
<head>
    <meta charset="utf-8">
    <title>用户注册</title>
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/my.css" />
</head>
<body>
<h1 class="title">用户注册</h1>
<form id="regist" action="regist" method="post">
    <table>
       <tr>
          <td>账号</td>
          <td><input type="text" name="username" /></td>
          <td><span class="note1" style="color: red;"></span></td>
       </tr>
       <tr>
          <td>密码</td>
          <td><input type="password" name="password" /></td>
          <td><span class="note2" style="color: red;"></span></td>
       </tr>
       <tr>
          <td>Email</td>
          <td><input type="text" name="email" /></td>
          <td><span class="note3" style="color: red;"></span></td>
       </tr>
       <tr>
          <td>性别</td>
          <td colspan="2" style="text-align: left;">
             <input type="radio" name="sex" value="1" checked="checked"/>男
             <input type="radio" name="sex" value="0"/>女
          </td>
       </tr>
       <tr>
          <td>关注类型</td>
          <td colspan="2">
             <input type="checkbox" name="type" value="法律规定" checked="checked"/>法律规定
             <input type="checkbox" name="type" value="管理办法" />管理办法
             <input type="checkbox" name="type" value="决定条例" />决定条例
             <input type="checkbox" name="type" value="细则解释" />细则解释
             <input type="checkbox" name="type" value="规范指南" />规范指南
          </td>
       </tr>
       <tr>
          <td>验证码</td>
          <td><input type="text" name="captcha" /></td>
          <td><img src="captcha" id="captcha" onclick="reload()"/></td>
       </tr>
       <tr>
          <td></td>
          <td colspan="2"><input type="submit" value="注册" /></td>
       </tr>
    </table>
</form>
<script type="text/javascript">
    function reload() {
       $('#captcha').attr('src', 'captcha?time=' + new Date().getTime());
    }
</script>

<!-- 引入 jQuery（放在 body 底部更稳妥） -->
<script src="${pageContext.request.contextPath}/js/jquery-3.2.0.min.js"></script>
<script type="text/javascript">
    $(function () {
       // 账号失焦：仅处理空值
       $('input[name="username"]').blur(function () {
          if ($(this).val().trim() === '') {
             $('.note1').text('用户名不能为空！').show();
          }
       });

       // 账号 change：异步校验（防缓存）
       $('input[name="username"]').change(function () {
          const username = $(this).val().trim();
          if (username !== '') {
             $.get(
                   'checkusername',
                   { username: username, "_": new Date().getTime() }, // 手动加时间戳防缓存
                   function (data) {
                      $('.note1').text(data).show();
                   },
                   'text'
             );
          } else {
             $('.note1').hide();
          }
       });

       // 密码失焦校验
       $('input[name="password"]').blur(function () {
          if ($(this).val().trim() === '') {
             $('.note2').text('密码不能为空！').show();
          } else {
             $('.note2').hide();
          }
       });

       // 邮箱失焦校验
       $('input[name="email"]').blur(function () {
          const email = $(this).val().trim();
          const emailRegex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
          if (email === '' || !emailRegex.test(email)) {
             $('.note3').text('邮箱格式不正确！').show();
          } else {
             $('.note3').hide();
          }
       });

       // 表单提交校验
       $("#regist").submit(function () {
          let isValid = true;

          // 账号非空
          if ($('input[name="username"]').val().trim() === '') {
             $('.note1').text('用户名不能为空！').show();
             isValid = false;
          }

          // 密码非空
          if ($('input[name="password"]').val().trim() === '') {
             $('.note2').text('密码不能为空！').show();
             isValid = false;
          }

          // 邮箱非空且格式正确
          const email = $('input[name="email"]').val().trim();
          const emailRegex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
          if (email === '' || !emailRegex.test(email)) {
             $('.note3').text('邮箱格式不正确！').show();
             isValid = false;
          }

          // 检查用户名是否通过异步校验（如“已存在”视为无效）
          const note1Text = $('.note1').text();
          if (note1Text.includes('不能为空') || note1Text.includes('存在')) {
             isValid = false;
          }

          // 关注类型至少选一个
          if ($('input[name="type"]:checked').length === 0) {
             alert('注册信息不完整！');
             return false;
          }

          // 验证码非空
          if ($('input[name="captcha"]').val().trim() === '') {
             alert('注册信息不完整！');
             return false;
          }

          if (!isValid) {
             alert('注册信息不完整！');
             return false;
          }

          return true;
       });
    });
</script>
</body>
</html>
