package cn.bmxt.controller;
import cn.bmxt.dao.AdminDao;
import cn.bmxt.dao.EnrollDao;
import cn.bmxt.dao.StudentDao;
import cn.bmxt.dao.common.DaoFactory;
import cn.bmxt.util.TransUtil;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@WebServlet("/admin/common/status/show")
public class AdminCommonStatus extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        this.doPost(request, response);
    }
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        AdminDao adminDao = (AdminDao) DaoFactory.getInstance("AdminDao");
        StudentDao studentDao = (StudentDao) DaoFactory.getInstance("StudentDao");
        EnrollDao enrollDao = (EnrollDao) DaoFactory.getInstance("EnrollDao");
        Map<String, Long> status = new HashMap<>();
        status.put("adminCount", adminDao.count());
        status.put("studentCount", studentDao.count());
        status.put("enrollCount", enrollDao.count());
        status.put("confirmCount", enrollDao.confirmCount());
        request.setAttribute("status", status);
        TransUtil.forward("/admin/common/status.jsp", request, response);
    }

}
