package com.xxqqyy.controller;

import com.xxqqyy.common.ApiResponse;
import com.xxqqyy.domain.vo.CategoryTagVO;
import com.xxqqyy.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/category")
public class CategoryController {


    @Autowired
    private CategoryService categoryService;

    @GetMapping("/tags")
    public ApiResponse<List<CategoryTagVO>> getCategoryTags(){
        return  categoryService.getCategoryTags();
    }
}
