<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<style type="text/css">
	.msg{
		position:absolute;
	}
</style>
<title>邮箱验证登录</title>
<script type="text/javascript"	src="${pageContext.request.contextPath}/js/jquery-3.2.0.min.js"></script>
<script type="text/javascript">
function sendemail() {
	$(".msg").html("");
	var username = $("input[name='username']").val();
	var email = $("input[name='email']").val();
	if (username== ""){
		$(".msg").eq(0).html("用户名不能为空!");
		return;
	}
	if(email=="") {
		$(".msg").eq(1).html("邮箱不能为空!");
		return;
	}
	$.post("${pageContext.request.contextPath}/sendemail", {
		"username" : username,
		"email":email
		}, function(data) {
			$(".msg").eq(2).html(data);
		})	
}
</script>
</head>
<jsp:include page="/menu.jsp"/>
<body>
	<h1 class="title">邮箱验证登录</h1>
	<form action="${pageContext.request.contextPath }/loginemail" method="post">
		<table style="margin: auto;">
			<tr>
				<td>账号</td>
				<td><input type="text" name="username" style="width: 300px;"/><span class="msg"></span></td>
			</tr>
			<tr>
				<td>邮箱</td>
				<td><input type="text" name="email" style="width: 300px;"/><span class="msg"></span></td>
			</tr>
			<tr>
				<td>验证码</td>
				<td>
					<input type="text" name="checkcode" style="width: 200px;"/>
					<input type="button" onclick="sendemail()" value="发送验证码"/><span class="msg"></span>
				</td>
			</tr>
			<tr>
				<td></td>
				<td style="text-align: center;"><input type="submit" value="登录"/></td>
			</tr>
		</table>	
	</form>
</body>
</html>