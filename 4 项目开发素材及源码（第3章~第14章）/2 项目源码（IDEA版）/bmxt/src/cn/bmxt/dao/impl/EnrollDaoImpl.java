package cn.bmxt.dao.impl;

import cn.bmxt.dao.EnrollDao;
import cn.bmxt.dao.common.impl.BaseDaoImpl;
import cn.bmxt.entity.Enroll;
import cn.bmxt.entity.common.Page;
import cn.bmxt.util.DbUtil;

import java.util.List;
import java.util.Map;


public class EnrollDaoImpl extends BaseDaoImpl<Enroll> implements EnrollDao {

    public long confirmCount() {
        return count("select * from enroll where enroll_confirm=1");
    }

    public Page<Map<String, Object>> findOnePageEnrolls(int number, int size,
                                                        String major_name, int enroll_confirm) {
        String major_name_cond = "".equals(major_name) ? "<>" : "=";
        String enroll_confirm_cond = enroll_confirm == 2 ? "<>" : "=";
        String sql = "select student.student_name, student.student_id_code,enroll.* " +
                "from enroll,student " +
                "where enroll.student_username=student.student_username and " +
                "major_name " + major_name_cond + "? and " +
                "enroll_confirm " + enroll_confirm_cond + "?";
        return findOnePageMapListBySql(number, size, sql, major_name, enroll_confirm);
    }


    //
    public long confirmedCountOfMajor(String major_name) {
        return count("select * from enroll where enroll_confirm=1 and major_name=?", major_name);
    }
//
    public long cardCountOfMajor(String major_name) {
        return count("select * from enroll where enroll_exam_number<>'' and major_name=?", major_name);
    }
//
    public String findMaxRoomNumberOfMajor(String major_name) {
        String result = DbUtil.queryScalar("select enroll_room_number from enroll " +
                "where enroll_room_number<>'' and major_name=? " +
                "order by enroll_room_number desc limit 1", major_name);
        return result == null ? "" : result;
    }
//
    public String findMinRoomNumberOfMajor(String major_name) {
        String result = DbUtil.queryScalar("select enroll_room_number from enroll " +
                "where enroll_room_number<>'' and major_name=? " +
                "order by enroll_room_number asc limit 1", major_name);
        return result == null ? "" : result;
    }
//
    public long countLastRoomOfMajor(String major_name) {
        String lastRoomNumber = findMaxRoomNumberOfMajor(major_name);
        return  "".equals(lastRoomNumber) ? 0 : count("select * from enroll " +
                "where enroll_room_number=?", lastRoomNumber);
    }
//
    public List<Enroll> findConfirmedByMajor(String major_name) {
        return findAllBySql("select * from enroll " +
                "where major_name=? and enroll_confirm=1", major_name);
    }




    public List<Map<String, Object>> findRoomLocations() {
        return findMapListBySql("select enroll_room_number, enroll_room_location, count(enroll_room_number) as room_count " +
                "from enroll where enroll_room_number<>'' " +
                "group by enroll_room_number,enroll_room_location");
    }

    public int updateRoomLocation(String enroll_room_number, String enroll_room_location) {
        return updateBySql("update enroll set enroll_room_location=? " +
                "where enroll_room_number=?", enroll_room_location, enroll_room_number);
    }





    public int signIn(String enroll_exam_number, long enroll_sign_timestamp) {
        return updateBySql("update enroll set enroll_sign_timestamp=? where enroll_exam_number=?", enroll_sign_timestamp, enroll_exam_number);
    }

}
