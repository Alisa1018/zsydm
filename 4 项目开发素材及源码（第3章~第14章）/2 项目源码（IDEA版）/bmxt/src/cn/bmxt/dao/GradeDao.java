package cn.bmxt.dao;

import cn.bmxt.dao.common.BaseDao;
import cn.bmxt.entity.Grade;
import cn.bmxt.entity.common.Page;



public interface GradeDao extends BaseDao<Grade> {
    public int clear();
    public Page<Grade> findOnePageGrades(int number, int size, String major_name, String enroll_note);
}
