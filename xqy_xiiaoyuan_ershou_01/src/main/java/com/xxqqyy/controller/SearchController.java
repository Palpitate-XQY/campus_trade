package com.xxqqyy.controller;

import com.xxqqyy.common.ApiResponse;
import com.xxqqyy.common.PageResponse;
import com.xxqqyy.domain.vo.ProductSimpleVO;
import com.xxqqyy.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/search")
public class SearchController {


    @Autowired
    private ProductService productService;

    @GetMapping("/product")
    public ApiResponse<PageResponse<ProductSimpleVO>> searchProduct(Integer page, Integer size,String keyword) {
        return productService.searchProduct(page, size,keyword);
    }

    @GetMapping("/suggestion")
    private ApiResponse<List<String>> getSuggestion(String prefix) {
        return productService.getSuggestion(prefix);
    }

}
