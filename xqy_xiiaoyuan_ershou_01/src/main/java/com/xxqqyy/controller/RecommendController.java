package com.xxqqyy.controller;

import com.xxqqyy.common.ApiResponse;
import com.xxqqyy.common.PageResponse;
import com.xxqqyy.domain.vo.ProductSimpleVO;
import com.xxqqyy.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/recommend")
public class RecommendController {

    @Autowired
    private ProductService productService;

    @GetMapping("/product")
    public ApiResponse<PageResponse<ProductSimpleVO>> recommendProduct() {
        return productService.recommendProduct();
    }

}
