package com.xxqqyy.adminController;

import com.xxqqyy.common.ApiResponse;

import com.xxqqyy.common.PageResponse;
import com.xxqqyy.domain.dto.TagCategoryBindDto;
import com.xxqqyy.domain.dto.TagDto;
import com.xxqqyy.domain.vo.TagVO;
import com.xxqqyy.service.CategoryTagService;
import com.xxqqyy.service.TagService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/admin/tag")
public class AdminTagController {


    @Autowired
    private CategoryTagService categoryTagService;

    @Autowired
    private TagService tagService;

    @PutMapping("/{tagId}/category")
    public ApiResponse bindTagToCategor(@PathVariable("tagId") Long id, @RequestBody TagCategoryBindDto tagCategoryBindDto) {

        return categoryTagService.bindTagToCategory(id, tagCategoryBindDto);
    }

    @GetMapping("/list")
    public ApiResponse<PageResponse<TagVO>> getTagList(Integer page, Integer size, String keyword){
        return tagService.getTagList(page, size, keyword);
    }

    @PostMapping("/add")
    public ApiResponse addTag(@RequestBody TagDto tagDto) {
        return tagService.addTag(tagDto);
    }

    @PutMapping("/{id}")
    public ApiResponse updateTag(@PathVariable("id") Long id, @RequestBody TagDto tagDto) {
        return tagService.updateTag(id,tagDto);
    }

    @DeleteMapping("/{id}")
    public ApiResponse deleteTag(@PathVariable("id")Long id) {
        return tagService.removeTagById(id);
    }
}
