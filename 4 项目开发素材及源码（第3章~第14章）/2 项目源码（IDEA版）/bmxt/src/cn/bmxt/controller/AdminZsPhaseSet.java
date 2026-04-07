package cn.bmxt.controller;

import cn.bmxt.dao.PhaseDao;
import cn.bmxt.dao.common.DaoFactory;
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

@WebServlet("/admin/zs/phase/set")
public class AdminZsPhaseSet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        this.doPost(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        Map<String, String> paras = TransUtil.getParameterMap(request);
        List<String> messList = Validator.parasValidate(paras);
        if (messList.size() == 0) {
            PhaseDao phaseDao = (PhaseDao) DaoFactory.getInstance("PhaseDao");
            if (phaseDao.phaseSet(TransUtil.getInt("phase_number", request))) {
                messList.add("* 提示：阶段设置成功！");
                ServletContext sc = request.getServletContext();
                sc.setAttribute("phases", phaseDao.findAll());
                sc.setAttribute("currentPhase", phaseDao.findOneByField("phase_is_current", 1));
            }else{
                messList.add("* 提示：阶段设置失败！");
            }
        }
        request.setAttribute("mess", messList.get(0));
        TransUtil.forward("/admin/zs/phase.jsp", request, response);
    }
}
