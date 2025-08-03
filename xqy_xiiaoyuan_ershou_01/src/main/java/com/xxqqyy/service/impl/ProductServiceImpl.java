package com.xxqqyy.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xxqqyy.common.ApiResponse;
import com.xxqqyy.common.ErrorCode;
import com.xxqqyy.common.PageResponse;
import com.xxqqyy.domain.dto.ProductAuditDto;
import com.xxqqyy.domain.dto.ProductPublishDto;
import com.xxqqyy.domain.dto.ProductStatusUpdateDto;
import com.xxqqyy.domain.dto.ProductUpdateDto;
import com.xxqqyy.domain.entity.*;
import com.xxqqyy.domain.processCLass.TagFrequency;
import com.xxqqyy.domain.vo.ProductAdminVO;
import com.xxqqyy.domain.vo.ProductDetailVO;
import com.xxqqyy.domain.vo.ProductSimpleVO;
import com.xxqqyy.domain.vo.UserSimpleVO;
import com.xxqqyy.mapper.*;
import com.xxqqyy.service.ProductService;
import com.xxqqyy.utils.BeanCopyUtils;
import com.xxqqyy.utils.SecurityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
public class ProductServiceImpl extends ServiceImpl<ProductMapper, Product> implements ProductService {

    @Autowired
    private ProductMapper productMapper;
    @Autowired private ProductImageMapper productImageMapper;
    @Autowired private TagMapper tagMapper;
    @Autowired private ProductTagMapper productTagMapper;
    @Autowired private UserMapper userMapper;
    @Autowired
    private FavoriteMapper favoriteMapper;

    @Override
    @Transactional
    public ApiResponse addProduct(ProductPublishDto dto) {
        Product product = BeanCopyUtils.copy(dto, Product.class);
        product.setSellerId(SecurityUtils.getUserId());
        save(product);
        Long productId = product.getId();

        insertProductImages(productId, dto.getImages());
        insertProductTags(productId, dto.getTags());

        return ApiResponse.success();
    }



    @Override
    public ApiResponse<ProductDetailVO> getProductVo(Long id) {
        Product product = productMapper.selectById(id);
        if (product == null) return ApiResponse.fail(ErrorCode.PRODUCT_NOT_FOUND);

        ProductDetailVO vo = BeanCopyUtils.copy(product, ProductDetailVO.class);
        vo.setImages(getProductImageUrls(id));
        vo.setTags(getProductTagNames(id));
        vo.setSeller(getSellerSimpleVo(product.getSellerId()));
        return ApiResponse.success(vo);
    }



    @Override
    public ApiResponse<PageResponse<ProductSimpleVO>>getProductList(Integer page, Integer size, String keyword) {
        LambdaQueryWrapper<Product> query = new LambdaQueryWrapper<>();
        query.eq(Product::getStatus, "available")
                .like(StringUtils.hasText(keyword), Product::getTitle, keyword)
                .eq(Product::getIsDeleted, 0);

        Page<Product> productPage = new Page<>(page, size);
        page(productPage, query);
        List<ProductSimpleVO> vos = enrichSimpleVOs(productPage.getRecords());

        return ApiResponse.success(new PageResponse<>(productPage.getTotal(), productPage.getPages(), page, size, vos));
    }

    @Override
    public ApiResponse<PageResponse<ProductSimpleVO>> getMyProductList(Integer page, Integer size) {
        Long userId = SecurityUtils.getUserId();
        LambdaQueryWrapper<Product> query = new LambdaQueryWrapper<>();
        query.eq(Product::getSellerId, userId).eq(Product::getIsDeleted, 0);

        Page<Product> productPage = new Page<>(page, size);
        page(productPage, query);
        List<ProductSimpleVO> vos = enrichSimpleVOs(productPage.getRecords());

        return ApiResponse.success(new PageResponse<>(productPage.getTotal(), productPage.getPages(), page, size, vos));
    }



    @Override
    public ApiResponse deleteProduct(Long id) {
        boolean updated = update(new LambdaUpdateWrapper<Product>()
                .eq(Product::getId, id)
                .set(Product::getIsDeleted, 1));
        return updated ? ApiResponse.success() : ApiResponse.fail(ErrorCode.OPERATION_FAILED);
    }

