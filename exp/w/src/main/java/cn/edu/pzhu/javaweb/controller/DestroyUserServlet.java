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

/**
 * 注销账户控制器
 * 处理用户账户注销请求（逻辑删除或物理删除，由业务层实现）
 */
@WebServlet("/destroy") // 与前端链接href="destroy"匹配
public class DestroyUserServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    // 依赖业务层接口
    private UserService userService = new UserServiceImp();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        // 设置编码，避免中文乱码
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        try {
            // 1. 校验登录状态：必须登录才能注销
            HttpSession session = request.getSession();
            String username = (String) session.getAttribute("username");
            if (username == null || username.trim().isEmpty()) {
                out.print("<script>alert('请先登录！');location.href='login.jsp';</script>");
                return;
            }
            // 2. 调用业务层执行注销（业务层实现具体逻辑：如更新状态为"注销"或删除记录）
            Result<String> result = userService.DestroyUser(username);
            // 3. 根据业务层结果处理响应
            if (result.getCode() == 1) { // 注销成功
                session.invalidate(); // 销毁会话，清除登录状态
                out.print("<script>alert('" + result.getMsg() + "');location.href='login.jsp';</script>");
            } else { // 注销失败（如业务层校验不通过）
                out.print("<script>alert('" + result.getMsg() + "');history.back();</script>");
            }
        } catch (Exception e) {
            // 捕获系统异常
            e.printStackTrace();
            out.print("<script>alert('系统异常，注销失败，请稍后重试');history.back();</script>");
        } finally {
            if (out != null) {
                out.close();
            }
        }
    }
}