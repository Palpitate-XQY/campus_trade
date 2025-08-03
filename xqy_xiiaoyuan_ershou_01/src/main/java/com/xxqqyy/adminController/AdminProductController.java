package com.xxqqyy.adminController;

import com.xxqqyy.common.ApiResponse;
import com.xxqqyy.common.PageResponse;
import com.xxqqyy.domain.dto.ProductAuditDto;
import com.xxqqyy.domain.vo.ProductAdminVO;
import com.xxqqyy.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/product")
public class AdminProductController {
    @Autowired
    private ProductService productService;

    @DeleteMapping("/{id}")
    public ApiResponse deleteProduct(@PathVariable("id") Long productId) {
        return productService.deleteProduct(productId);
    }

    @GetMapping("/list")
    public ApiResponse<PageResponse<ProductAdminVO>> listProducts(@RequestParam(required = false,defaultValue = "1") Integer page,
                                                                 @RequestParam(required = false,defaultValue = "10") Integer size,
                                                                 @RequestParam(required = false) String keyword,
                                                                 @RequestParam(required = false) String status,
                                                                 @RequestParam(required = false) Long sellerId){

        return productService.listProducts(page, size, keyword, status, sellerId);

    }

    @PutMapping("/{id}/audit")
    public ApiResponse auditProduct(@PathVariable("id") Long productId, @RequestBody ProductAuditDto productAuditDto) {
        return productService.auditProduct(productId , productAuditDto);
    }
}
