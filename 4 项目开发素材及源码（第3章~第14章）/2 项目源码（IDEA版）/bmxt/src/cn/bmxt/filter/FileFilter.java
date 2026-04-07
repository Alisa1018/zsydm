package cn.bmxt.filter;
import cn.bmxt.entity.Admin;
import cn.bmxt.entity.Student;
import cn.bmxt.util.TransUtil;
import org.apache.commons.lang3.StringUtils;
import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
@WebFilter("/assets/upload/file/*")
public class FileFilter implements Filter {
    public void doFilter(ServletRequest req, ServletResponse resp, FilterChain chain) throws ServletException, IOException {
        HttpServletRequest request = (HttpServletRequest) req;
        HttpServletResponse response = (HttpServletResponse) resp;
        HttpSession session = request.getSession();
        Student student = (Student) session.getAttribute("student");
        Admin admin = (Admin) session.getAttribute("admin");
        String photo = StringUtils.substringAfterLast(request.getRequestURI(), "/");
        if (admin != null || (student != null && (student.getStudent_username() + ".jpg").equals(photo))) {
            chain.doFilter(req, resp);
        } else {
            TransUtil.redirect("/exception/unauthorized.html", request, response);
        }
    }
}
