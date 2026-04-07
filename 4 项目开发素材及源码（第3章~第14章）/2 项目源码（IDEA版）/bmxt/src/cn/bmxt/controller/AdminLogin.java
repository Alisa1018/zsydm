package cn.bmxt.controller;

import cn.bmxt.dao.AdminDao;
import cn.bmxt.dao.LogDao;
import cn.bmxt.dao.common.DaoFactory;
import cn.bmxt.dao.impl.AdminDaoImpl;
import cn.bmxt.dao.impl.LogDaoImpl;
import cn.bmxt.entity.Admin;
import cn.bmxt.entity.Log;
import cn.bmxt.util.DatetimeUtil;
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

@WebServlet("/adminlogin")
public class AdminLogin extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        this.doPost(request, response);
    }
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Map<String, String> paras = TransUtil.getParameterMap(request);
        List<String> messList = Validator.parasValidate(paras);
        if (messList.size() == 0) { // 数据校验通过
            HttpSession session = request.getSession();
            String session_code = (String) session.getAttribute("code");
            if (paras.get("code").equals(session_code)) {
                AdminDao adminDao = (AdminDaoImpl) DaoFactory.getInstance("AdminDao");
                Admin admin = adminDao.findByUsernameAndPassword(paras.get("admin_username"), EncryptUtil.SHA(paras.get("admin_password")));
                if (admin != null) {
                    Log log = new Log();
                    log.setLog_username(admin.getAdmin_username());
                    log.setLog_group(admin.getAdmin_group());
                    log.setLog_ip(request.getRemoteAddr());
                    log.setLog_timestamp(DatetimeUtil.nowStamp());
                    LogDao logDao = (LogDaoImpl) DaoFactory.getInstance("LogDao");
                    if (logDao.save(log) > 0) { // 记录登录日志成功
                        session.setAttribute("admin", admin);
                        TransUtil.redirect("/admin/common/status/show", request, response);
                        return;
                    } else {
                        messList.add("* 提示：登录失败！");
                    }
                } else {
                    messList.add("* 提示：用户名或密码输入错误！");
                }
            } else {
                messList.add("* 提示：验证码不正确！");
            }
        }
        request.setAttribute("mess", messList.get(0));
        TransUtil.forward("/manage.jsp", request, response);
    }
}
