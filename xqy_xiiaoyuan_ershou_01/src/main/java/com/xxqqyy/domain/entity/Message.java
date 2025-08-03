package com.xxqqyy.domain.entity;
import java.util.Date;
import java.io.Serializable;

import com.baomidou.mybatisplus.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 商品留言评论表(Message)表实体类
 *
 * @author makejava
 * @since 2025-07-09 14:30:41
 */
@SuppressWarnings("serial")
@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName("message")
public class Message {
    //留言ID
    @TableId
    private Long id;
    //关联商品ID
    private Long productId;
    //留言用户ID
    private Long senderId;
    //留言内容
    private String content;
    //回复的留言ID
    private Long replyTo;
    //留言时间
    @TableField(fill = FieldFill.INSERT)
    private Date createdAt;
    @TableLogic
    private Integer isDeleted;
}
