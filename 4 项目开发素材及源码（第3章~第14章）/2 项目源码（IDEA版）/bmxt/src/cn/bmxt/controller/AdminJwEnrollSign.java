package cn.bmxt.controller;

import cn.bmxt.dao.EnrollDao;
import cn.bmxt.dao.StudentDao;
import cn.bmxt.dao.common.DaoFactory;
import cn.bmxt.entity.Enroll;
import cn.bmxt.entity.Phase;
import cn.bmxt.util.DatetimeUtil;
import cn.bmxt.util.TransUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/admin/jw/enroll/sign")
public class AdminJwEnrollSign extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        this.doPost(request, response);
    }
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        Phase currentPhase = (Phase) request.getServletContext().getAttribute("currentPhase");
        if (currentPhase.getPhase_number() == 5) {
            String enroll_exam_number = TransUtil.getString("enroll_exam_number", request);
            EnrollDao enrollDao = (EnrollDao) DaoFactory.getInstance("EnrollDao");
            String mess = "";
            if(enrollDao.signIn(enroll_exam_number, DatetimeUtil.nowStamp()) > 0){
                mess = "* 提示：签到成功！";
                Enroll enroll = enrollDao.findOneByField("enroll_exam_number", enroll_exam_number);
                request.setAttribute("enroll", enroll);
                StudentDao studentDao = (StudentDao) DaoFactory.getInstance("StudentDao");
                request.setAttribute("student", studentDao.findOneByField("student_username", enroll.getStudent_username()));
            }else {
                mess = "* 提示：签到失败！";
            }
            request.setAttribute("mess", mess);
            TransUtil.forward("/admin/jw/sign.jsp", request, response);
        } else {
            TransUtil.forward("/exception/unauthorized.html", request, response);
        }

    }
}
