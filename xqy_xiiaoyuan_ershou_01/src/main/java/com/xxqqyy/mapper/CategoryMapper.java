package com.xxqqyy.mapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.xxqqyy.domain.entity.Category;
import com.xxqqyy.domain.vo.CategoryTagVO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 商品分类表(Category)表数据库访问层
 *
 * @author makejava
 * @since 2025-07-09 14:30:08
 */
@Mapper
public interface CategoryMapper extends BaseMapper<Category> {
    List<CategoryTagVO> selectAllWithTags();
}

