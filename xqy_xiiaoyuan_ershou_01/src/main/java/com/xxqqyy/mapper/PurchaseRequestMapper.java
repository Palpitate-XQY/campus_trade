package com.xxqqyy.mapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.xxqqyy.domain.entity.PurchaseRequest;
import org.apache.ibatis.annotations.Mapper;
/**
 * 求购信息表(PurchaseRequest)表数据库访问层
 *
 * @author makejava
 * @since 2025-07-09 14:31:08
 */
@Mapper
public interface PurchaseRequestMapper extends BaseMapper<PurchaseRequest> {
}

