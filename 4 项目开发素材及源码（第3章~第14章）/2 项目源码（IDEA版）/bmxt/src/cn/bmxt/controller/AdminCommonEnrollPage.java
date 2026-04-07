package cn.bmxt.controller;

import cn.bmxt.dao.EnrollDao;
import cn.bmxt.dao.common.DaoFactory;
import cn.bmxt.entity.common.Page;
import cn.bmxt.util.TransUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Map;

@WebServlet("/admin/common/enroll/page")
public class AdminCommonEnrollPage extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        this.doPost(request, response);
    }
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        EnrollDao enrollDao = (EnrollDao) DaoFactory.getInstance("EnrollDao");
        int number = TransUtil.getInt("number",1, request);
        int size = TransUtil.getInt("size", 10, request);
        String major_name = TransUtil.getString("major_name", request);
        int enroll_confirm = TransUtil.getInt("enroll_confirm", 2, request);
        Page<Map<String, Object>> pageData = enrollDao.findOnePageEnrolls(number, size, major_name, enroll_confirm);
        request.setAttribute("pageData", pageData);
        TransUtil.forward("/admin/common/enroll.jsp", request, response);
    }
}
