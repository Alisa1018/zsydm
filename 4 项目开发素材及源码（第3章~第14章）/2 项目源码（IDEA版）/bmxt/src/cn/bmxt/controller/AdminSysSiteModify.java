package cn.bmxt.controller;

import cn.bmxt.dao.SiteDao;
import cn.bmxt.dao.common.DaoFactory;
import cn.bmxt.entity.Phase;
import cn.bmxt.entity.Site;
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

@WebServlet("/admin/sys/site/modify")
public class AdminSysSiteModify extends HttpServlet {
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
                SiteDao siteDao = (SiteDao) DaoFactory.getInstance("SiteDao");
                if (siteDao.updateById(1, TransUtil.getEntityFieldMap(Site.class, request)) > 0) {
                    sc.setAttribute("site", siteDao.findOneById(1));
                    messList.add("* 提示：站点信息修改成功！");
                } else {
                    messList.add("* 提示：站点信息修改失败！");
                }
            }
            request.setAttribute("mess", messList.get(0));
            TransUtil.forward("/admin/sys/site.jsp", request, response);
        } else {
            TransUtil.forward("/exception/unauthorized.html", request, response);
        }
    }
}
