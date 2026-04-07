package cn.bmxt.dao;

import cn.bmxt.dao.common.BaseDao;
import cn.bmxt.entity.Admin;

public interface AdminDao extends BaseDao<Admin> {
    public Admin findByUsernameAndPassword(String admin_username, String admin_password);
    public int updatePassword(String admin_username, String new_password);
}