    @Override
    public ApiResponse updateProduct(Long id, ProductUpdateDto dto) {
        LambdaUpdateWrapper<Product> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper.eq(Product::getId, id)
                .set(StringUtils.hasText(dto.getTitle()), Product::getTitle, dto.getTitle())
                .set(StringUtils.hasText(dto.getDescription()), Product::getDescription, dto.getDescription())
                .set(dto.getPrice()!=null, Product::getPrice, dto.getPrice())
                .set(dto.getCampusId()!=null, Product::getCampusId, dto.getCampusId());

        boolean updated = update(updateWrapper);

        if(dto.getImages()!=null){
            deleteProductImageById(id);
            insertProductImages(id, dto.getImages());
        }else {
            deleteProductImageById(id);
        }

        if(dto.getTags()!=null){
            deleteProductTagById(id);
            insertProductTags(id, dto.getTags());
        }else {
            deleteProductTagById(id);
        }

        // 实现略，待补充字段和业务逻辑
        return ApiResponse.success();
    }

    @Override
    public ApiResponse<PageResponse<ProductSimpleVO>> recommendProduct() {

        //获取用户收藏
        List<Favorite> favoriteList = favoriteMapper.selectList(new LambdaQueryWrapper<Favorite>().eq(Favorite::getUserId, SecurityUtils.getUserId()));
        //根据收藏获取tagIdList
        List<Long> productIdList = favoriteList.stream().map(Favorite::getProductId).collect(Collectors.toList());

        List<List<Long>> tagIdList = productIdList.stream().map(productId -> getTagIdList(productId)).collect(Collectors.toList());

        List<TagFrequency> frequencies = processTagFrequencies(tagIdList);
        List<Long> tagIdListSorted = frequencies.stream().map(TagFrequency::getTagId).collect(Collectors.toList());

        //根据tagIdList获取productIdList
        List<List<ProductTag>> collect = tagIdListSorted.stream().map(tagId -> productTagMapper.selectList(new LambdaQueryWrapper<ProductTag>().eq(ProductTag::getTagId , tagId)))
                .collect(Collectors.toList());


        List<Long> productIdListSorted = collect.stream()
                .flatMap(List::stream)
                .map(ProductTag::getProductId)
                .distinct()
                .collect(Collectors.toList());


        //根据productIdList获取productList
        LambdaQueryWrapper<Product> query = new LambdaQueryWrapper<>();
        query.in(Product::getId, productIdListSorted)
                .eq(Product::getStatus, "available");

        Page<Product> productPage = new Page<>(1, 10);
        page(productPage, query);
        List<ProductSimpleVO> productSimpleVOS = BeanCopyUtils.copyList(productPage.getRecords(), ProductSimpleVO.class);
        productSimpleVOS.forEach(product -> {
            product.setCover(getCoverImage(product.getId()));
            product.setTags(getProductTagNames(product.getId()));
        });
        return ApiResponse.success(new PageResponse<>(productPage.getTotal(), productPage.getPages(), 1, 10, productSimpleVOS));


    }

    @Override
    public ApiResponse<PageResponse<ProductSimpleVO>> searchProduct(Integer page , Integer size , String keyword) {
        LambdaQueryWrapper<Tag> tagQuery = new LambdaQueryWrapper<>();
        tagQuery.like(StringUtils.hasText(keyword), Tag::getName, keyword)
                .select(Tag::getId);
        List<Long> tagIds = tagMapper.selectList(tagQuery).stream()
                .map(Tag::getId)
                .collect(Collectors.toList());

        List<Long> productId = tagIds.stream()
                .map(tagId -> productTagMapper.selectList(new LambdaQueryWrapper<ProductTag>().eq(ProductTag::getTagId , tagId)))
                .flatMap(List::stream)
                .map(ProductTag::getProductId)
                .distinct()
                .collect(Collectors.toList());

        LambdaQueryWrapper<Product> query = new LambdaQueryWrapper<>();
        query.nested(wrapper ->
                        wrapper.in(Product::getId, productId)
                                .or(StringUtils.hasText(keyword),
                                        w -> w.like(Product::getTitle, keyword)
                                                .or()
                                                .like(Product::getDescription, keyword)
                                )
                )
                .eq(Product::getStatus, "available"); // 状态条件保持 AND 关系（如果需要）

        Page<Product> productPage = new Page<>(page, size);
        page(productPage, query);
        List<ProductSimpleVO> productSimpleVOS = BeanCopyUtils.copyList(productPage.getRecords(), ProductSimpleVO.class);
        productSimpleVOS.forEach(product -> {
            product.setCover(getCoverImage(product.getId()));
            product.setTags(getProductTagNames(product.getId()));
        });


        return ApiResponse.success(new PageResponse<>(productPage.getTotal(), productPage.getPages(), page, size, productSimpleVOS));
    }

