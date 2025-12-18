package cn.edu.pzhu.javaweb.controller;

import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import com.alibaba.fastjson.JSON;
import cn.edu.pzhu.javaweb.pojo.FileMsg;
import cn.edu.pzhu.javaweb.pojo.Result;
import cn.edu.pzhu.javaweb.service.FileService;
import cn.edu.pzhu.javaweb.service.imp.FileServiceImp;

@WebServlet("/fileSearch")
public class FileSearchServlet extends HttpServlet {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private FileService fileService = new FileServiceImp();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("application/json;charset=UTF-8");

        // 接收检索关键词（支持文件名、分类、用户名）
        String keyword = req.getParameter("keyword");
        if (keyword == null || keyword.trim().isEmpty()) {
            resp.getWriter().write(JSON.toJSONString(Result.fail("检索关键词不能为空！")));
            return;
        }

        // 调用服务层检索（这里复用分类查询方法，实际可扩展为多字段模糊查询）
        Result<List<FileMsg>> result = fileService.showFilesByClassification(keyword);
        resp.getWriter().write(JSON.toJSONString(result));
    }
}