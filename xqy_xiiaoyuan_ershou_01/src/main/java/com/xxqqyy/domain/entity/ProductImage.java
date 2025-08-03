package com.xxqqyy.domain.entity;
import java.io.Serializable;

import com.baomidou.mybatisplus.annotation.TableLogic;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
/**
 * 商品图片表（多图）(ProductImage)表实体类
 *
 * @author makejava
 * @since 2025-07-09 14:31:08
 */
@SuppressWarnings("serial")
@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName("product_image")
public class ProductImage {
    //图片ID
    @TableId
    private Long id;
    //商品ID
    private Long productId;
    //图片URL地址
    private String imageUrl;
    //排序顺序
    private Integer sortOrder;
    @TableLogic
    private Integer isDeleted;
}
