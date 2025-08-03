package com.xxqqyy.domain.entity;
import java.util.Date;
import java.io.Serializable;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
/**
 * 商品分类表(Category)表实体类
 *
 * @author makejava
 * @since 2025-07-09 14:30:08
 */
@SuppressWarnings("serial")
@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName("category")
public class Category {
    //分类ID
    @TableId
    private Long id;
    //分类名称
    private String name;
    //创建时间
    @TableField(fill = FieldFill.INSERT)
    private Date createdAt;
    //更新时间
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private Date updatedAt;
}
