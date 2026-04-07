package cn.bmxt.controller;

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

@WebServlet("/admin/zs/enroll/confirm")
public class AdminZsEnrollConfirm extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        this.doPost(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        long id = TransUtil.getLong("id", request);
        String student_username = TransUtil.getString("student_username", request);
        HashMap<String, Object> map = new HashMap<>();
        map.put("enroll_confirm", 1);
        EnrollDao enrollDao = (EnrollDao) DaoFactory.getInstance("EnrollDao");
        String mess = enrollDao.updateById(id, map) > 0 ? "* 提示：信息确认成功！" : "* 提示：信息确认失败！";
        StudentDao studentDao = (StudentDao) DaoFactory.getInstance("StudentDao");
        request.setAttribute("student", studentDao.findOneByField("student_username", student_username));
        request.setAttribute("enroll", enrollDao.findOneById(id));
        request.setAttribute("mess", mess);
        TransUtil.forward("/admin/zs/confirm.jsp", request, response);
    }
}
