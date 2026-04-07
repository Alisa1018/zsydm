package cn.bmxt.dao.impl;

import cn.bmxt.dao.StudentDao;
import cn.bmxt.dao.common.impl.BaseDaoImpl;
import cn.bmxt.entity.Student;

import java.util.List;

public class StudentDaoImpl extends BaseDaoImpl<Student> implements StudentDao {
    public Student findByUsernameAndPassword(String student_username, String student_password) {
        return findOneBySql("select * from student where student_username=? and student_password=?", student_username, student_password);
    }
    public int updatePassword(String student_username, String new_password) {
        return updateBySql("update student set student_password=? where student_username=?", new_password, student_username);
    }

    public List<Student> findLikeUsernameAndIdCode(String student_username, String student_id_code) {
        return findAllBySql("select * from student where student_username like ? and student_id_code like ? limit 10", "%" + student_username + "%", "%" + student_id_code + "%");
    }
}
