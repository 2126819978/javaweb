package cn.edu.pzhu.javaweb.controller;

import cn.edu.pzhu.javaweb.pojo.Result;
import cn.edu.pzhu.javaweb.service.UserService;
import cn.edu.pzhu.javaweb.service.imp.UserServiceImp;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/changepassword") 
public class ChangePasswordServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private UserService userService = new UserServiceImp(); 

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
  
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        try {
            String username = request.getParameter("username");
            String oldPwd = request.getParameter("oldPassword");
            String newPwd = request.getParameter("newPassword");
            String confirmPwd = request.getParameter("confirmPassword");

            if (isEmpty(username)) {
                out.print("<script>alert('用户名不能为空');history.back();</script>");
                return;
            }
            if (isEmpty(oldPwd)) {
                out.print("<script>alert('旧密码不能为空');history.back();</script>");
                return;
            }
            if (isEmpty(newPwd)) {
                out.print("<script>alert('新密码不能为空');history.back();</script>");
                return;
            }
            if (isEmpty(confirmPwd) || !newPwd.equals(confirmPwd)) {
                out.print("<script>alert('两次输入的新密码不一致');history.back();</script>");
                return;
            }
            if (newPwd.length() < 6) {
                out.print("<script>alert('新密码长度不能少于6位');history.back();</script>");
                return;
            }

            HttpSession session = request.getSession();
            String loginUser = (String) session.getAttribute("username");
            if (loginUser == null) {
                response.sendRedirect(request.getContextPath() + "/login.jsp");
                return;
            }
            if (!loginUser.equals(username)) {
                out.print("<script>alert('无权修改其他用户密码');history.back();</script>");
                return;
            }

            Result<String> result = userService.changePassword(username, oldPwd, newPwd);
            if (result.getCode() == 1) {
                session.invalidate();
                out.print("<script>alert('" + result.getMsg() + "');location.href='login.jsp';</script>");
            } else {
                out.print("<script>alert('" + result.getMsg() + "');history.back();</script>");
            }
        } catch (Exception e) {
            e.printStackTrace();
            out.print("<script>alert('系统异常，请稍后重试');history.back();</script>");
        } finally {
            if (out != null) {
                out.close();
            }
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        String loginUser = (String) session.getAttribute("username");

        if (loginUser == null) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return;
        }

        request.getRequestDispatcher("/changepassword.jsp").forward(request, response);
    }

    private boolean isEmpty(String str) {
        return str == null || str.trim().isEmpty();
    }
}