    @Override
    public ApiResponse<List<String>> getSuggestion(String prefix) {
        if (!StringUtils.hasText(prefix)) {
            return ApiResponse.success();
        }
        LambdaQueryWrapper<Product> productQuery = new LambdaQueryWrapper<>();
        productQuery.like(Product::getTitle, prefix)
                .select(Product::getTitle)
                .last("LIMIT 10");
        List<Product> products = productMapper.selectList(productQuery);
        LambdaQueryWrapper<Tag> tagQuery = new LambdaQueryWrapper<>();
        tagQuery.like(Tag::getName, prefix)
                .select(Tag::getName)
                .last("LIMIT 10");
        List<Tag> tags = tagMapper.selectList(tagQuery);

        List<String> suggestions = products.stream()
                .map(Product::getTitle)
                .collect(Collectors.toList());
        suggestions.addAll(tags.stream()
                .map(Tag::getName)
                .collect(Collectors.toList()));
        return ApiResponse.success(suggestions);
    }

    @Override
    public ApiResponse<PageResponse<ProductAdminVO>> listProducts(Integer page , Integer size , String keyword , String status , Long sellerId) {
        LambdaQueryWrapper<Product> query = new LambdaQueryWrapper<>();
        query.eq(StringUtils.hasText(status),Product::getStatus,status)
                .eq(sellerId != null, Product::getSellerId, sellerId)
                .like(StringUtils.hasText(keyword), Product::getTitle, keyword);
        query.orderByDesc(Product::getCreatedAt);
        Page<Product> productPage = new Page<>(page, size);
        page(productPage, query);
        List<Product> products = productPage.getRecords();
        List<ProductAdminVO> productAdminVOS = products.stream().map(product -> {
            ProductAdminVO vo = BeanCopyUtils.copy(product, ProductAdminVO.class);
            vo.setSellerUsername(userMapper.selectById(product.getSellerId()).getUsername());
            vo.setTags(getProductTagNames(product.getId()));
            return vo;
        }).collect(Collectors.toList());
        return ApiResponse.success(new PageResponse<>(productPage.getTotal(), productPage.getPages(), page, size, productAdminVOS));

    }

    @Override
    public ApiResponse auditProduct(Long productId , ProductAuditDto productAuditDto) {
        Boolean isApproved = productAuditDto.getApproved();
        if (isApproved == null) {
            return ApiResponse.fail(ErrorCode.PARAMS_ERROR);
        }
        if(isApproved){
            // 审核通过，更新商品状态为 available
            boolean updated = update(new LambdaUpdateWrapper<Product>()
                    .eq(Product::getId, productId)
                    .set(Product::getStatus, "available"));
            if (updated) {
                return ApiResponse.success(ErrorCode.SUCCESS);
            } else {
                return ApiResponse.fail(ErrorCode.OPERATION_FAILED);
            }
        } else {
            // 审核不通过，更新商品为 unavailable
            boolean updated = update(new LambdaUpdateWrapper<Product>()
                    .eq(Product::getId, productId)
                    .set(Product::getStatus, "unavailable"));
        }
        return ApiResponse.success();
    }

