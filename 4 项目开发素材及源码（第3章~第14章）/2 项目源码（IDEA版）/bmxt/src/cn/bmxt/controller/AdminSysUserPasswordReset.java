package cn.bmxt.controller;
import cn.bmxt.dao.AdminDao;
import cn.bmxt.dao.common.DaoFactory;
import cn.bmxt.util.EncryptUtil;
import cn.bmxt.util.TransUtil;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
@WebServlet("/admin/sys/user/password/reset")
public class AdminSysUserPasswordReset extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        this.doPost(request, response);
    }
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        long id = TransUtil.getLong("id", request);
        Map<String, Object> fieldMap = new HashMap<>();
        fieldMap.put("admin_password", EncryptUtil.SHA("000000"));
        AdminDao adminDao = (AdminDao) DaoFactory.getInstance("AdminDao");
        String mess = (adminDao.updateById(id, fieldMap) > 0) ? "* 提示：密码已重置为‘000000’！" : "* 提示：密码重置失败！";
        request.setAttribute("mess", mess);
        TransUtil.forward("/admin/sys/user/list", request, response);
    }
}