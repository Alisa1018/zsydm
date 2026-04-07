package cn.bmxt.entity;

import cn.bmxt.entity.common.Entity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class Admin extends Entity {
    private String admin_username; // 管理员用户名
    private String admin_name; // 管理员姓名
    private String admin_password; // 管理员密码
    private String admin_group; // 用户组
}
