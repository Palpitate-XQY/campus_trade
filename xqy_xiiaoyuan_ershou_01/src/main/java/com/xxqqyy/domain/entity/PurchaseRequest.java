package com.xxqqyy.domain.entity;
import java.util.Date;
import java.io.Serializable;

import com.baomidou.mybatisplus.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 求购信息表(PurchaseRequest)表实体类
 *
 * @author makejava
 * @since 2025-07-09 14:31:08
 */
@SuppressWarnings("serial")
@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName("purchase_request")
public class PurchaseRequest {
    //求购ID
    @TableId
    private Long id;
    //求购标题
    private String title;
    //求购描述
    private String description;
    //求购用户ID
    private Long requesterId;
    //期望价格
    private Double price;
    //状态：open开放 / closed关闭
    private String status;
    //所属校区ID
    private Long campusId;
    //发布时间
    @TableField(fill = FieldFill.INSERT)
    private Date createdAt;
    //更新时间
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private Date updatedAt;

    @TableLogic
    private Integer isDeleted;
}
