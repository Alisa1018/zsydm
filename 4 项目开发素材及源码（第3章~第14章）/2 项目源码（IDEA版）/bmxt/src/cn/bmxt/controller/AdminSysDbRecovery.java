package cn.bmxt.controller;

import cn.bmxt.util.TransUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/admin/sys/db/recovery")
@MultipartConfig
public class AdminSysDbRecovery extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        this.doPost(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String recoveryMess = "";
        String fileName = TransUtil.getFileName("file", request);
        if ("sql".equalsIgnoreCase(TransUtil.getFileExt(fileName))) {
            try {
                TransUtil.saveFile("file", "/assets/upload/file/", request);
                String filePath = TransUtil.getRealPath("/assets/upload/file/", request);
                String os_name = System.getProperty("os.name");
                boolean isWinOs = os_name.toLowerCase().startsWith("win");
                String c1 = isWinOs ? "cmd" : "/bin/sh";
                String c2 = isWinOs ? "/c" : "-c";
                String cmd = "mysql -hlocalhost -uroot -proot bmxt2 < " + filePath + fileName;
                Process process = Runtime.getRuntime().exec(new String[]{c1, c2, cmd});
                process.waitFor();
                recoveryMess = "* 提示：数据库恢复成功！";
            } catch (Exception e) {
                recoveryMess = "* 提示：数据库恢复失败！";
                e.printStackTrace();
            }
        } else {
            recoveryMess = "* 提示：上传的文件格式不正确！";
        }
        request.setAttribute("recoveryMess", recoveryMess);
        TransUtil.forward("/admin/sys/db.jsp", request, response);
    }
}
