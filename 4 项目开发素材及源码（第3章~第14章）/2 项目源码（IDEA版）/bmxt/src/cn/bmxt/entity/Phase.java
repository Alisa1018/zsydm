package cn.bmxt.entity;

import cn.bmxt.entity.common.Entity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class Phase extends Entity {
    private int phase_number; // 阶段编号
    private String phase_name; // 阶段名称
    private String phase_description; // 阶段描述
    private int phase_is_current; // 是否当前阶段
}
