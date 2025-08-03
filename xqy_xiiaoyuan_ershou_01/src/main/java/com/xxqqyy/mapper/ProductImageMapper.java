package com.xxqqyy.mapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.xxqqyy.domain.entity.ProductImage;
import org.apache.ibatis.annotations.Mapper;
/**
 * 商品图片表（多图）(ProductImage)表数据库访问层
 *
 * @author makejava
 * @since 2025-07-09 14:31:08
 */
@Mapper
public interface ProductImageMapper extends BaseMapper<ProductImage> {
}

