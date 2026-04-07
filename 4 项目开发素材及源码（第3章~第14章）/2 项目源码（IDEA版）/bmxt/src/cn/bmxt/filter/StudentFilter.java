package cn.bmxt.filter;

import cn.bmxt.entity.Student;
import cn.bmxt.util.TransUtil;

import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebFilter("/student/*")
public class StudentFilter implements Filter {
    public void doFilter(ServletRequest req, ServletResponse resp, FilterChain chain) throws ServletException, IOException {
        HttpServletRequest request = (HttpServletRequest) req;
        HttpServletResponse response = (HttpServletResponse) resp;
        HttpSession session = request.getSession();
        Student student = (Student) session.getAttribute("student");
        if (student != null) { // 登录的用户
            chain.doFilter(req, resp);
        } else { // 未登录用户
            request.setAttribute("mess", "* 提示：您尚未登录，请先登录！");
            TransUtil.forward("/index.jsp", request, response);
        }
    }
}