    @Override
    public ApiResponse updateProductStatus(Long id , ProductStatusUpdateDto productStatusUpdateDto) {
        LambdaQueryWrapper<Product> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Product::getId, id);
        Product product = productMapper.selectOne(queryWrapper);
        String status1 = product.getStatus();
        if(status1.equals("unavailable")){
            return ApiResponse.fail(ErrorCode.PRODUCT_UNAVAILABLE);
        }
        String status = productStatusUpdateDto.getStatus();
        if(StringUtils.hasText(status)&&(status.equals("available") || status.equals("sold")||status.equals("of_shell"))){
            boolean updated = update(new LambdaUpdateWrapper<Product>()
                    .eq(Product::getId, id)
                    .set(Product::getStatus, status));
            if (updated) {
                return ApiResponse.success(ErrorCode.SUCCESS);
            } else {
                return ApiResponse.fail(ErrorCode.OPERATION_FAILED);
            }
        }
        return ApiResponse.success();
    }

    @Override
    public Long getProductsAddedToday() {
        LambdaQueryWrapper<Product> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper
                .ge(Product::getCreatedAt, LocalDate.now().atStartOfDay())
                .le(Product::getCreatedAt, LocalDate.now().atTime(LocalTime.MAX));
        Long count = productMapper.selectCount(queryWrapper);
        return count == null ? 0L : count;
    }

    @Override
    public Long getTotalProducts() {
        LambdaQueryWrapper<Product> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Product::getStatus, "available");
        Long count = productMapper.selectCount(queryWrapper);

        return count == null ? 0L : count;
    }



    private List<TagFrequency> processTagFrequencies(List<List<Long>> tagIdList) {
        Map<Long, Long> frequencyMap = new HashMap<>();
        for (List<Long> tags : tagIdList) {
            for (Long tagId : tags) {
                frequencyMap.put(tagId, frequencyMap.getOrDefault(tagId, 0L) + 1);
            }
        }

        // 将频率统计结果转换为 TagFrequency 对象列表
        return frequencyMap.entrySet().stream()
                .sorted(Map.Entry.<Long, Long>comparingByValue().reversed())
                .map(entry -> new TagFrequency(entry.getKey(), entry.getValue()))
                .collect(Collectors.toList());
    }

    private List<Long> getTagIdList(Long productId) {

        List<ProductTag> productTagList = productTagMapper.selectList(new LambdaQueryWrapper<ProductTag>().eq(ProductTag::getProductId , productId));
        List<Long> tagIdList = productTagList.stream().map(ProductTag::getTagId).collect(Collectors.toList());
        return tagIdList;
    }

    @Override
    public List<ProductSimpleVO> getProductListByProductIdList(List<Long> productIdList) {
        LambdaQueryWrapper<Product> query = new LambdaQueryWrapper<>();
        query.in(Product::getId, productIdList);

        List<Product> products = productMapper.selectList(query);
        List<ProductSimpleVO> productSimpleVOS = BeanCopyUtils.copyList(products , ProductSimpleVO.class);
        productSimpleVOS.forEach(product -> {
            product.setCover(getCoverImage(product.getId()));
            product.setTags(getProductTagNames(product.getId()));

        });
        return productSimpleVOS;
    }

    @Override
    public String getTitleById(Long productId) {

        return productMapper.selectById(productId).getTitle();
    }



    private void deleteProductTagById(Long id) {
        LambdaQueryWrapper<ProductTag> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(ProductTag::getProductId, id);
        productTagMapper.delete(queryWrapper);
    }


    private void deleteProductImageById(Long id) {
        LambdaQueryWrapper<ProductImage> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(ProductImage::getProductId, id);
        productImageMapper.delete(queryWrapper);
    }


    private void insertProductImages(Long productId, List<String> images) {
        if (images == null || images.isEmpty()) return;
        for (int i = 0; i < images.size(); i++) {
            ProductImage img = new ProductImage();
            img.setProductId(productId);
            img.setImageUrl(images.get(i));
            img.setSortOrder(i + 1);
            productImageMapper.insert(img);
        }
    }

    private void insertProductTags(Long productId, List<String> tags) {
        if (tags == null || tags.isEmpty()) {
            ProductTag pt = new ProductTag(productId, 0L);
            productTagMapper.insert(pt);
            return;
        }

        for (String tagName : tags) {
            Tag tag = tagMapper.selectOne(new LambdaQueryWrapper<Tag>().eq(Tag::getName, tagName));
            if (tag == null) {
                tag = new Tag();
                tag.setName(tagName);
                tagMapper.insert(tag);
            }
            productTagMapper.insert(new ProductTag(productId, tag.getId()));
        }
    }


    private List<String> getProductImageUrls(Long productId) {
        return productImageMapper.selectList(
                        new LambdaQueryWrapper<ProductImage>().eq(ProductImage::getProductId, productId))
                .stream().map(ProductImage::getImageUrl).collect(Collectors.toList());
    }

    private List<String> getProductTagNames(Long productId) {
        return productTagMapper.selectList(new LambdaQueryWrapper<ProductTag>().eq(ProductTag::getProductId, productId))
                .stream()
                .map(pt -> tagMapper.selectById(pt.getTagId()))
                .filter(Objects::nonNull)
                .map(Tag::getName)
                .collect(Collectors.toList());
    }

    private UserSimpleVO getSellerSimpleVo(Long userId) {
        User user = userMapper.selectById(userId);
        return BeanCopyUtils.copy(user, UserSimpleVO.class);
    }


    private List<ProductSimpleVO> enrichSimpleVOs(List<Product> products) {
        return products.stream().map(product -> {
            ProductSimpleVO vo = BeanCopyUtils.copy(product, ProductSimpleVO.class);
            vo.setCover(getCoverImage(product.getId()));
            vo.setTags(getProductTagNames(product.getId()));
            return vo;
        }).collect(Collectors.toList());
    }

    private String getCoverImage(Long productId) {
        ProductImage cover = productImageMapper.selectOne(
                new LambdaQueryWrapper<ProductImage>()
                        .eq(ProductImage::getProductId, productId)
                        .eq(ProductImage::getSortOrder, 1));
        return cover != null ? cover.getImageUrl() : null;
    }
}
