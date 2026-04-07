package cn.bmxt.controller;

import cn.bmxt.dao.AdminDao;
import cn.bmxt.dao.common.DaoFactory;
import cn.bmxt.entity.Admin;
import cn.bmxt.util.EncryptUtil;
import cn.bmxt.util.TransUtil;
import cn.bmxt.validation.Validator;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;
import java.util.Map;

@WebServlet("/admin/common/password/modify")
public class AdminCommonPasswordModify extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        this.doPost(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        Admin admin = (Admin) session.getAttribute("admin");
        Map<String, String> paras = TransUtil.getParameterMap(request);
        List<String> messList = Validator.parasValidate(paras);
        if (messList.size() == 0) {
            if (paras.get("new_password").equals(paras.get("confirm_password"))) {
                AdminDao adminDao = (AdminDao) DaoFactory.getInstance("AdminDao");
                if (adminDao.findByUsernameAndPassword(admin.getAdmin_username(), EncryptUtil.SHA(paras.get("admin_password"))) != null) {
                    if (adminDao.updatePassword(admin.getAdmin_username(), EncryptUtil.SHA(paras.get("new_password"))) > 0) {
                        request.setAttribute("mess", "* 提示：密码修改成功，请您重新登录！");
                        TransUtil.forward("/manage.jsp", request, response);
                        return;
                    } else {
                        messList.add("* 提示：密码修改失败！");
                    }
                } else {
                    messList.add("* 提示：旧密码输入错误！");
                }
            } else {
                messList.add("* 提示：两次输入的密码不一致，请重输！");
            }
        }
        request.setAttribute("mess", messList.get(0));
        TransUtil.forward("/admin/common/password.jsp", request, response);
    }
}
