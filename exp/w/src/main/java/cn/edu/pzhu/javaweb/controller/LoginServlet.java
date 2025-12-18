package cn.edu.pzhu.javaweb.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import cn.edu.pzhu.javaweb.pojo.Result;
import cn.edu.pzhu.javaweb.pojo.User;
import cn.edu.pzhu.javaweb.service.UserService;
import cn.edu.pzhu.javaweb.service.imp.UserServiceImp;
import cn.edu.pzhu.javaweb.util.Conver2MD5;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private UserService userService = new UserServiceImp();

    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        // 关键：设置UTF-8编码解决乱码
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");
        
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        // 用户名或密码为空
        
        if (username == null || password == null || username.isEmpty() || password.isEmpty()) {
        	 response.getWriter().print("<script>alert('用户名或密码不能为空!');location.href='login.jsp';</script>");
            return;
        }
        
        String sec_password= Conver2MD5.getSHA256(Conver2MD5.getSHA256(username+password+"pzhu"));
        User user = new User(username, sec_password, null); // null表示账户的状态，后端不需要
		Result<String> result = userService.login(user);
		if (result.getCode() == 1) {
			String save=request.getParameter("save");
			if(save!=null) {
				Cookie cookie_username=new Cookie("username", username);
				cookie_username.setMaxAge(7*24*60*60);
				response.addCookie(cookie_username);
					Cookie cookie_password=new Cookie("password", password);
					cookie_username.setMaxAge(7*24*60*60);
					response.addCookie(cookie_password);
						Cookie cookie_save=new Cookie("save", "no");
						cookie_username.setMaxAge(7*24*60*60);
						response.addCookie(cookie_save);
			}else {
				Cookie cookie_username=new Cookie("username", null);
				cookie_username.setMaxAge(0);
				response.addCookie(cookie_username);
					Cookie cookie_password=new Cookie("password", null);
					cookie_username.setMaxAge(0);
					response.addCookie(cookie_password);
						Cookie cookie_save=new Cookie("save", null);
						cookie_username.setMaxAge(0);
						response.addCookie(cookie_save);
			}
			request.getSession().setAttribute("username", username);
			response.getWriter().print("<script>alert('登录成功！');location.href='index.jsp';</script>");
		} else {
			response.getWriter().print("<script>alert('" + result.getMsg() + "');location.href='login.jsp';</script>");
			return;
		}
    }


    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        doGet(request, response);
    }
}