package com.xxqqyy.service.impl;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xxqqyy.domain.entity.ProductImage;
import com.xxqqyy.mapper.ProductImageMapper;
import com.xxqqyy.service.ProductImageService;
import org.springframework.stereotype.Service;
/**
 * 商品图片表（多图）(ProductImage)表服务实现类
 *
 * @author makejava
 * @since 2025-07-09 14:31:08
 */
@Service
public class ProductImageServiceImpl extends ServiceImpl<ProductImageMapper, ProductImage> implements ProductImageService {
}
