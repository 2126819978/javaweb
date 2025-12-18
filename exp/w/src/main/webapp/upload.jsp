<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>分享文件</title>
<script type="text/javascript"	src="${pageContext.request.contextPath}/js/jquery-3.2.0.min.js"></script>
<script type="text/javascript">
	function check() {			
		if ($("input[name='filename']").val() == "" || $("input[name='file']").val() == "" 
				|| $("input[name='releasedate']").val() == "" || $("input[name='rating']").val() == "") {
			alert("信息不完整!");
			return false;
		}
		return true;
	}

	function autoName(){
		var name = $("input[name='file']")[0].files[0].name;
		$("input[name='filename']").val(name.substr(0,name.indexOf(".")));
	}
</script>
</head>
<jsp:include page="/menu.jsp" />
<body>
	<h1  class="title">分享文件</h1>
	<form action="${pageContext.request.contextPath }/uploadfile" method="post" enctype="multipart/form-data" onsubmit="return check()">
		<table style="margin: auto;">
			<tr>
				<td>文件名</td>
				<td><input type="text" name="filename" style="width: 300px;"/></td>
			</tr>
			<tr>
				<td>选择文件</td>
				<td><input type="file" name="file" style="width: 300px;" onchange="autoName()"/></td>
			</tr>
			<tr>
				<td>文件类型</td>
				<td>
					<select name="type" style="width: 300px;">
						<option  value="法律规定" selected="selected">法律规定</option> 
						<option  value="管理办法">管理办法 </option>
						<option  value="决定条例" >决定条例</option>
						<option  value="细则解释" >细则解释 </option>
						<option  value="规范指南" >规范指南</option>	
						<option  value="其他文件" >其他文件	</option>		
					</select>
							
				</td>
			</tr>
			<tr>
				<td>公开时间</td>
				<td><input type="date" name="releasedate" style="width: 300px;" value="2022-10-01"/></td>
			</tr>
			<tr>
				<td>推荐指数</td>
				<td><input type="number" name="rating" step="0.01" min="0" max="100" style="width: 300px;" value="100.00"/></td>
			</tr>
			<tr>
				<td>文件描述</td>
				<td><textarea name="description" style="width: 300px;height: 50px;"/></textarea></td>
			</tr>		
			<tr>
				<td></td>
				<td style="text-align: center;"><input type="submit" value="上传" /></td>
			</tr>
		</table>
	</form>
</body>
</html>