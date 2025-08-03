package com.xxqqyy.mapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.xxqqyy.domain.entity.CategoryTag;
import org.apache.ibatis.annotations.Mapper;
/**
 * 分类与标签关联表(CategoryTag)表数据库访问层
 *
 * @author makejava
 * @since 2025-07-09 14:30:20
 */
@Mapper
public interface CategoryTagMapper extends BaseMapper<CategoryTag> {
}

