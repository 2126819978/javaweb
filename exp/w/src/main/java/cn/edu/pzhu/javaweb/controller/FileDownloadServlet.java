package cn.edu.pzhu.javaweb.controller;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import cn.edu.pzhu.javaweb.pojo.Result;
import cn.edu.pzhu.javaweb.service.FileService;
import cn.edu.pzhu.javaweb.service.imp.FileServiceImp;

@WebServlet("/fileDownload")
public class FileDownloadServlet extends HttpServlet {
    /**
	 * 
	 */
	private static final long serialVersionUID = 7754010174196391007L;
	private FileService fileService = new FileServiceImp();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String filename = req.getParameter("filename");

        // 获取文件路径
        Result<String> result = fileService.getFileDownloadPath(filename);
        if (result.getCode() != 200) { // 假设200为成功状态码
            resp.getWriter().write("<script>alert('" + result.getMsg() + "');history.back();</script>");
            return;
        }

        // 下载文件
        File file = new File(result.getData());
        resp.setContentType("application/octet-stream");
        resp.setHeader("Content-Disposition", "attachment;filename=" + new String(filename.getBytes("UTF-8"), "ISO-8859-1"));

        try (FileInputStream fis = new FileInputStream(file);
             OutputStream os = resp.getOutputStream()) {
            byte[] buffer = new byte[1024];
            int len;
            while ((len = fis.read(buffer)) != -1) {
                os.write(buffer, 0, len);
            }
        } catch (Exception e) {
            resp.getWriter().write("<script>alert('下载失败！');history.back();</script>");
        }
    }
}