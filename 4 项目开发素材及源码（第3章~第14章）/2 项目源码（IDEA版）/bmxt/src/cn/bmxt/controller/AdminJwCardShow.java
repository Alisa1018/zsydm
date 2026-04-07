package cn.bmxt.controller;

import cn.bmxt.dao.EnrollDao;
import cn.bmxt.dao.common.DaoFactory;
import cn.bmxt.entity.Major;
import cn.bmxt.util.TransUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@WebServlet("/admin/jw/card/show")
public class AdminJwCardShow extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        this.doPost(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        List<Map<String, Object>> mapList = new ArrayList<>();
        List<Major> majors = (List<Major>) request.getServletContext().getAttribute("majors");
        EnrollDao enrollDao = (EnrollDao) DaoFactory.getInstance("EnrollDao");
        for (Major major : majors) {
            Map<String, Object> map = new HashMap<>();
            String major_name = major.getMajor_name();
            map.put("major_name", major_name);
            map.put("confirm_count", enrollDao.confirmedCountOfMajor(major_name));
            map.put("card_count", enrollDao.cardCountOfMajor(major_name));
            map.put("room_start", enrollDao.findMinRoomNumberOfMajor(major_name));
            map.put("room_end", enrollDao.findMaxRoomNumberOfMajor(major_name));
            map.put("last_room_count", enrollDao.countLastRoomOfMajor(major_name));
            mapList.add(map);
        }
        request.setAttribute("arranges", mapList);
        TransUtil.forward("/admin/jw/card.jsp", request, response);
    }
}
