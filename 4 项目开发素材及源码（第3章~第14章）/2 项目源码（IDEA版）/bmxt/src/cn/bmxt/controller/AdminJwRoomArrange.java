package cn.bmxt.controller;

import cn.bmxt.dao.EnrollDao;
import cn.bmxt.dao.common.DaoFactory;
import cn.bmxt.util.TransUtil;
import org.apache.commons.lang3.StringUtils;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Map;

@WebServlet("/admin/jw/room/arrange")
public class AdminJwRoomArrange extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        this.doPost(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        Map<String, String> paras = TransUtil.getParameterMap(request);
        EnrollDao enrollDao = (EnrollDao) DaoFactory.getInstance("EnrollDao");
        for (Map.Entry<String, String> entry : paras.entrySet()) {
            String enroll_room_number = StringUtils.substringAfterLast(entry.getKey(), "_");
            String enroll_room_location = entry.getValue();
            enrollDao.updateRoomLocation(enroll_room_number, enroll_room_location);
        }
        request.setAttribute("mess", "* 提示：教室关联完成！");
        TransUtil.forward("/admin/jw/room/show", request, response);
    }
}
