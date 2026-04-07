package cn.bmxt.controller;

import cn.bmxt.dao.AdminDao;
import cn.bmxt.dao.common.DaoFactory;
import cn.bmxt.entity.Admin;
import cn.bmxt.util.TransUtil;
import cn.bmxt.validation.Validator;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;
import java.util.Map;

@WebServlet("/admin/sys/user/add")
public class AdminSysUserAdd extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        this.doPost(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Map<String, String> paras = TransUtil.getParameterMap(request);
        List<String> messList = Validator.parasValidate(paras);
        if (messList.size() == 0) { // 数据校验通过
            AdminDao adminDao = (AdminDao) DaoFactory.getInstance("AdminDao");
            Admin admin = adminDao.findOneByField("admin_username", paras.get("admin_username"));
            if (admin == null) {
                if (adminDao.save(TransUtil.getEntityFieldMap(Admin.class, paras)) > 0) {
                    messList.add("* 提示：用户添加成功！");
                } else {
                    messList.add("* 提示：用户添加失败！");
                }
            } else {
                messList.add("* 提示：用户名 " + paras.get("admin_username") + " 已存在！");
            }
        }
        request.setAttribute("addMess", messList.get(0));
        TransUtil.forward("/admin/sys/user/list", request, response);

    }
}
