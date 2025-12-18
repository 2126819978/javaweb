package cn.edu.pzhu.javaweb.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import com.alibaba.fastjson.JSON;
import cn.edu.pzhu.javaweb.pojo.Result;
import cn.edu.pzhu.javaweb.service.FileService;
import cn.edu.pzhu.javaweb.service.imp.FileServiceImp;

@WebServlet("/fileDelete")
public class FileDeleteServlet extends HttpServlet {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private FileService fileService = new FileServiceImp();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("application/json;charset=UTF-8");

        // 权限校验
        HttpSession session = req.getSession();
        String loginUser = (String) session.getAttribute("username");
        if (loginUser == null) {
            resp.getWriter().write(JSON.toJSONString(Result.fail("请先登录！")));
            return;
        }

        // 接收文件ID
        Integer fileid = Integer.parseInt(req.getParameter("fileid"));
        Result<String> result = fileService.deleteFile(fileid);
        resp.getWriter().write(JSON.toJSONString(result));
    }
}