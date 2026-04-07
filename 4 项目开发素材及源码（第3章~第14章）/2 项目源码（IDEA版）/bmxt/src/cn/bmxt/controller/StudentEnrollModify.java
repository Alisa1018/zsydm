package cn.bmxt.controller;

import cn.bmxt.dao.EnrollDao;
import cn.bmxt.dao.common.DaoFactory;
import cn.bmxt.entity.Enroll;
import cn.bmxt.entity.Phase;
import cn.bmxt.entity.Student;
import cn.bmxt.util.TransUtil;
import cn.bmxt.validation.Validator;

import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;
import java.util.Map;

@WebServlet("/student/enroll/modify")
@MultipartConfig
public class StudentEnrollModify extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        this.doPost(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Phase currentPhase = (Phase) request.getServletContext().getAttribute("currentPhase");
        Student student = (Student) request.getSession().getAttribute("student");
        String student_username = student.getStudent_username();
        EnrollDao enrollDao = (EnrollDao) DaoFactory.getInstance("EnrollDao");
        Enroll enroll = enrollDao.findOneByField("student_username", student_username);
        if (currentPhase.getPhase_number() == 2 || (currentPhase.getPhase_number() == 3 &&
                enroll != null && enroll.getEnroll_confirm() == 0)) {
            Map<String, String> paras = TransUtil.getParameterMap(request);
            List<String> messList = Validator.parasValidate(paras);
            if (messList.size() == 0) { // 数据校验通过
                String photoName = TransUtil.getFileName("enroll_photo", request);
                if ("".equals(photoName) || "jpg".equalsIgnoreCase(TransUtil.getFileExt(photoName))) {
                    int result = 0;
                    if ("".equals(photoName)) {
                        result = enrollDao.updateById(enroll.getId(), TransUtil.getEntityFieldMap(Enroll.class, paras));
                    } else {
                        //try {
                            TransUtil.saveFile("enroll_photo", "/assets/upload/file/",
                                    student_username + ".jpg", request);
                            paras.put("enroll_photo", "/assets/upload/file/" + student_username + ".jpg");
                            result = enrollDao.updateById(enroll.getId(), TransUtil.getEntityFieldMap(Enroll.class, paras));
                        //} catch (IOException | ServletException e) {
                        //    e.printStackTrace();
                        //}
                    }
                    messList.add(result > 0 ? "* 提示：修改报名信息成功！" : "* 提示：修改报名信息失败！");
                } else {
                    messList.add("* 提示：上传的照片格式不正确！");
                }
            }
            request.setAttribute("paras", paras);
            request.setAttribute("mess", messList.get(0));
            TransUtil.forward("/student/enroll/show", request, response);
        } else {
            TransUtil.forward("/exception/unauthorized.html", request, response);
        }
    }
}
