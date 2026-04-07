package cn.bmxt.controller;

import cn.bmxt.dao.GradeDao;
import cn.bmxt.dao.common.DaoFactory;
import cn.bmxt.entity.Grade;
import cn.bmxt.entity.Phase;
import cn.bmxt.util.POIUtil;
import cn.bmxt.util.TransUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/admin/zs/grade/import")
@MultipartConfig
public class AdminZsGradeImport extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        this.doPost(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Phase currentPhase = (Phase) request.getServletContext().getAttribute("currentPhase");
        if (currentPhase.getPhase_number() == 6) {
            String mess = "";
            String fileName = TransUtil.getFileName("file", request);
            if ("xlsx".equalsIgnoreCase(TransUtil.getFileExt(fileName))){
                try {
                    TransUtil.saveFile("file", "/assets/upload/file/", request);
                    GradeDao gradeDao = (GradeDao) DaoFactory.getInstance("GradeDao");
                    gradeDao.clear();
                    mess = POIUtil.importDataFromXLSX(
                            TransUtil.getRealPath("/assets/upload/file/", request) + fileName, Grade.class);
                } catch (IOException | ServletException e) {
                    mess = "* 提示：文件上传失败！";
                    e.printStackTrace();
                }
                mess = ("".equals(mess)) ? "* 提示：文件上传导入成功，请到“成绩与录取查询”功能页面查看！" : mess;
            } else {
                mess = "* 提示：上传的文件格式不正确！";
            }
            request.setAttribute("mess", mess);
            TransUtil.forward("/admin/zs/import.jsp", request, response);
        } else {
            TransUtil.forward("/exception/unauthorized.html", request, response);
        }
    }
}
