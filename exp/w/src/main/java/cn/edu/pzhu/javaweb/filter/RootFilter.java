package cn.edu.pzhu.javaweb.filter;

import java.io.IOException;
import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet Filter implementation class RootFilter
 */
@WebFilter({
	"/userinfo",
	"/change",
	"/destroy",
	"/upload.jsp",
	"/uploadfile"
})
public class RootFilter extends HttpFilter implements Filter {
       
	private static final long serialVersionUID = 1L;

	/**
     * @see HttpFilter#HttpFilter()
     */
	
    public RootFilter() {
        super();
    }

	/**
	 * @see Filter#destroy()
	 */
	public void destroy() {
	}
    
	protected void doFilter(HttpServletRequest req, HttpServletResponse res, FilterChain chain)
		    throws IOException, ServletException {
		    // 检查session中是否存在"username"属性
		    if (req.getSession().getAttribute("username") == null) {
		        // 未登录：重定向到登录页面
		        res.sendRedirect("login.jsp");
		        return; // 终止后续流程
		    }
		    // 已登录：继续执行过滤链（让请求到达目标资源）
		    super.doFilter(req, res, chain);
		}
		
	/**
	 * @see Filter#doFilter(ServletRequest, ServletResponse, FilterChain)
	 */
	
	
	public void init(FilterConfig fConfig) throws ServletException {
	}

}
