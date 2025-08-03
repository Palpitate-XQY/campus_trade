package com.xxqqyy.service;
import com.baomidou.mybatisplus.extension.service.IService;
import com.xxqqyy.common.ApiResponse;
import com.xxqqyy.common.PageResponse;
import com.xxqqyy.domain.dto.ProductAuditDto;
import com.xxqqyy.domain.dto.ProductPublishDto;
import com.xxqqyy.domain.dto.ProductStatusUpdateDto;
import com.xxqqyy.domain.dto.ProductUpdateDto;
import com.xxqqyy.domain.entity.Product;
import com.xxqqyy.domain.vo.ProductAdminVO;
import com.xxqqyy.domain.vo.ProductDetailVO;
import com.xxqqyy.domain.vo.ProductSimpleVO;

import java.util.List;

/**
 * 商品信息表(Product)表服务接口
 *
 * @author makejava
 * @since 2025-07-09 14:31:08
 */
public interface ProductService extends IService<Product> {
    ApiResponse addProduct(ProductPublishDto product);

    ApiResponse<ProductDetailVO> getProductVo(Long id);

    ApiResponse<PageResponse<ProductSimpleVO>> getProductList(Integer page , Integer size , String keyword);

    ApiResponse deleteProduct(Long id);

    ApiResponse<PageResponse<ProductSimpleVO>> getMyProductList(Integer page , Integer size);

    ApiResponse updateProduct(Long id , ProductUpdateDto productUpdateDto);

    List<ProductSimpleVO> getProductListByProductIdList(List<Long> productIdList);

    String getTitleById(Long productId);

    ApiResponse<PageResponse<ProductSimpleVO>> recommendProduct();

    ApiResponse<PageResponse<ProductSimpleVO>> searchProduct(Integer page , Integer size , String keyword);

    ApiResponse<List<String>> getSuggestion(String prefix);

    ApiResponse<PageResponse<ProductAdminVO>> listProducts(Integer page , Integer size , String keyword , String status , Long sellerId);

    ApiResponse auditProduct(Long productId , ProductAuditDto productAuditDto);

    ApiResponse updateProductStatus(Long id , ProductStatusUpdateDto productStatusUpdateDto);

    Long getProductsAddedToday();

    Long getTotalProducts();


}
