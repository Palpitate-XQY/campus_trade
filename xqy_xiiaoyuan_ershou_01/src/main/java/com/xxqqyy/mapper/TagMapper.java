package com.xxqqyy.mapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import com.xxqqyy.domain.entity.Tag;
import com.xxqqyy.domain.vo.TagVO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 商品标签表(Tag)表数据库访问层
 *
 * @author makejava
 * @since 2025-07-09 14:31:08
 */
@Mapper
public interface TagMapper extends BaseMapper<Tag> {
    List<TagVO> getTagVo();

    List<String> selectTagNameByIds(List<Long> tagIdList);
}

