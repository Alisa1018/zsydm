package cn.bmxt.dao.impl;
import cn.bmxt.dao.AdminDao;
import cn.bmxt.dao.common.impl.BaseDaoImpl;
import cn.bmxt.entity.Admin;
public class AdminDaoImpl extends BaseDaoImpl<Admin> implements AdminDao {
    public Admin findByUsernameAndPassword(String admin_username, String admin_password) {
        return findOneBySql("select * from admin where admin_username=? and admin_password=?", admin_username, admin_password);
    }

    public int updatePassword(String admin_username, String new_password) {
        return updateBySql("update admin set admin_password=? where admin_username=?", new_password, admin_username);
    }
}
