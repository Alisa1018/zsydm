package cn.bmxt.entity;

import cn.bmxt.entity.common.Entity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class Doc extends Entity {
    private String doc_name; // 文档名称
    private String doc_uri; // 文档路径
    private long doc_upload_timestamp; // 文档上传时间
}
