package cn.bmxt.entity;

import cn.bmxt.entity.common.Entity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class Enroll extends Entity {
    private String student_username; // 考生用户名
    private String major_name; // 报考专业
    private String enroll_school; // 毕业院校
    private String enroll_graduate_year; // 毕业年份
    private String enroll_contact; // 联系电话
    private String enroll_zip_code; // 邮政编码
    private String enroll_address; // 收信地址
    private String enroll_receiver; // 接收人
    private String enroll_photo; // 图片
    private int enroll_confirm; // 确认状态
    private String admin_username; // 确认用户
    private String enroll_exam_number; // 准考证号
    private String enroll_room_number; // 考场编号
    private String enroll_room_location; // 考场位置
    private String enroll_seat_number; // 座位号
    private long enroll_sign_timestamp; // 考试签到时间

}
