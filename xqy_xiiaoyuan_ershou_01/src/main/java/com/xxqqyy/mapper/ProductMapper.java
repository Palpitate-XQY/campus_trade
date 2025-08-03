package com.xxqqyy.mapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.xxqqyy.domain.entity.Product;
import org.apache.ibatis.annotations.Mapper;
/**
 * 商品信息表(Product)表数据库访问层
 *
 * @author makejava
 * @since 2025-07-09 14:31:08
 */
@Mapper
public interface ProductMapper extends BaseMapper<Product> {
}

