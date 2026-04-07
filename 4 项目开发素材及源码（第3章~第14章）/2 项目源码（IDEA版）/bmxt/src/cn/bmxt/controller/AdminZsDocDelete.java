package cn.bmxt.controller;

import cn.bmxt.dao.DocDao;
import cn.bmxt.dao.common.DaoFactory;
import cn.bmxt.entity.Doc;
import cn.bmxt.entity.Phase;
import cn.bmxt.util.TransUtil;

import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.File;
import java.io.IOException;

@WebServlet("/admin/zs/doc/delete")
public class AdminZsDocDelete extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        this.doPost(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        ServletContext sc = request.getServletContext();
        Phase currentPhase = (Phase) sc.getAttribute("currentPhase");
        if (currentPhase.getPhase_number() == 1) {
            String mess = "";
            DocDao docDao = (DocDao) DaoFactory.getInstance("DocDao");
            long id = TransUtil.getLong("id", request);
            Doc doc = docDao.findOneById(id);
            mess = docDao.deleteById(id) > 0 ? "* 提示：文件删除成功！" : "* 提示：文件删除失败！";
            new File(TransUtil.getRealPath(doc.getDoc_uri(),request)).delete();
            request.setAttribute("mess", mess);
            TransUtil.forward("/admin/zs/doc/list", request, response);
        } else {
            TransUtil.forward("/exception/unauthorized.html", request, response);
        }
    }

}
