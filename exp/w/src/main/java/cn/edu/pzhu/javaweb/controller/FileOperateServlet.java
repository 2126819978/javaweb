package cn.edu.pzhu.javaweb.controller;


import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/fileOperate")
public class FileOperateServlet extends HttpServlet {
    private FileMsgService fileMsgService = new FileMsgService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setContentType("text/html;charset=UTF-8");

        // 获取前端请求类型（分类查询/我的分享/模糊查询）
        String operateType = req.getParameter("operateType");
        // 当前登录用户（从Session获取）
        String loginUser = (String) req.getSession().getAttribute("loginUser");
        List<FileMsg> fileList = null;

        // 1. 分类查询
        if ("classification".equals(operateType)) {
            String classification = req.getParameter("classification");
            fileList = fileMsgService.listByClassification(classification);
        }
        // 2. 我的分享
        else if ("myShare".equals(operateType)) {
            if (loginUser == null) {
                resp.sendRedirect(req.getContextPath() + "/login.jsp");
                return;
            }
            fileList = fileMsgService.listMyShare(loginUser);
        }
        // 3. 模糊查询
        else if ("keyword".equals(operateType)) {
            String keyword = req.getParameter("keyword");
            fileList = fileMsgService.listByKeyword(keyword);
        }
        // 默认分页查询
        else {
            int pageNum = req.getParameter("pageNum") == null ? 1 : Integer.parseInt(req.getParameter("pageNum"));
            int pageSize = req.getParameter("pageSize") == null ? 10 : Integer.parseInt(req.getParameter("pageSize"));
            fileList = fileMsgService.listByPage(pageNum, pageSize);
        }

        // 传递数据到前端
        req.setAttribute("fileList", fileList);
        req.getRequestDispatcher("/fileList.jsp").forward(req, resp);
    }
}