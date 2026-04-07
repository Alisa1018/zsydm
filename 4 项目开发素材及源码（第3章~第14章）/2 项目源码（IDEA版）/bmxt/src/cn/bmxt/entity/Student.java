package cn.bmxt.entity;

import cn.bmxt.entity.common.Entity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class Student extends Entity {
    private String student_username; // 考生用户名
    private String student_password; // 密码
    private String student_name; // 姓名
    private String student_sex; // 性别
    private String student_id_code; // 身份证号
    private String student_nation; // 民族

}
