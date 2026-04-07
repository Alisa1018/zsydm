package cn.bmxt.controller;

import cn.bmxt.dao.DocDao;
import cn.bmxt.dao.common.DaoFactory;
import cn.bmxt.util.TransUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/admin/zs/doc/list")
public class AdminZsDocList extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        this.doPost(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        DocDao docDao = (DocDao) DaoFactory.getInstance("DocDao");
        request.setAttribute("docs", docDao.findAll());
        TransUtil.forward("/admin/zs/doc.jsp", request, response);
    }

}
