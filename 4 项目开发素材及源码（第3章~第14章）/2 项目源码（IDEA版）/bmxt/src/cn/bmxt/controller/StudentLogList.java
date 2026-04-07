package cn.bmxt.controller;

import cn.bmxt.dao.LogDao;
import cn.bmxt.dao.common.DaoFactory;
import cn.bmxt.entity.Log;
import cn.bmxt.entity.Student;
import cn.bmxt.util.TransUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;

@WebServlet("/student/log/list")
public class StudentLogList extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        this.doPost(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        Student student = (Student) session.getAttribute("student");
        String username = student.getStudent_username();
        LogDao logDao = (LogDao) DaoFactory.getInstance("LogDao");
        List<Log> logs = logDao.findRecent(username, "考生", 20);
        request.setAttribute("logs", logs);
        TransUtil.forward("/student/log.jsp", request, response);
    }
}
