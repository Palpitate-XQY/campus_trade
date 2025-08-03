package com.xxqqyy.domain.entity;
import java.util.Date;
import java.io.Serializable;

import com.baomidou.mybatisplus.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 系统通知表(Notification)表实体类
 *
 * @author makejava
 * @since 2025-07-09 14:30:51
 */
@SuppressWarnings("serial")
@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName("notification")
public class Notification {
    //通知ID
    @TableId
    private Long id;
    //接收用户ID
    private Long userId;
    //通知类型
    private String type;
    //通知内容
    private String content;
    //是否已读
    private Integer isRead;
    //通知创建时间
    @TableField(fill = FieldFill.INSERT)
    private Date createdAt;

    @TableLogic
    private Integer isDeleted;
}
