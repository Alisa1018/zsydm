package cn.bmxt.dao;

import cn.bmxt.dao.common.BaseDao;
import cn.bmxt.entity.Log;

import java.util.List;


public interface LogDao extends BaseDao<Log> {
    public List<Log> findRecent(String username, String group, int count);
}
