package cn.bmxt.controller;

import cn.bmxt.dao.EnrollDao;
import cn.bmxt.dao.common.DaoFactory;
import cn.bmxt.entity.Enroll;
import cn.bmxt.util.TransUtil;
import cn.bmxt.validation.Validator;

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

@WebServlet("/admin/jw/card/arrange")
public class AdminJwCardArrange extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        this.doPost(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        Map<String, String> paras = TransUtil.getParameterMap(request);
        List<String> messList = Validator.parasValidate(paras);
        if (messList.size() == 0) { // 数据校验通过
            int room_start = TransUtil.getInt("room_start", request);
            int room_count = TransUtil.getInt("room_count", request);
            EnrollDao enrollDao = (EnrollDao) DaoFactory.getInstance("EnrollDao");
            List<Enroll> enrolls = enrollDao.findConfirmedByMajor(paras.get("major_name"));
            List<Map<String, Object>> mapList = new ArrayList<>();
            for (int i = 0; i < enrolls.size(); i++) {
                Enroll enroll = enrolls.get(i);
                int room_number = i / room_count + room_start;
                String enroll_room_number = room_number < 10 ? "00" + room_number :
                        (room_number < 100 ? "0" + room_number : "" + room_number);
                int seat_number = i % room_count + 1;
                String enroll_seat_number = seat_number < 10 ? "0" + seat_number :
                        "" + seat_number;
                String enroll_exam_number = paras.get("school_code") + paras.get("year_code") + paras.get("major_code") +
                        enroll_room_number + enroll_seat_number;
                Map<String, Object> map = new HashMap<>();
                map.put("id", enroll.getId());
                map.put("enroll_exam_number", enroll_exam_number);
                map.put("enroll_room_number", enroll_room_number);
                map.put("enroll_seat_number", enroll_seat_number);
                mapList.add(map);
            }
            for (Map<String, Object> entityFieldMap : mapList) {
                long id = (long) entityFieldMap.get("id");
                enrollDao.updateById(id, entityFieldMap);
            }
            enrollDao.updateByField("enroll_room_location", "");
            messList.add("* 提示：" + paras.get("major_name") + "专业准考证号分配完毕！");
        }
        request.setAttribute("paras", paras);
        request.setAttribute("mess", messList.get(0));
        TransUtil.forward("/admin/jw/card/show", request, response);
    }
}
