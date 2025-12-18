package cn.edu.pzhu.javaweb.controller;

import java.io.IOException;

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
 * Servlet implementation class UpdateUserInfoServlet
 */
@WebServlet("/updateuserinfo")
public class UpdateUserInfoServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private UserService userService =new UserServiceImp();
	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public UpdateUserInfoServlet() {
		super();
		// TODO Auto-generated constructor stub
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		
		response.setContentType("text/html"); // 响应编码
		// 接受参数
		String username =(String)request.getSession().getAttribute("username");// 直接从域对象中获取用户名
		String email = request.getParameter("email");
		String sex = request.getParameter("sex");
		String[] types = request.getParameterValues("type");
		
		if (sex == null || "".equals(sex)) {
			sex = "0";
		}
		Integer gender = Integer.valueOf(sex);
		String type = JSON.toJSONString(types);		
		Userinfo userinfo = new Userinfo(username, email, gender, type);
		// 调用模型层方法来写入数据库（暂时写入server容器中）
		Result<String> result =userService.changeUserinfo(userinfo);
		if(result.getCode()==1) {
			response.getWriter().print("<script>alert('修改成功!');location.href='userinfo';</script>");
		}else {
			response.getWriter().print("<script>alert('"+result.getMsg()+"');location.href='userinfo';</script>");
		}
		
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
