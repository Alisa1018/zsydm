package cn.bmxt.util;

import cn.bmxt.dao.EnrollDao;
import cn.bmxt.dao.SiteDao;
import cn.bmxt.dao.common.DaoFactory;
import cn.bmxt.dao.impl.SiteDaoImpl;
import cn.bmxt.entity.*;
import org.junit.Test;
import java.sql.*;


public class JunitTest {

    @Test
    public void testR(){
        EnrollDao enrollDao = (EnrollDao) DaoFactory.getInstance("EnrollDao");
        System.out.println(enrollDao.findOneByField("student_username", "student_11"));
    }

    @Test
    public void testDaoFactory() {
        SiteDao siteDao = (SiteDaoImpl) DaoFactory.getInstance("SiteDao");
        SiteDao siteDao2 = (SiteDaoImpl) DaoFactory.getInstance("SiteDao");
        System.out.println("siteDao = " + siteDao);
        System.out.println("siteDao2 = " + siteDao2);
    }


    @Test
    public void testSiteDaoImpl() {
        SiteDao siteDao = new SiteDaoImpl();
        System.out.println(siteDao.findOneById(1));
        System.out.println(siteDao.findMapBySql("select site_school, site_name from site where id=?", 1));
    }

    @Test
    public void testEncrypt() {
        System.out.println(EncryptUtil.SHA("000000"));
    }


    @Test
    public void testQuery() throws ClassNotFoundException, SQLException {
        String driver = "com.mysql.jdbc.Driver";
        String url = "jdbc:mysql://localhost:3306/bmxt?useUnicode=true&characterEncoding=utf8";
        String username = "root";
        String password = "root";
        Class.forName(driver);
        Connection conn = DriverManager.getConnection(url, username, password);
        System.out.println("conn = " + conn); // 打印测试获取的数据库连接对象
        PreparedStatement ps = conn.prepareStatement("select * from phase where phase_number=?");
        ps.setInt(1, 1);
        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            Phase phase = new Phase();
            phase.setId(rs.getLong("id"));
            phase.setPhase_number(rs.getInt("phase_number"));
            phase.setPhase_name(rs.getString("phase_name"));
            phase.setPhase_description(rs.getString("phase_description"));
            phase.setPhase_is_current(rs.getInt("phase_is_current"));
            System.out.println("phase = " + phase);
        }
        rs.close();
        ps.close();
        conn.close();
    }

}
