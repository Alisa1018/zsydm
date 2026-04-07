package cn.bmxt.controller;

import cn.bmxt.dao.GradeDao;
import cn.bmxt.dao.common.DaoFactory;
import cn.bmxt.entity.Grade;
import cn.bmxt.entity.common.Page;
import cn.bmxt.util.TransUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/admin/common/grade/page")
public class AdminCommonGradePage extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        this.doPost(request, response);
    }
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        GradeDao gradeDao = (GradeDao) DaoFactory.getInstance("GradeDao");
        int number = TransUtil.getInt("number",1, request);
        int size = TransUtil.getInt("size", 10, request);
        String major_name = TransUtil.getString("major_name", request);
        String enroll_note = TransUtil.getString("enroll_note", request);
        Page<Grade> pageData = gradeDao.findOnePageGrades(number, size, major_name, enroll_note);
        request.setAttribute("pageData", pageData);
        TransUtil.forward("/admin/common/grade.jsp", request, response);
    }
}
