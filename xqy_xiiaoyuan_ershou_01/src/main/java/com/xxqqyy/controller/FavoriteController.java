package com.xxqqyy.controller;

import com.xxqqyy.common.ApiResponse;
import com.xxqqyy.common.PageResponse;
import com.xxqqyy.domain.vo.ProductSimpleVO;
import com.xxqqyy.service.FavoriteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/favorite")
public class FavoriteController {

    @Autowired
    private FavoriteService favoriteService;

    @PostMapping("/{id}")
    public ApiResponse addFavorite(@PathVariable("id") Long productId){
        return favoriteService.addFavorite(productId);
    }
    @DeleteMapping("/{id}")
    public ApiResponse deleteFavorite(@PathVariable("id") Long productId) {
        return favoriteService.deleteFavorite(productId);
    }

    @GetMapping("/list")
    public ApiResponse<PageResponse<ProductSimpleVO>> getFavoriteList(Integer page, Integer size) {
        return favoriteService.getFavoriteList(page,size);
    }

    @GetMapping("/my")
    public ApiResponse<PageResponse<ProductSimpleVO>> getMyFavoriteList(Integer page, Integer size) {

        return favoriteService.getFavoriteList(page,size);

    }

    @GetMapping("/isFavourite/{id}")
    public ApiResponse<Boolean> isFavourite(@PathVariable("id") Long productId) {
        return favoriteService.isFavourite(productId);
    }


}
