package cn.edu.pzhu.javaweb.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.alibaba.fastjson.JSON;

import cn.edu.pzhu.javaweb.pojo.Result;
import cn.edu.pzhu.javaweb.pojo.Userinfo;
import cn.edu.pzhu.javaweb.service.UserService;
import cn.edu.pzhu.javaweb.service.imp.UserServiceImp;

/**
 * Servlet implementation class UserinfoServlet
 */
@WebServlet("/userinfo")
public class UserinfoServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	private UserService userService =new UserServiceImp();
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public UserinfoServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String username = (String)request.getSession().getAttribute("username");
		Result<Userinfo> result =userService.showUserinfo(username);
		Userinfo userinfo =result.getData();
		
		request.getSession().setAttribute("userinfo", userinfo);
		
		List<String> types = JSON.parseArray(userinfo.getType(), String.class);
		request.getSession().setAttribute("types", types);
		
		response.sendRedirect("showuserinfo.jsp");

	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}

