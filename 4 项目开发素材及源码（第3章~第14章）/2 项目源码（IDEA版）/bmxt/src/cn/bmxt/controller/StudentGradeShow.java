package cn.bmxt.controller;

import cn.bmxt.dao.EnrollDao;
import cn.bmxt.dao.GradeDao;
import cn.bmxt.dao.common.DaoFactory;
import cn.bmxt.entity.Enroll;
import cn.bmxt.entity.Grade;
import cn.bmxt.entity.Student;
import cn.bmxt.util.TransUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/student/grade/show")
public class StudentGradeShow extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        this.doPost(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Student student = (Student) request.getSession().getAttribute("student");
        EnrollDao enrollDao = (EnrollDao) DaoFactory.getInstance("EnrollDao");
        Enroll enroll = enrollDao.findOneByField("student_username", student.getStudent_username());
        if (enroll != null) {
            GradeDao gradeDao = (GradeDao) DaoFactory.getInstance("GradeDao");
            Grade grade = gradeDao.findOneByField("enroll_exam_number", enroll.getEnroll_exam_number());
            request.setAttribute("grade", grade);
        }
        request.setAttribute("enroll", enroll);
        TransUtil.forward("/student/grade.jsp", request, response);
    }
}
