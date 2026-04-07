package cn.bmxt.controller;

import cn.bmxt.dao.EnrollDao;
import cn.bmxt.dao.StudentDao;
import cn.bmxt.dao.common.DaoFactory;
import cn.bmxt.entity.Enroll;
import cn.bmxt.entity.Student;
import cn.bmxt.util.TransUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/admin/zs/enroll/find")
public class AdminZsEnrollFind extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        this.doPost(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String student_id_code = TransUtil.getString("student_id_code", request);
        StudentDao studentDao = (StudentDao) DaoFactory.getInstance("StudentDao");
        Student student = studentDao.findOneByField("student_id_code", student_id_code);
        String mess = "";
        if (student != null){
            EnrollDao enrollDao = (EnrollDao) DaoFactory.getInstance("EnrollDao");
            Enroll enroll = enrollDao.findOneByField("student_username", student.getStudent_username());
            if (enroll != null) {
                if(enroll.getEnroll_confirm() == 1) {
                    mess = "* 提示：该考生已经确认，请勿重复确认！";
                }
                request.setAttribute("student", student);
                request.setAttribute("enroll", enroll);
            }else {
                mess = "* 提示：该考生尚未报名，请先报名！";
            }
        } else {
            mess = "* 提示：您输入的身份证号不存在！";
        }
        request.setAttribute("mess", mess);
        TransUtil.forward("/admin/zs/confirm.jsp", request, response);
    }
}
