package cn.bmxt.controller;

import cn.bmxt.dao.StudentDao;
import cn.bmxt.dao.common.DaoFactory;
import cn.bmxt.entity.Student;
import cn.bmxt.util.TransUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;
import java.util.Map;

@WebServlet("/admin/zs/student/query")
public class AdminZsStudentQuery extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        this.doPost(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        Map<String, String> paras = TransUtil.getParameterMap(request);
        StudentDao studentDao = (StudentDao) DaoFactory.getInstance("StudentDao");
        List<Student> students = studentDao.findLikeUsernameAndIdCode(paras.get("student_username"), paras.get("student_id_code"));
        request.setAttribute("students", students);
        TransUtil.forward("/admin/zs/student.jsp", request, response);

    }
}
