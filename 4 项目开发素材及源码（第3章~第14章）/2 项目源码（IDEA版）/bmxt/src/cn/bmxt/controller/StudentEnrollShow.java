package cn.bmxt.controller;

import cn.bmxt.dao.EnrollDao;
import cn.bmxt.dao.common.DaoFactory;
import cn.bmxt.entity.Enroll;
import cn.bmxt.entity.Student;
import cn.bmxt.util.DbUtil;
import cn.bmxt.util.TransUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@WebServlet("/student/enroll/show")
public class StudentEnrollShow extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        this.doPost(request, response);
    }
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        Student student = (Student) session.getAttribute("student");
        EnrollDao enrollDao = (EnrollDao) DaoFactory.getInstance("EnrollDao");
        Enroll enroll = enrollDao.findOneByField("student_username", student.getStudent_username());
        Map<String, Object> paras = enroll == null ? new HashMap<>() : DbUtil.getFieldValueMap(enroll);
        session.setAttribute("paras", paras);
        TransUtil.forward("/student/enroll.jsp", request, response);
    }
}
