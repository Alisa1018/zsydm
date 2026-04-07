package cn.bmxt.controller;

import cn.bmxt.dao.CourseDao;
import cn.bmxt.dao.EnrollDao;
import cn.bmxt.dao.common.DaoFactory;
import cn.bmxt.entity.*;
import cn.bmxt.util.QRCodeUtil;
import cn.bmxt.util.TransUtil;
import com.google.zxing.WriterException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.File;
import java.io.IOException;
import java.util.List;

@WebServlet("/student/card/show")
public class StudentCardShow extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        this.doPost(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        Student student = (Student) request.getSession().getAttribute("student");
        EnrollDao enrollDao = (EnrollDao) DaoFactory.getInstance("EnrollDao");
        Enroll enroll = enrollDao.findOneByField("student_username", student.getStudent_username());
        if(enroll != null && enroll.getEnroll_confirm() == 1) {
            String enroll_exam_number = enroll.getEnroll_exam_number();
            String path = TransUtil.getRealPath("/assets/qrcode/", request);
            File file = new File( path + enroll_exam_number + ".png");
            if (!file.exists()){
                try {
                    QRCodeUtil.generateQRCodeImage(enroll_exam_number, 125, 125, path, enroll_exam_number);
                } catch (WriterException e) {
                    e.printStackTrace();
                }
            }
            CourseDao courseDao = (CourseDao) DaoFactory.getInstance("CourseDao");
            List<Course> courses = courseDao.findAllByField("major_name", enroll.getMajor_name());
            request.setAttribute("courses", courses);
        }
        request.setAttribute("enroll", enroll);
        TransUtil.forward("/student/card.jsp", request, response);
    }
}
