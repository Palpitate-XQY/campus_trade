package com.xxqqyy.service.impl;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xxqqyy.common.ApiResponse;
import com.xxqqyy.domain.entity.Category;
import com.xxqqyy.domain.vo.CategoryTagVO;
import com.xxqqyy.mapper.CategoryMapper;
import com.xxqqyy.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 商品分类表(Category)表服务实现类
 *
 * @author makejava
 * @since 2025-07-09 14:30:08
 */
@Service
public class CategoryServiceImpl extends ServiceImpl<CategoryMapper, Category> implements CategoryService {

    @Autowired
    private CategoryMapper categoryMapper;

    @Override
    public ApiResponse<List<CategoryTagVO>> getCategoryTags() {

        List<CategoryTagVO> categoryTags = getCategoryTagsAll();


        return ApiResponse.success(categoryTags);
    }

    private List<CategoryTagVO> getCategoryTagsAll() {
        return categoryMapper.selectAllWithTags();
    }
}
