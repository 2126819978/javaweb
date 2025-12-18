package cn.edu.pzhu.javaweb.controller;

import cn.edu.pzhu.javaweb.pojo.FileMsg;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * 适配“编辑文件”功能：权限校验+更新
 */
@WebServlet("/fileEdit")
public class FileEditServlet extends HttpServlet {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private FileService fileMsgService = new FileService();
    private SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setContentType("text/html;charset=UTF-8");

        // 1. 获取登录用户
        String loginUser = (String) req.getSession().getAttribute("loginUser");
        if (loginUser == null) {
            resp.sendRedirect(req.getContextPath() + "/login.jsp");
            return;
        }

        // 2. 获取表单参数
        Integer fileid = Integer.parseInt(req.getParameter("fileid"));
        String filename = req.getParameter("filename");
        String classification = req.getParameter("classification");
        String releasedateStr = req.getParameter("releasedate");
        Double rating = Double.parseDouble(req.getParameter("rating"));
        String description = req.getParameter("description");

        // 3. 封装FileMsg
        FileMsg fileMsg = new FileMsg();
        fileMsg.setFileid(fileid);
        fileMsg.setFilename(filename);
        fileMsg.setClassification(classification);
        try {
            Date releasedate = sdf.parse(releasedateStr);
            fileMsg.setReleasedate(releasedate);
        } catch (ParseException e) {
            req.setAttribute("errorMsg", "时间格式错误！");
            req.getRequestDispatcher("/editFile.jsp?fileid=" + fileid).forward(req, resp);
            return;
        }
        fileMsg.setRating(rating);
        fileMsg.setDescription(description);

        // 4. 执行编辑（校验权限）
        boolean success = fileMsgService.updateFile(fileMsg, loginUser);

        // 5. 跳转
        if (success) {
            resp.sendRedirect(req.getContextPath() + "/fileList");
        } else {
            req.setAttribute("errorMsg", "无权限编辑或编辑失败！");
            req.getRequestDispatcher("/editFile.jsp?fileid=" + fileid).forward(req, resp);
        }
    }
}