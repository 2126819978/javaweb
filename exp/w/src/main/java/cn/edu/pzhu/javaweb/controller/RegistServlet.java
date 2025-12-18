package cn.edu.pzhu.javaweb.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.alibaba.fastjson.JSON;

import cn.edu.pzhu.javaweb.pojo.Result;
import cn.edu.pzhu.javaweb.pojo.User;
import cn.edu.pzhu.javaweb.pojo.Userinfo;
import cn.edu.pzhu.javaweb.service.UserService;
import cn.edu.pzhu.javaweb.service.imp.UserServiceImp;
import cn.edu.pzhu.javaweb.util.Conver2MD5;

/**
 * Servlet implementation class RegistServlet
 */
@WebServlet("/regist")
public class RegistServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private UserService userService = new UserServiceImp();
     
    /**
     * @see HttpServlet#HttpServlet()
     */
    public RegistServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		//编码
		response.setContentType("text/html"); //响应编码
		//接受参数
		String username = request.getParameter("username");//接收用户名
		String password = request.getParameter("password");
		String email = request.getParameter("email");
		String sex = request.getParameter("sex");
		String[] types = request.getParameterValues("type");
		String captcha = request.getParameter("captcha");
		//验证和类型转换（防御性编程）
		if(username==null || password==null || username.isEmpty() || password.length()==0) {
			//失败
			response.getWriter().print("<script>alert('用户名和密码不能为空!');location.href='regist.jsp';</script>");
			return;
		}
		if(sex==null || "".equals(sex)) {
			sex="0";
		}
		Integer gender = Integer.valueOf(sex);
		String type = JSON.toJSONString(types);
		String ans=(String)request.getSession().getAttribute("sessionCaptcha");
		if(!ans.equals(captcha)) {
			response.getWriter().print("<script>alert('验证码错误!');location.href='regist.jsp';</script>");
			return;
		}
		  String sec_password= Conver2MD5.getSHA256(Conver2MD5.getSHA256(username+password+"pzhu"));
		    User user = new User(username, sec_password, 1);
			Userinfo userinfo = new Userinfo(username, email, gender, type);
			
			Result<String> result = userService.regist(user, userinfo);
			if (result.getCode() == 1) {
				response.getWriter().print("<script>alert('注册成功！');location.href='index.jsp';</script>");
			} else {
				response.getWriter().print("<script>alert('" + result.getMsg() + "');location.href='regist.jsp';</script>");
			}
		    return;	
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		doGet(request, response);
	}

}
