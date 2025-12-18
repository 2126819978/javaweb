package cn.edu.pzhu.javaweb.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import cn.edu.pzhu.javaweb.util.Conver2MD5;

/**
 * Servlet implementation class LoginEmailServlet
 */
@WebServlet("/loginemail")
public class LoginEmailServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    /**
     * @see HttpServlet#HttpServlet()
     */
    public LoginEmailServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

    /**
     * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
     */
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String username=request.getParameter("username");
        String email= request.getParameter("email");
        String checkcode=request.getParameter("checkcode");
        String user_token= Conver2MD5.getSHA256(username)+Conver2MD5.getSHA256(email)+Conver2MD5.getSHA256(checkcode);


        Object obj= request.getSession().getAttribute("token");
        if(obj==null) {
            response.getWriter().print("<script>alert('请发送验证码!');location.href='login.jsp';</script>");
            return ;
        }
        String token=(String)obj;
        if(token.equals(user_token)) {
            request.getSession().setAttribute("username", username);
            response.getWriter().print("<script>alert('登录成功!');location.href='login.jsp';</script>");
        }else {
            response.getWriter().print("<script>alert('验证码错误，登录失败!');location.href='login.jsp';</script>");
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