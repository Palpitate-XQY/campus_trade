package com.xxqqyy.service.impl;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xxqqyy.common.ApiResponse;
import com.xxqqyy.common.PageResponse;
import com.xxqqyy.domain.entity.Favorite;
import com.xxqqyy.domain.vo.ProductSimpleVO;
import com.xxqqyy.mapper.FavoriteMapper;
import com.xxqqyy.mapper.ProductMapper;
import com.xxqqyy.service.FavoriteService;
import com.xxqqyy.service.ProductService;
import com.xxqqyy.utils.SecurityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 用户收藏商品表(Favorite)表服务实现类
 *
 * @author makejava
 * @since 2025-07-09 14:30:30
 */
@Service
public class FavoriteServiceImpl extends ServiceImpl<FavoriteMapper, Favorite> implements FavoriteService {

    @Autowired
    private FavoriteMapper favoriteMapper;
    @Autowired
    private ProductMapper productMapper;

    @Autowired
    private ProductService productService;

    @Override
    public ApiResponse addFavorite(Long productId) {
        Favorite favorite1=favoriteMapper.selectFavoriteByProductId(productId, SecurityUtils.getUserId());
        if(favorite1!=null){
            Integer isDeleted = favorite1.getIsDeleted();
            if(isDeleted==0){
                return ApiResponse.success("已收藏该商品");

            }
            // 如果之前收藏过但已删除，则更新为未删除状态
            if(isDeleted==1){
                favoriteMapper.changeIsDeleted(productId, SecurityUtils.getUserId());
                return ApiResponse.success("已恢复收藏该商品");
            }

        }else {
            Long userId = SecurityUtils.getUserId();
            Favorite favorite = new Favorite();
            favorite.setUserId(userId);
            favorite.setProductId(productId);

            this.save(favorite);
        }



        return ApiResponse.success();
    }

    @Override
    public ApiResponse deleteFavorite(Long productId) {

        favoriteMapper.delete(new LambdaQueryWrapper<Favorite>()
                .eq(Favorite::getProductId, productId)
                .eq(Favorite::getUserId, SecurityUtils.getUserId()));
        return ApiResponse.success();
    }

    @Override
    public ApiResponse<PageResponse<ProductSimpleVO>> getFavoriteList(Integer page , Integer size) {
        Long userId = SecurityUtils.getUserId();

        LambdaQueryWrapper<Favorite> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Favorite::getUserId, userId);

        Page<Favorite> favoritePage = new Page<>(page, size);

        page(favoritePage, queryWrapper);

        List<Favorite> favoriteList = favoritePage.getRecords();

        List<Long> productIdList = favoriteList.stream()
                .map(o -> o.getProductId())
                .collect(Collectors.toList());


        if (!productIdList.isEmpty()) {

            List<ProductSimpleVO> productListByProductIdList = productService.getProductListByProductIdList(productIdList);

            PageResponse<ProductSimpleVO> pageResponse = new PageResponse<>(favoritePage.getTotal(),favoritePage.getPages(),page,size, productListByProductIdList);
            return ApiResponse.success(pageResponse);
        }else {

            return ApiResponse.success(new PageResponse<>(0,0,page,size, null));
        }


    }

    @Override
    public ApiResponse<PageResponse<ProductSimpleVO>> getMyFavoriteList(Integer page , Integer size) {

        return null;
    }

    @Override
    public ApiResponse deleteMyFavorite(Long productId) {
        Long userId = SecurityUtils.getUserId();
        favoriteMapper.delete(new LambdaQueryWrapper<Favorite>()
                .eq(Favorite::getProductId, productId)
                .eq(Favorite::getUserId, userId));


        return ApiResponse.success();
    }

    @Override
    public ApiResponse<Boolean> isFavourite(Long productId) {
        Long userId = SecurityUtils.getUserId();
        Favorite favorite = favoriteMapper.selectOne(new LambdaQueryWrapper<Favorite>()
                .eq(Favorite::getProductId, productId)
                .eq(Favorite::getUserId, userId));
        return ApiResponse.success(favorite != null);
    }
}
