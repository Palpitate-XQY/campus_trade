package com.xxqqyy.mapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.xxqqyy.domain.entity.Favorite;
import com.xxqqyy.domain.vo.ProductSimpleVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 用户收藏商品表(Favorite)表数据库访问层
 *
 * @author makejava
 * @since 2025-07-09 14:30:30
 */
@Mapper
public interface FavoriteMapper extends BaseMapper<Favorite> {
    List<ProductSimpleVO> selectProductSimpleVOList(List<Favorite> favoriteList);

    Favorite selectFavoriteByProductId(@Param("productId") Long productId, @Param("userId") Long userId);

    void changeIsDeleted( @Param("id") Long id, @Param("userId") Long userId);
}

