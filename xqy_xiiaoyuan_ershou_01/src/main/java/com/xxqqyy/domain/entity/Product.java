package com.xxqqyy.domain.entity;
import java.util.Date;
import java.io.Serializable;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 商品信息表(Product)表实体类
 *
 * @author makejava
 * @since 2025-07-09 14:31:08
 */
@SuppressWarnings("serial")
@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName("product")
public class Product {
    //商品ID
    @TableId
    private Long id;
    //商品标题
    private String title;
    //商品描述
    private String description;
    //商品价格
    private Double price;
    //发布人用户ID
    private Long sellerId;
    //状态：available在售 / sold已售
    private String status;
    //所属校区ID
    private Long campusId;
    //发布时间
    @TableField(fill = FieldFill.INSERT)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "Shanghai")
    private Date createdAt;
    //更新时间
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private Date updatedAt;
    @TableLogic
    private Integer isDeleted;
}
