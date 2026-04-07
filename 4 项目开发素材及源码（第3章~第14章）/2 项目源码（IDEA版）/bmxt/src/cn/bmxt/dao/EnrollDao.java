package cn.bmxt.dao;

import cn.bmxt.dao.common.BaseDao;
import cn.bmxt.entity.Enroll;
import cn.bmxt.entity.common.Page;

import java.util.List;
import java.util.Map;


public interface EnrollDao extends BaseDao<Enroll> {
    public long confirmCount();
    public Page<Map<String, Object>> findOnePageEnrolls(int number, int size, String major_name, int enroll_confirm);

    public long confirmedCountOfMajor(String major_name);
    public long cardCountOfMajor(String major_name);
    public String findMaxRoomNumberOfMajor(String major_name);
    public String findMinRoomNumberOfMajor(String major_name);
    public long countLastRoomOfMajor(String major_name);
    public List<Enroll> findConfirmedByMajor(String major_name);


    public List<Map<String, Object>> findRoomLocations();
    public int updateRoomLocation(String enroll_room_number, String enroll_room_location);
    public int signIn(String enroll_exam_number, long enroll_sign_timestamp);
}
