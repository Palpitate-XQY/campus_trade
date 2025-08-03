package com.xxqqyy.service;
import com.baomidou.mybatisplus.extension.service.IService;
import com.xxqqyy.common.ApiResponse;
import com.xxqqyy.common.PageResponse;
import com.xxqqyy.domain.entity.Favorite;
import com.xxqqyy.domain.vo.ProductSimpleVO;

/**
 * 用户收藏商品表(Favorite)表服务接口
 *
 * @author makejava
 * @since 2025-07-09 14:30:30
 */
public interface FavoriteService extends IService<Favorite> {
    ApiResponse addFavorite(Long productId);

    ApiResponse deleteFavorite(Long productId);

    ApiResponse<PageResponse<ProductSimpleVO>> getFavoriteList(Integer page , Integer size);

    ApiResponse<PageResponse<ProductSimpleVO>> getMyFavoriteList(Integer page , Integer size);

    ApiResponse deleteMyFavorite(Long productId);

    ApiResponse<Boolean> isFavourite(Long productId);
}
