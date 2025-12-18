package cn.edu.pzhu.javaweb.controller;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import cn.edu.pzhu.javaweb.util.CaptchaUtil;

import java.io.IOException;
import java.io.OutputStream;

@WebServlet("/captcha") // 映射路径，与前端img标签的src对应
public class CaptchaServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // 1. 设置响应类型为图像（JPEG格式）
        response.setContentType("image/jpeg");
        // 禁止图像缓存，确保每次请求都获取新验证码
        response.setHeader("Pragma", "no-cache");
        response.setHeader("Cache-Control", "no-cache");
        response.setDateHeader("Expires", 0);

        // 2. 初始化验证码工具类
        CaptchaUtil captcha = new CaptchaUtil();
        // 初始化参数：宽度120px，高度40px，4位字符（可根据需求调整）
        captcha.init(120, 40, 4);

        // 3. 获取正确的验证码答案，存入Session域
        HttpSession session = request.getSession();
        session.setAttribute("sessionCaptcha", captcha.getAns()); // 键名可自定义，需与验证时保持一致

        // 4. 将验证码图像直接输出到前端
        try (OutputStream out = response.getOutputStream()) {
            // 通过工具类的getImageBytes()方法获取图像字节数组并输出
            out.write(captcha.getImageBytes());
            out.flush();
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // 验证码请求通常为GET，POST请求直接调用GET处理
        doGet(request, response);
    }
}