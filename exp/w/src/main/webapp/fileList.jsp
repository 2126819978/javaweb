<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>首页</title>
</head>
<jsp:include page="/menu.jsp"/>
<style>
        /* 表格边框为0，设置单元格间距和内边距 */
        table {
            border-collapse: collapse; /* 合并边框 */
           
        }
        td, th {
            border: 0; /* 单元格边框为0 */
            padding: 8px; /* 单元格内边距 */
            text-align: left; /* 内容左对齐 */
        }
        /* 隔行变色：偶数行背景为浅灰色 */
        tr:nth-child(even) {
            background-color: #f2f2f2; /* 浅灰色 */
        }
        /* 表头背景色区分（可选，增强可读性） */
        th {
            background-color: #e8e8e8;
        }
    </style>
<body>

	<h1 class="title">文件信息</h1>	
	 <table>
        <tr>
            <th>序号</th>
            <th>分享用户</th>
            <th>文件名称</th>
            <th>文件类型</th>
            <th>文件下载</th>
            <th>公开时间</th>
            <th>推荐指数</th>
            <th>文件描述</th>
            <th>操作</th>
        </tr>
        
        <!-- 使用JSTL循环遍历session中的文件列表 -->
        <c:forEach items="${sessionScope.list}" var="file" varStatus="status">
            <tr>
                <!-- 序号：使用迭代计数器（从1开始） -->
                <td>${status.count}</td>
                
                <!-- 分享用户 -->
                <td>${file.username}</td>
                
                <!-- 文件名称 -->
                <td>${file.filename}</td>
                
                <!-- 文件类型（对应classification字段） -->
                <td>${file.classification}</td>
                
                <!-- 文件下载：超链接指向文件路径 -->
                <td>
                    <a href=" " target="_blank">下载</a >
                </td>
                
                <!-- 公开时间（格式化日期显示） -->
                <td>${file.releasedate}</td>
                
                <!-- 推荐指数 -->
                <td>${file.rating}</td>
                
                <!-- 文件描述（为空时显示默认文本） -->
                <td>${file.description == null ? '无描述' : file.description}</td>
                
                <!-- 操作按钮 -->
                <td>
                    <button>编辑</button>
                    <button>删除</button>
                </td>
            </tr>
        </c:forEach>
        
        <!-- 当列表为空时显示提示 -->
        <c:if test="${empty sessionScope.list}">
            <tr>
                <td colspan="9" align="center">暂无文件数据</td>
            </tr>
        </c:if>
        
        
        
      <tr align="center">
        	<td colspan="9">
        	  <c:if test="${sessionScope.page > 1}">
                    
                        <a class="page-link" href="showfile?page=${sessionScope.page - 1}&num=${sessionScope.num}" aria-label="Previous">
                            <span aria-hidden="true">&laquo; 上一页</span>
                        </a >
                   
                </c:if>
                
                
                 <c:forEach begin="1" end="${sessionScope.totalpage}" var="i">
                   
                        <a class="page-link" href="showfile?page=${i}&num=${sessionScope.num}">${i}</a >
                   
                </c:forEach>
                
                <c:if test="${sessionScope.page < sessionScope.totalpage}">
                   
                        <a class="page-link" href="showfile?page=${sessionScope.page + 1}&num=${sessionScope.num}" aria-label="Next">
                            <span aria-hidden="true">下一页 &raquo;</span>
                        </a >
                   
                </c:if>
                
                 <form action="showfile" method="get" class="page-size-form">
            <label for="num">每页显示：</label>
            <input type="number" id="num" name="num" 
                   value="${sessionScope.num}" 
                   min="1" max="200" required>
            <input type="hidden" name="page" value="1"> <!-- 页码重置为1 -->
            <button type="submit" class="btn btn-sm btn-outline-primary">确定</button>
        </form>
                
        	</td>
        </tr>
            
    </table>
</body>
</html>