package cn.bmxt.controller;

import cn.bmxt.dao.CourseDao;
import cn.bmxt.dao.common.DaoFactory;
import cn.bmxt.entity.Course;
import cn.bmxt.entity.Phase;
import cn.bmxt.util.DatetimeUtil;
import cn.bmxt.util.TransUtil;
import cn.bmxt.validation.Validator;

import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;
import java.util.Map;

@WebServlet("/admin/zs/course/add")
public class AdminZsCourseAdd extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        this.doPost(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        ServletContext sc = request.getServletContext();
        Phase currentPhase = (Phase) sc.getAttribute("currentPhase");
        if (currentPhase.getPhase_number() == 1) {
            Map<String, String> paras = TransUtil.getParameterMap(request);
            List<String> messList = Validator.parasValidate(paras);
            if (messList.size() == 0) { // 数据校验通过
                CourseDao courseDao = (CourseDao) DaoFactory.getInstance("CourseDao");
                Map<String, Object> courseFieldMap = TransUtil.getEntityFieldMap(Course.class, paras);
                courseFieldMap.put("course_start_timestamp", DatetimeUtil.ds2stamp(paras.get("course_start_timestamp")));
                courseFieldMap.put("course_end_timestamp", DatetimeUtil.ds2stamp(paras.get("course_end_timestamp")));
                if (courseDao.save(courseFieldMap) > 0){
                    sc.setAttribute("courses", courseDao.findAll());
                    messList.add("* 提示：课程添加成功！");
                } else {
                    messList.add("* 提示：课程添加失败！");
                }
            }
            request.setAttribute("addMess", messList.get(0));
            TransUtil.forward("/admin/zs/course.jsp", request, response);
        } else {
            TransUtil.forward("/exception/unauthorized.html", request, response);
        }

    }
}
