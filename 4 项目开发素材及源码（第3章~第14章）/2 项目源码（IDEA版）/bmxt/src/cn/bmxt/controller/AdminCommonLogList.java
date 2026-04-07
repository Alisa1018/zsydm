package cn.bmxt.controller;

import cn.bmxt.dao.LogDao;
import cn.bmxt.dao.common.DaoFactory;
import cn.bmxt.entity.Admin;
import cn.bmxt.entity.Log;
import cn.bmxt.util.TransUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;

@WebServlet("/admin/common/log/list")
public class AdminCommonLogList extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        this.doPost(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        Admin admin = (Admin) session.getAttribute("admin");
        String username = admin.getAdmin_username();
        String group = admin.getAdmin_group();
        LogDao logDao = (LogDao) DaoFactory.getInstance("LogDao");
        List<Log> logs = logDao.findRecent(username, group, 20);
        request.setAttribute("logs", logs);
        TransUtil.forward("/admin/common/log.jsp", request, response);
    }
}
