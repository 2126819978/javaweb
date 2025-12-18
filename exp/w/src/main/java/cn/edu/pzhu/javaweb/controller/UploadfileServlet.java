package cn.edu.pzhu.javaweb.controller;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;

import cn.edu.pzhu.javaweb.pojo.FileMsg;
import cn.edu.pzhu.javaweb.pojo.Result;
import cn.edu.pzhu.javaweb.service.FileService;
import cn.edu.pzhu.javaweb.service.imp.FileServiceImp;
import cn.edu.pzhu.javaweb.util.FileUtil;

/**
 * Servlet implementation class UploadfileServlet
 */
@MultipartConfig
@WebServlet("/Uploadfile")
public class UploadfileServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	private FileService fileService=new FileServiceImp();       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public UploadfileServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html");
		try {
		String username=(String)request.getSession().getAttribute("username");
		String filename=request.getParameter("filename");
		String type=request.getParameter("type");
		
		Part filePart=request.getPart("file");
		Result<String> res=FileUtil.uploadFile(filePart);
		String filepath=res.getData();
		
		String release=request.getParameter("releasedate");
		Date releasedate=new SimpleDateFormat("yyyy-MM-dd").parse(release);
		
		String srating=request.getParameter("rating");
		Double rating=Double.parseDouble(srating);
		
		String description=request.getParameter("description");
		FileMsg fileMsg=new FileMsg(null,username,filename,type,filepath,releasedate,rating,description);
		Result<String> fileResult=fileService.shareFile(fileMsg);
		response.getWriter().print("<script>alert('"+fileResult.getMsg()+"');location.href='upload.jsp';</script>");
		} catch (Exception e) {
			e.printStackTrace();
			response.getWriter().print("<script>alert('数据异常！');location.href='upload.jsp';</script>");
		}
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
