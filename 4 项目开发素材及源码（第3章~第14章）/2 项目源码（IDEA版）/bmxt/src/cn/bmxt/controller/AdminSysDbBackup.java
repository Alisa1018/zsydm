package cn.bmxt.controller;

import cn.bmxt.util.DatetimeUtil;
import cn.bmxt.util.TransUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/admin/sys/db/backup")
public class AdminSysDbBackup extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        this.doPost(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String filePath = TransUtil.getRealPath("/assets/upload/file/", request);
        String sqlFileName = "bmxt_" + DatetimeUtil.stamp2ds(DatetimeUtil.nowStamp(),
                "yyyy_MM_dd_HH_mm_ss")+ ".sql";
        String os_name = System.getProperty("os.name");
        boolean isWinOs = os_name.toLowerCase().startsWith("win");
        String c1 = isWinOs ? "cmd" : "/bin/sh";
        String c2 = isWinOs ? "/c" : "-c";
        String cmd = "mysqldump -hlocalhost -uroot -proot bmxt > " + filePath + sqlFileName;
        String backupMess = "";
        try {
            Process process = Runtime.getRuntime().exec(new String[]{c1, c2, cmd});
            process.waitFor();
        } catch (Exception e) {
            backupMess = "* 提示：数据库备份失败！";
            e.printStackTrace();
        }
        String downloadUri = "".equals(backupMess) ? "/assets/upload/file/" + sqlFileName : "";
        request.setAttribute("backupMess", "".equals(backupMess) ? "* 提示：数据库备份成功，请下载保存备份文件！" :
                backupMess);
        request.setAttribute("downloadUri", downloadUri);
        TransUtil.forward("/admin/sys/db.jsp", request, response);
    }
}
