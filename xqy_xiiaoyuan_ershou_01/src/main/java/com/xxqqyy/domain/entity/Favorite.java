package com.xxqqyy.domain.entity;
import java.util.Date;
import java.io.Serializable;

import com.baomidou.mybatisplus.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 用户收藏商品表(Favorite)表实体类
 *
 * @author makejava
 * @since 2025-07-09 14:30:30
 */
@SuppressWarnings("serial")
@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName("favorite")
public class Favorite {
    //收藏ID
    @TableId
    private Long id;
    //用户ID
    private Long userId;
    //收藏的商品ID
    private Long productId;
    //收藏时间
    @TableField(fill = FieldFill.INSERT)
    private Date createdAt;

    @TableLogic
    private Integer isDeleted;
}
