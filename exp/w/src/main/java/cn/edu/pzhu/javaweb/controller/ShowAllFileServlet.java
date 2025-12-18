package cn.edu.pzhu.javaweb.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import cn.edu.pzhu.javaweb.pojo.FileMsg;
import cn.edu.pzhu.javaweb.pojo.Result;
import cn.edu.pzhu.javaweb.service.FileService;
import cn.edu.pzhu.javaweb.service.imp.FileServiceImp;

/**
 * Servlet implementation class ShowAllFileServlet
 */
@WebServlet("/showfile")
public class ShowAllFileServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private FileService fileService =new FileServiceImp();
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ShowAllFileServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		int page=1,num=10,totalpage=0;
		String str_page=request.getParameter("page");
		if(str_page==null) {
			page=1;
		}else {
			try {
				page=Integer.parseInt(str_page);
			}catch (Exception e) {
				page=1;
			}
		}
	
		String str_num=request.getParameter("num");
		if(str_num==null ) {
			num=10;
		}else {
			try {
				num=Integer.parseInt(str_num);
			}catch (Exception e) {
				num=10;
			}
		}
		Result<List<FileMsg>> result =fileService.showAllFiles();
		totalpage=(result.getData().size()-1)/num+1;
		if(page>totalpage) {
			page=totalpage;
		}
		Result<List<FileMsg>> result_page =fileService.showFilesByPage(page,num,totalpage);
       

        // 8. 将结果存入Session域
        HttpSession session = request.getSession();
        session.setAttribute("list", result_page.getData());
        session.setAttribute("page", page);
        session.setAttribute("num", num);
        session.setAttribute("totalpage", totalpage);
        // 9. 可以重定向或转发到页面（根据实际需求修改）
        // 示例：转发到文件列表页面
        request.getRequestDispatcher("/fileList.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
