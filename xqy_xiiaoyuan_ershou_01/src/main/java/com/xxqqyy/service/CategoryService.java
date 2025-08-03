package com.xxqqyy.service;
import com.baomidou.mybatisplus.extension.service.IService;
import com.xxqqyy.common.ApiResponse;
import com.xxqqyy.domain.entity.Category;
import com.xxqqyy.domain.vo.CategoryTagVO;

import java.util.List;

/**
 * 商品分类表(Category)表服务接口
 *
 * @author makejava
 * @since 2025-07-09 14:30:08
 */
public interface CategoryService extends IService<Category> {
    ApiResponse<List<CategoryTagVO>> getCategoryTags();
}
