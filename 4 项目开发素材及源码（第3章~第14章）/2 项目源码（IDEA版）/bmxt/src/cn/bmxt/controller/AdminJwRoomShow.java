package cn.bmxt.controller;

import cn.bmxt.dao.EnrollDao;
import cn.bmxt.dao.common.DaoFactory;
import cn.bmxt.util.TransUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/admin/jw/room/show")
public class AdminJwRoomShow extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        this.doPost(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        EnrollDao enrollDao = (EnrollDao) DaoFactory.getInstance("EnrollDao");
        request.setAttribute("locations", enrollDao.findRoomLocations());
        TransUtil.forward("/admin/jw/room.jsp", request, response);
    }
}
