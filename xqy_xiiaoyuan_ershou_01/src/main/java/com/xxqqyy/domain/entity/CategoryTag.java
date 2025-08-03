package com.xxqqyy.domain.entity;
import java.io.Serializable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
/**
 * 分类与标签关联表(CategoryTag)表实体类
 *
 * @author makejava
 * @since 2025-07-09 14:30:20
 */
@SuppressWarnings("serial")
@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName("category_tag")
public class CategoryTag {
    //分类ID
    @TableId
    private Long categoryId;
    //标签ID

    private Long tagId;
}
