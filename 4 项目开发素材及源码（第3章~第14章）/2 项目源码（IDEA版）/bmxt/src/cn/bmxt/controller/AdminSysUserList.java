package cn.bmxt.controller;
import cn.bmxt.dao.AdminDao;
import cn.bmxt.dao.common.DaoFactory;
import cn.bmxt.util.TransUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
@WebServlet("/admin/sys/user/list")
public class AdminSysUserList extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        this.doPost(request, response);
    }
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        AdminDao adminDao = (AdminDao) DaoFactory.getInstance("AdminDao");
        request.setAttribute("users", adminDao.findAll());
        TransUtil.forward("/admin/sys/user.jsp", request, response);
    }
}
