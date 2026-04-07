package cn.bmxt.dao;

import cn.bmxt.dao.common.BaseDao;
import cn.bmxt.entity.Student;

import java.util.List;


public interface StudentDao extends BaseDao<Student> {
    public Student findByUsernameAndPassword(String student_username, String student_password);
    public int updatePassword(String student_username, String new_password);
    public List<Student> findLikeUsernameAndIdCode(String student_username, String student_id_code);
}
