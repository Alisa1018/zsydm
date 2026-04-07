package cn.demo.filter;
import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import java.io.IOException;
@WebFilter("/jstl/*")
public class MyFilter implements Filter {
	public void doFilter(ServletRequest req, ServletResponse resp, FilterChain chain) throws ServletException, IOException {
		HttpServletRequest request = (HttpServletRequest) req;
		HttpSession session = request.getSession();
		session.setAttribute("epigram", "读书破万卷");
		System.out.println("请求到达目标资源之前执行...");
		chain.doFilter(req, resp);
		session.setAttribute("epigram", "下笔如有神");
		System.out.println("目标资源执行完毕，响应到达客户端之前执行...");
	}
}