package cn.bmxt.dao.impl;

import cn.bmxt.dao.GradeDao;
import cn.bmxt.dao.common.impl.BaseDaoImpl;
import cn.bmxt.entity.Grade;
import cn.bmxt.entity.common.Page;


public class GradeDaoImpl extends BaseDaoImpl<Grade> implements GradeDao {
    public int clear() {
        return deleteBySql("delete from grade");
    }

    public Page<Grade> findOnePageGrades(int number, int size, String major_name, String enroll_note) {
        String major_name_cond = "".equals(major_name) ? "<>" : "=";
        String enroll_note_cond = "".equals(enroll_note) ? "<>" : "=";
        String sql = "select * from grade where major_name " + major_name_cond + "? and enroll_note " + enroll_note_cond + "?";
        return findOnePageBySql(number, size, sql, major_name, enroll_note);
    }
}
