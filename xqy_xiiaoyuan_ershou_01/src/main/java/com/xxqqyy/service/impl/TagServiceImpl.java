package com.xxqqyy.service.impl;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xxqqyy.common.ApiResponse;
import com.xxqqyy.common.ErrorCode;
import com.xxqqyy.common.PageResponse;
import com.xxqqyy.domain.dto.TagDto;
import com.xxqqyy.domain.entity.Tag;
import com.xxqqyy.domain.vo.TagVO;
import com.xxqqyy.mapper.ProductTagMapper;
import com.xxqqyy.mapper.TagMapper;
import com.xxqqyy.service.TagService;

import com.xxqqyy.utils.BeanCopyUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 商品标签表(Tag)表服务实现类
 *
 * @author makejava
 * @since 2025-07-09 14:31:08
 */
@Service
public class TagServiceImpl extends ServiceImpl<TagMapper, Tag> implements TagService {


    @Autowired
    private TagMapper tagMapper;

    @Autowired
    private ProductTagMapper productTagMapper;

    @Override
    public ApiResponse<List<TagVO>> getTagList() {

        List<TagVO> tagVOList=tagMapper.getTagVo();


        return ApiResponse.success(tagVOList);
    }

    @Override
    public ApiResponse<List<String>> getRecommendTag() {


        List<Long> topTagIds = productTagMapper.selectTopTagIds(10);

        List<Tag> tagList = tagMapper.selectBatchIds(topTagIds);

        List<String> response = tagList.stream()
                .map(Tag::getName)
                .collect(Collectors.toList());

        return ApiResponse.success(response);
    }

    @Override
    public ApiResponse<List<String>> getSuggestTag(String keyword) {
        LambdaQueryWrapper<Tag> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.like(Tag::getName, keyword)
                .orderByDesc(Tag::getId)
                .last("limit 10");
        List<Tag> tagList = tagMapper.selectList(queryWrapper);
        List<String> response = tagList.stream()
                .map(Tag::getName)
                .collect(Collectors.toList());
        return ApiResponse.success(response);
    }

    @Override
    public ApiResponse<PageResponse<TagVO>> getTagList(Integer page , Integer size , String keyword) {
        LambdaQueryWrapper<Tag> queryWrapper = new LambdaQueryWrapper<>();

        queryWrapper.like(StringUtils.hasText(keyword), Tag::getName, keyword)
                .orderByDesc(Tag::getId);
        Page<Tag> tagPage = new Page<>(page, size);
        page(tagPage, queryWrapper);
        List<Tag> tagList = tagPage.getRecords();
        List<TagVO> tagVOList = BeanCopyUtils.copyList(tagList , TagVO.class);
        PageResponse<TagVO> pageResponse = new PageResponse<>(tagPage.getTotal(), tagPage.getPages(), page, size, tagVOList);
        return ApiResponse.success(pageResponse);
    }

    @Override
    public ApiResponse addTag(TagDto tagDto) {
        String name = tagDto.getName();
        if (!StringUtils.hasText(name)) {
            return ApiResponse.fail(ErrorCode.PARAM_ERROR, "标签名称不能为空");
        }
        // 检查标签是否已存在
        LambdaQueryWrapper<Tag> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Tag::getName, name);
        Long count = tagMapper.selectCount(queryWrapper);
        if (count > 0) {
            return ApiResponse.fail(ErrorCode.PARAM_ERROR, "标签已存在");
        }
        // 创建新的标签
        Tag tag = new Tag();
        tag.setName(name);
        boolean saved = this.save(tag);

        return ApiResponse.success();
    }

    @Override
    public ApiResponse updateTag(Long id , TagDto tagDto) {
        String name = tagDto.getName();
        if (!StringUtils.hasText(name)) {
            return ApiResponse.fail(ErrorCode.PARAM_ERROR, "标签名称不能为空");
        }
        LambdaUpdateWrapper<Tag> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper.eq(Tag::getId, id)
                .set(Tag::getName, name);
        int rows = tagMapper.update(null, updateWrapper);
        if (rows > 0) {
            return ApiResponse.success();
        }

        return ApiResponse.success();
    }

    @Override
    public ApiResponse removeTagById(Long id) {
        LambdaQueryWrapper<Tag> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Tag::getId, id);
        int delete = tagMapper.delete(queryWrapper);
        if (delete > 0) {
            return ApiResponse.success();
        }
        return ApiResponse.success();
    }
}
