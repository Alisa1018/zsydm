package cn.bmxt.controller;

import cn.bmxt.dao.AdminDao;
import cn.bmxt.dao.common.DaoFactory;
import cn.bmxt.util.TransUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/admin/sys/user/delete")
public class AdminSysUserDelete extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        this.doPost(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        long id = TransUtil.getLong("id", request);
        AdminDao adminDao = (AdminDao) DaoFactory.getInstance("AdminDao");
        String mess = (adminDao.deleteById(id) > 0) ? "* 提示：删除成功！" : "* 提示：删除失败！";
        request.setAttribute("mess", mess);
        TransUtil.forward("/admin/sys/user/list", request, response);
    }
}
