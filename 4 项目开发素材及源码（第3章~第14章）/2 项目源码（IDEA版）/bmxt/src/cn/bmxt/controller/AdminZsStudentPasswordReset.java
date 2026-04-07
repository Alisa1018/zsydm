package cn.bmxt.controller;

import cn.bmxt.dao.StudentDao;
import cn.bmxt.dao.common.DaoFactory;
import cn.bmxt.util.EncryptUtil;
import cn.bmxt.util.TransUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/admin/zs/student/password/reset")
public class AdminZsStudentPasswordReset extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        this.doPost(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String mess = "";
        String student_username = TransUtil.getString("student_username", request);
        StudentDao studentDao = (StudentDao) DaoFactory.getInstance("StudentDao");
        if(studentDao.updatePassword(student_username, EncryptUtil.SHA("000000")) > 0){
            mess = "* 提示：考生用户‘" + student_username + "’的密码已经成功重置为‘000000’！";
        } else {
            mess = "* 提示：考生用户密码重置失败！";
        }
        request.setAttribute("students", studentDao.findAllByField("student_username", student_username));
        request.setAttribute("mess", mess);
        TransUtil.forward("/admin/zs/student.jsp", request, response);
    }
}
