package com.xxqqyy.domain.entity;
import java.io.Serializable;

import com.baomidou.mybatisplus.annotation.TableLogic;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
/**
 * 商品与标签关联表(ProductTag)表实体类
 *
 * @author makejava
 * @since 2025-07-09 14:31:08
 */
@SuppressWarnings("serial")
@Data

@NoArgsConstructor
@TableName("product_tag")
public class ProductTag {
    //商品ID
    @TableId
    private Long productId;
    //标签ID

    private Long tagId;

    public ProductTag(Long productId , Long tagId) {
        this.productId = productId;
        this.tagId = tagId;
    }


}
