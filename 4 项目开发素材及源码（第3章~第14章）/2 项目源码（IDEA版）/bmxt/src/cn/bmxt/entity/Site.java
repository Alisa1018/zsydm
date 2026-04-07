package cn.bmxt.entity;

import cn.bmxt.entity.common.Entity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class Site extends Entity {
    private String site_school; // 学校名称
    private String site_name; // 系统名称
    private String site_test_name; // 考试名称
    private String site_location; // 地址
    private String site_zip_code; // 邮编
    private String site_contact; // 联系电话
    private String site_copy; // 版权备案信息
}