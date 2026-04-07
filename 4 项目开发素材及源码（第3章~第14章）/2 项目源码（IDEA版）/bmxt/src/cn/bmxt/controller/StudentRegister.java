package cn.bmxt.controller;

import cn.bmxt.dao.StudentDao;
import cn.bmxt.dao.common.DaoFactory;
import cn.bmxt.entity.Phase;
import cn.bmxt.entity.Student;
import cn.bmxt.util.EncryptUtil;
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

@WebServlet("/register")
public class StudentRegister extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        this.doPost(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        ServletContext sc = request.getServletContext();
        Phase currentPhase = (Phase) sc.getAttribute("currentPhase");
        if (currentPhase.getPhase_number() == 2 || currentPhase.getPhase_number() == 3) { // 满足阶段要求
            Map<String, String> paras = TransUtil.getParameterMap(request);
            List<String> messList = Validator.parasValidate(paras);
            if (messList.size() == 0) { // 数据校验通过
                HttpSession session = request.getSession();
                String session_code = (String) session.getAttribute("code");
                if (paras.get("code").equals(session_code)) { // 验证码正确
                    StudentDao studentDao = (StudentDao) DaoFactory.getInstance("StudentDao");
                    if (studentDao.findOneByField("student_username", paras.get("student_username")) == null) { // 不存在相同的用户名
                        if (studentDao.findOneByField("student_id_code", paras.get("student_id_code")) == null) { // 不存在相同的身份证号

                            paras.put("student_password", EncryptUtil.SHA(paras.get("student_password")));
                            if (studentDao.save(TransUtil.getEntityFieldMap(Student.class, paras)) > 0) { // 填写学生成功
                                request.setAttribute("mess", "* 提示：注册成功，请登录！");
                                TransUtil.forward("/index.jsp", request, response);
                                return;
                            } else {
                                messList.add("* 提示：注册失败！");
                            }
                        } else {
                            messList.add("* 提示：身份证号已存在！");
                        }
                    } else {
                        messList.add("* 提示：用户名已存在！");
                    }
                } else {
                    messList.add("* 提示：验证码不正确！");
                }
            }
            request.setAttribute("mess", messList.get(0));
            TransUtil.forward("/register.jsp", request, response);
        } else {
            TransUtil.forward("/exception/unauthorized.html", request, response);
        }
    }
}
