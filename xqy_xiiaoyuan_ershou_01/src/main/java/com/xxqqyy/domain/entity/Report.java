package com.xxqqyy.domain.entity;
import java.util.Date;
import java.io.Serializable;

import com.baomidou.mybatisplus.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 举报信息表(Report)表实体类
 *
 * @author makejava
 * @since 2025-07-09 14:31:08
 */
@SuppressWarnings("serial")
@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName("report")
public class Report {
    //举报ID
    @TableId
    private Long id;
    //举报用户ID
    private Long reporterId;
    //举报的商品ID
    private Long productId;
    //举报的留言ID
    private Long messageId;
    //举报理由
    private String reason;
    //状态
    private String status;
    //举报时间
    @TableField(fill = FieldFill.INSERT)
    private Date createdAt;
    @TableLogic
    private Integer isDeleted;
}
