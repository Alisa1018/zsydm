package cn.bmxt.entity;

import cn.bmxt.entity.common.Entity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class Grade extends Entity {

    private String enroll_exam_number; // 准考证号
    private String student_name; // 考生姓名
    private String major_name; //  报考专业
    private int grade_total; // 总成绩
    private String grade_note; // 备注
    private String enroll_note; // 录取信息

}
