package cn.bmxt.entity;

import cn.bmxt.entity.common.Entity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class Major extends Entity {

    private String major_name; // 报考专业名称
    private int major_plan_number; // 计划招生数
}
