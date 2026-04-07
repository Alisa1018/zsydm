package cn.bmxt.listener;

import cn.bmxt.dao.CourseDao;
import cn.bmxt.dao.MajorDao;
import cn.bmxt.dao.PhaseDao;
import cn.bmxt.dao.SiteDao;
import cn.bmxt.dao.common.DaoFactory;
import cn.bmxt.dao.impl.CourseDaoImpl;
import cn.bmxt.dao.impl.MajorDaoImpl;
import cn.bmxt.dao.impl.PhaseDaoImpl;
import cn.bmxt.dao.impl.SiteDaoImpl;

import javax.servlet.ServletContext;
import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;

@WebListener
public class MyServletContextListener implements ServletContextListener {
    public void contextInitialized(ServletContextEvent sce) {
        SiteDao siteDao = (SiteDaoImpl) DaoFactory.getInstance("SiteDao");
        PhaseDao phaseDao = (PhaseDaoImpl) DaoFactory.getInstance("PhaseDao");
        MajorDao majorDao = (MajorDaoImpl) DaoFactory.getInstance("MajorDao");
        CourseDao courseDao = (CourseDaoImpl) DaoFactory.getInstance("CourseDao");
        ServletContext sc = sce.getServletContext(); // 获取应用环境对象ServletContext
        sc.setAttribute("site", siteDao.findOneById(1)); // 读取站点信息site并保存至application作用域
        sc.setAttribute("phases", phaseDao.findAll());
        sc.setAttribute("currentPhase", phaseDao.findOneByField("phase_is_current", 1));
        sc.setAttribute("majors", majorDao.findAll());
        sc.setAttribute("courses", courseDao.findAll());
        sc.setAttribute("root", sc.getContextPath()); // 站点的环境路径（项目路径）并保存至application作用域
    }
}
