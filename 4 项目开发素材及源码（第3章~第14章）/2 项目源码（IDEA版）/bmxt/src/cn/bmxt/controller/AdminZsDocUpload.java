package cn.bmxt.controller;

import cn.bmxt.dao.DocDao;
import cn.bmxt.dao.common.DaoFactory;
import cn.bmxt.entity.Doc;
import cn.bmxt.entity.Phase;
import cn.bmxt.util.DatetimeUtil;
import cn.bmxt.util.TransUtil;

import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/admin/zs/doc/upload")
@MultipartConfig
public class AdminZsDocUpload extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        this.doPost(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        ServletContext sc = request.getServletContext();
        Phase currentPhase = (Phase) sc.getAttribute("currentPhase");
        if (currentPhase.getPhase_number() == 1) {
            String uploadMess = "";
            String fileName = TransUtil.getFileName("file", request);
            if ("pdf".equalsIgnoreCase(TransUtil.getFileExt(fileName))){
                int result = 0;
                try {
                    TransUtil.saveFile("file", "/assets/upload/common/", request);
                    Doc doc = new Doc(fileName, "/assets/upload/common/" + fileName, DatetimeUtil.nowStamp());
                    DocDao docDao = (DocDao) DaoFactory.getInstance("DocDao");
                    result = docDao.save(doc);
                } catch (IOException | ServletException e) {
                    e.printStackTrace();
                }
                uploadMess = (result == 0) ? "* 提示：文件上传失败！" : "* 提示：文件上传成功！";
            } else {
                uploadMess = "* 提示：上传的文件格式不正确！";
            }
            request.setAttribute("uploadMess", uploadMess);
            TransUtil.forward("/admin/zs/doc/list", request, response);
        } else {
            TransUtil.forward("/exception/unauthorized.html", request, response);
        }
    }
}
