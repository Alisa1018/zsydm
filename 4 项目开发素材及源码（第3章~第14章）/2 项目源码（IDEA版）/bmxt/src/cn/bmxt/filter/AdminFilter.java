package cn.bmxt.filter;

import cn.bmxt.entity.Admin;
import cn.bmxt.util.TransUtil;

import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebFilter("/admin/*")
public class AdminFilter implements Filter {
    public void doFilter(ServletRequest req, ServletResponse resp, FilterChain chain) throws ServletException, IOException {
        HttpServletRequest request = (HttpServletRequest) req;
        HttpServletResponse response = (HttpServletResponse) resp;
        HttpSession session = request.getSession();
        Admin admin = (Admin) session.getAttribute("admin");
        if (admin != null) { // 登录的用户
            String uri = request.getRequestURI();
            String root = request.getContextPath();
            String group = admin.getAdmin_group();
            if (
                uri.startsWith(root + "/admin/includes/") ||
                uri.startsWith(root + "/admin/common/") ||
                (uri.startsWith(root + "/admin/sys/") && "系统管理员".equals(group)) ||
                (uri.startsWith(root + "/admin/zs/") && "招生管理员".equals(group)) ||
                (uri.startsWith(root + "/admin/jw/") && "教务管理员".equals(group))
            ) {
                chain.doFilter(req, resp);
            } else { // 未授权的操作
                TransUtil.redirect("/exception/unauthorized.html", request, response);
            }
        } else { // 未登录用户
            request.setAttribute("mess", "* 提示：您尚未登录，请先登录！");
            TransUtil.forward("/manage.jsp", request, response);
        }
    }
}
