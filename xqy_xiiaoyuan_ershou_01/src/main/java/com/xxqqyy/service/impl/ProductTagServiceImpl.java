package com.xxqqyy.service.impl;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xxqqyy.domain.entity.ProductTag;
import com.xxqqyy.mapper.ProductTagMapper;
import com.xxqqyy.service.ProductTagService;
import org.springframework.stereotype.Service;
/**
 * 商品与标签关联表(ProductTag)表服务实现类
 *
 * @author makejava
 * @since 2025-07-09 14:31:08
 */
@Service
public class ProductTagServiceImpl extends ServiceImpl<ProductTagMapper, ProductTag> implements ProductTagService {
}
