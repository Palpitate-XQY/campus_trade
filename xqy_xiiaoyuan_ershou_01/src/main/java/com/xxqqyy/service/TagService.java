package com.xxqqyy.service;
import com.baomidou.mybatisplus.extension.service.IService;
import com.xxqqyy.common.ApiResponse;
import com.xxqqyy.common.PageResponse;
import com.xxqqyy.domain.dto.TagDto;
import com.xxqqyy.domain.entity.Tag;
import com.xxqqyy.domain.vo.TagVO;

import java.util.List;


/**
 * 商品标签表(Tag)表服务接口
 *
 * @author makejava
 * @since 2025-07-09 14:31:08
 */
public interface TagService extends IService<Tag> {
    ApiResponse<List<TagVO>> getTagList();

    ApiResponse<List<String>> getRecommendTag();

    ApiResponse<List<String>> getSuggestTag(String keyword);

    ApiResponse<PageResponse<TagVO>> getTagList(Integer page , Integer size , String keyword);

    ApiResponse addTag(TagDto tagDto);

    ApiResponse updateTag(Long id , TagDto tagDto);

    ApiResponse removeTagById(Long id);
}
