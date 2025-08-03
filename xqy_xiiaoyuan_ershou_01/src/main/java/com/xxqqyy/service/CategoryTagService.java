package com.xxqqyy.service;
import com.baomidou.mybatisplus.extension.service.IService;
import com.xxqqyy.common.ApiResponse;
import com.xxqqyy.domain.dto.TagCategoryBindDto;
import com.xxqqyy.domain.entity.CategoryTag;
import com.xxqqyy.domain.vo.TagVO;

/**
 * 分类与标签关联表(CategoryTag)表服务接口
 *
 * @author makejava
 * @since 2025-07-09 14:30:20
 */
public interface CategoryTagService extends IService<CategoryTag> {
    ApiResponse bindTagToCategory(Long id , TagCategoryBindDto tagCategoryBindDto);


}
