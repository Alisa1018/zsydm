package cn.bmxt.dao.impl;

import cn.bmxt.dao.LogDao;
import cn.bmxt.dao.common.impl.BaseDaoImpl;
import cn.bmxt.entity.Log;

import java.util.List;


public class LogDaoImpl extends BaseDaoImpl<Log> implements LogDao {
    public List<Log> findRecent(String username, String group, int count) {
        return findAllBySql("select * from log where log_username=? and log_group=? order by id desc limit ?", username, group, count);
    }
}
