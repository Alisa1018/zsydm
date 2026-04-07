package cn.bmxt.controller;

import cn.bmxt.dao.MajorDao;
import cn.bmxt.dao.common.DaoFactory;
import cn.bmxt.entity.Major;
import cn.bmxt.entity.Phase;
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

@WebServlet("/admin/zs/major/add")
public class AdminZsMajorAdd extends HttpServlet {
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
                MajorDao majorDao = (MajorDao) DaoFactory.getInstance("MajorDao");
                Major major = majorDao.findOneByField("major_name", paras.get("major_name"));
                if (major == null) {
                    if (majorDao.save(TransUtil.getEntityFieldMap(Major.class, paras)) > 0) {
                        sc.setAttribute("majors", majorDao.findAll());
                        messList.add("* 提示：专业添加成功！");
                    } else {
                        messList.add("* 提示：专业添加失败！");
                    }
                } else {
                    messList.add("* 提示：专业名称 " + paras.get("major_name") + " 已存在！");
                }
            }
            request.setAttribute("addMess", messList.get(0));
            TransUtil.forward("/admin/zs/major.jsp", request, response);
        } else {
            TransUtil.forward("/exception/unauthorized.html", request, response);
        }




    }
}
