package com.xxqqyy.service.impl;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xxqqyy.common.ApiResponse;
import com.xxqqyy.domain.dto.TagCategoryBindDto;
import com.xxqqyy.domain.entity.CategoryTag;
import com.xxqqyy.mapper.CategoryTagMapper;
import com.xxqqyy.service.CategoryTagService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
/**
 * 分类与标签关联表(CategoryTag)表服务实现类
 *
 * @author makejava
 * @since 2025-07-09 14:30:20
 */
@Service
public class CategoryTagServiceImpl extends ServiceImpl<CategoryTagMapper, CategoryTag> implements CategoryTagService {


    @Autowired
    private CategoryTagMapper categoryTagMapper;

    @Override
    public ApiResponse bindTagToCategory(Long id , TagCategoryBindDto tagCategoryBindDto) {

        // 遍历所有categoryId，执行插入绑定关系的操作
        tagCategoryBindDto.getCategoryId()
                .forEach(categoryId -> insertCategoryTag(categoryId, id));

        return ApiResponse.success();
    }

    private void insertCategoryTag(Long categoryId , Long id) {
        LambdaQueryWrapper<CategoryTag> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(CategoryTag::getCategoryId,categoryId)
                .eq(CategoryTag::getTagId,id);

        Long count = categoryTagMapper.selectCount(queryWrapper);

        if(count==0){
            categoryTagMapper.insert(new CategoryTag(categoryId,id));
        }
    }
}
