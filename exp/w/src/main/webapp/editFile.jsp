<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
    <title>编辑文件</title>
    <style>
        .form-group { margin: 15px 0; }
        label { display: inline-block; width: 120px; }
        input, select, textarea { width: 300px; padding: 5px; }
        textarea { height: 100px; }
        button { padding: 8px 20px; background-color: #007bff; color: white; border: none; cursor: pointer; }
    </style>
    <script src="https://cdn.bootcdn.net/ajax/libs/jquery/3.6.0/jquery.min.js"></script>
</head>
<body>
    <h1>更新文件</h1>
    <form id="editForm">
        <input type="hidden" id="fileid" name="fileid" value="${file.fileid}">
        
        <div class="form-group">
            <label>文件名：</label>
            <input type="text" id="filename" name="filename" value="${file.filename}" required>
        </div>
        
        <div class="form-group">
            <label>文件类型：</label>
            <select id="classification" name="classification" required>
                <option value="法律规定" ${file.classification == '法律规定' ? 'selected' : ''}>法律规定</option>
                <option value="管理办法" ${file.classification == '管理办法' ? 'selected' : ''}>管理办法</option>
                <option value="决定条例" ${file.classification == '决定条例' ? 'selected' : ''}>决定条例</option>
            </select>
        </div>
        
        <div class="form-group">
            <label>公开时间：</label>
            <input type="text" id="publictime" name="publictime" value="${file.publictime}" placeholder="格式：YYYY-MM-DD" required>
        </div>
        
        <div class="form-group">
            <label>推荐指数：</label>
            <input type="number" step="0.01" id="rating" name="rating" value="${file.rating}" required>
        </div>
        
        <div class="form-group">
            <label>文件描述：</label>
            <textarea id="description" name="description">${file.description}</textarea>
        </div>
        
        <div class="form-group">
            <button type="button" onclick="submitForm()">更新</button>
            <button type="button" onclick="location.href='fileList.jsp'" style="margin-left: 20px; background-color: #6c757d;">返回</button>
        </div>
    </form>

    <script>
        // 页面加载时查询文件详情
        $(function() {
            let fileid = new URLSearchParams(location.search).get("fileid");
            if (fileid) {
                // 调用后端接口获取文件详情（需补充对应的Servlet）
                $.getJSON("getFileDetail?fileid=" + fileid, function(result) {
                    if (result.code == 200) {
                        let file = result.data;
                        $("#fileid").val(file.fileid);
                        $("#filename").val(file.filename);
                        $("#classification").val(file.classification);
                        $("#publictime").val(file.publictime);
                        $("#rating").val(file.rating);
                        $("#description").val(file.description);
                    } else {
                        alert(result.msg);
                        location.href = "fileList.jsp";
                    }
                });
            }
        });

        // 提交编辑表单
        function submitForm() {
            $.ajax({
                url: "fileEdit",
                type: "post",
                data: $("#editForm").serialize(),
                dataType: "json",
                success: function(result) {
                    alert(result.msg);
                    if (result.code == 200) {
                        location.href = "fileList.jsp"; // 编辑成功返回列表页
                    }
                }
            });
        }
    </script>
</body>
</html>