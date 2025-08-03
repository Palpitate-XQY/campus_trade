package com.xxqqyy.controller;

import com.xxqqyy.common.ApiResponse;
import com.xxqqyy.domain.vo.TagVO;
import com.xxqqyy.service.TagService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/tag")
public class TagController {

    @Autowired
    private TagService tagService;

    @GetMapping("/list")
    public ApiResponse<List<TagVO>> getTagList() {
        return tagService.getTagList();
    }

    @GetMapping("/recommend")
    public ApiResponse<List<String>> getRecommendTag() {
        return tagService.getRecommendTag();
    }

    @GetMapping("/suggest")
    public ApiResponse<List<String>> getSuggestTag(String keyword) {
        return tagService.getSuggestTag(keyword);
    }
}
