package cn.bmxt.controller;

import cn.bmxt.dao.EnrollDao;
import cn.bmxt.dao.StudentDao;
import cn.bmxt.dao.common.DaoFactory;
import cn.bmxt.entity.Enroll;
import cn.bmxt.entity.Phase;
import cn.bmxt.entity.Student;
import cn.bmxt.util.TransUtil;
import cn.bmxt.validation.Validator;

import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;
import java.util.Map;

@WebServlet("/student/info/modify")
public class StudentInfoModify extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        this.doPost(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        ServletContext sc = request.getServletContext();
        Phase currentPhase = (Phase) sc.getAttribute("currentPhase");
        HttpSession session = request.getSession();
        Student student = (Student) session.getAttribute("student");
        EnrollDao enrollDao = (EnrollDao) DaoFactory.getInstance("EnrollDao");
        Enroll enroll = enrollDao.findOneByField("student_username", student.getStudent_username());
        if ((currentPhase.getPhase_number() == 2 ) || (currentPhase.getPhase_number() == 3 &&
                (enroll == null || enroll.getEnroll_confirm() == 0))) {
            Map<String, String> paras = TransUtil.getParameterMap(request);
            List<String> messList = Validator.parasValidate(paras);
            if (messList.size() == 0) { // 数据校验通过
                StudentDao studentDao = (StudentDao) DaoFactory.getInstance("StudentDao");
                if (!paras.get("student_id_code").equals(student.getStudent_id_code())
                        && studentDao.findOneByField("student_id_code", paras.get("student_id_code")) != null) {
                    messList.add("* 提示：您修改的身份证号已存在，请检查！");
                } else {
                    if(studentDao.updateById(student.getId(), TransUtil.getEntityFieldMap(Student.class, paras)) > 0) {
                        session.setAttribute("student", studentDao.findOneById(student.getId()));
                        messList.add("* 提示：个人信息修改成功！");
                    } else {
                        messList.add("* 提示：个人信息修改失败！");
                    }
                }
            }
            request.setAttribute("mess", messList.get(0));
        }
        request.setAttribute("enroll", enroll);
        TransUtil.forward("/student/info.jsp", request, response);
    }
}
