package com.xxqqyy.controller;

import com.xxqqyy.common.ApiResponse;
import com.xxqqyy.common.PageResponse;
import com.xxqqyy.domain.dto.ProductPublishDto;
import com.xxqqyy.domain.dto.ProductStatusUpdateDto;
import com.xxqqyy.domain.dto.ProductUpdateDto;
import com.xxqqyy.domain.vo.ProductDetailVO;
import com.xxqqyy.domain.vo.ProductSimpleVO;
import com.xxqqyy.service.ProductService;
import com.xxqqyy.service.UserService;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/product")
public class ProductController {

    @Autowired
    private ProductService productService;
    @PostMapping("/add")
    public ApiResponse addProdut(@RequestBody ProductPublishDto product){
        return productService.addProduct(product);
    }

    @GetMapping("/{id}")
    private ApiResponse<ProductDetailVO> getProductVo(@PathVariable("id") Long id){
        return productService.getProductVo(id);
    }

    @GetMapping("/list")
    private ApiResponse<PageResponse<ProductSimpleVO>> getProductList(Integer page, Integer size,String keyword){
        return productService.getProductList(page,size,keyword);
    }

    @DeleteMapping("/{id}")
    private ApiResponse deleteProduct(@PathVariable("id") Long id){
        return productService.deleteProduct(id);
    }

    @GetMapping("/my")
    private ApiResponse<PageResponse<ProductSimpleVO>> getMyProductList(Integer page, Integer size){
        return productService.getMyProductList(page,size);
    }

    @PutMapping("/{id}")
    private ApiResponse updateProduct(@PathVariable("id") Long id, @RequestBody ProductUpdateDto productUpdateDto){
        return productService.updateProduct(id,productUpdateDto);
    }

    @PutMapping("/{id}/status")
    public ApiResponse updateProductStatus(@PathVariable("id") Long id, @RequestBody ProductStatusUpdateDto productStatusUpdateDto) {
        return productService.updateProductStatus(id, productStatusUpdateDto);

    }
}
