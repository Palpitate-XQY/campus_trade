package com.xxqqyy.mapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.xxqqyy.domain.entity.PurchaseRequestTag;
import org.apache.ibatis.annotations.Mapper;
/**
 * 求购与标签关联表(PurchaseRequestTag)表数据库访问层
 *
 * @author makejava
 * @since 2025-07-09 14:31:08
 */
@Mapper
public interface PurchaseRequestTagMapper extends BaseMapper<PurchaseRequestTag> {
}

