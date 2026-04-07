package cn.bmxt.entity;

import cn.bmxt.entity.common.Entity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class Log extends Entity {

    private String log_username; // 用户登录名
    private String log_group; // 用户组
    private String log_ip; // 登录ip
    private long log_timestamp; // 登录时间点
}
