package cn.bmxt.entity;

import cn.bmxt.entity.common.Entity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class Course extends Entity {
    private String course_name; // 考试科目名称
    private String major_name; // 隶属专业名称
    private long course_start_timestamp; // 考试开始时间点
    private long course_end_timestamp; // 考试结束时间点
}
