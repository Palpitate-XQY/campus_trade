package com.xxqqyy.service.impl;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xxqqyy.domain.entity.PurchaseRequestTag;
import com.xxqqyy.mapper.PurchaseRequestTagMapper;
import com.xxqqyy.service.PurchaseRequestTagService;
import org.springframework.stereotype.Service;
/**
 * 求购与标签关联表(PurchaseRequestTag)表服务实现类
 *
 * @author makejava
 * @since 2025-07-09 14:31:08
 */
@Service
public class PurchaseRequestTagServiceImpl extends ServiceImpl<PurchaseRequestTagMapper, PurchaseRequestTag> implements PurchaseRequestTagService {
}
