package com.xxqqyy.service.impl;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xxqqyy.common.ApiResponse;
import com.xxqqyy.common.PageResponse;
import com.xxqqyy.domain.dto.PurchaseRequestDto;
import com.xxqqyy.domain.vo.PurchaseDetailVO;
import com.xxqqyy.domain.vo.PurchaseSimpleVO;
import com.xxqqyy.domain.entity.PurchaseRequest;
import com.xxqqyy.domain.entity.PurchaseRequestTag;
import com.xxqqyy.domain.entity.Tag;
import com.xxqqyy.mapper.PurchaseRequestMapper;
import com.xxqqyy.mapper.PurchaseRequestTagMapper;
import com.xxqqyy.mapper.TagMapper;
import com.xxqqyy.service.PurchaseRequestService;
import com.xxqqyy.utils.BeanCopyUtils;
import com.xxqqyy.utils.SecurityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 求购信息表(PurchaseRequest)表服务实现类
 *
 * @author makejava
 * @since 2025-07-09 14:31:08
 */
@Service
public class PurchaseRequestServiceImpl extends ServiceImpl<PurchaseRequestMapper, PurchaseRequest> implements PurchaseRequestService {


    @Autowired
    private PurchaseRequestTagMapper purchaseRequestTagMapper;

    @Autowired
    private PurchaseRequestMapper purchaseRequestMapper;

    @Autowired
    private TagMapper tagMapper;

    @Override
    public ApiResponse addPurchaseRequest(PurchaseRequestDto purchaseRequestDto) {

        PurchaseRequest purchaseRequest = BeanCopyUtils.copy(purchaseRequestDto , PurchaseRequest.class);

        purchaseRequest.setStatus("open");
        purchaseRequest.setRequesterId(SecurityUtils.getUserId());

        this.save(purchaseRequest);

        Long id = purchaseRequest.getId();

        insertProductRequestTags(id, purchaseRequestDto.getTags());




        return ApiResponse.success();
    }

    @Override
    public ApiResponse<PageResponse<PurchaseSimpleVO>> getPurchaseRequestList(Integer page , Integer size , String keywords) {

        PageResponse<PurchaseSimpleVO> pageResponse=getPurchaseRequestListByIdOrNot(null,page,size,keywords);

        return ApiResponse.success(pageResponse);
    }



    @Override
    public ApiResponse<PurchaseDetailVO> getPurchaseRequestDetail(Long id) {
        PurchaseRequest purchaseRequest = purchaseRequestMapper.selectById(id);

        PurchaseDetailVO purchaseDetailVO = BeanCopyUtils.copy(purchaseRequest , PurchaseDetailVO.class);
        purchaseDetailVO=enrichPurchaseDetailVO(purchaseDetailVO);

        return ApiResponse.success(purchaseDetailVO);
    }

    @Override
    public ApiResponse<PageResponse<PurchaseSimpleVO>> getMyPurchaseRequestList(Integer page , Integer size) {
        Long userId = SecurityUtils.getUserId();
        PageResponse<PurchaseSimpleVO> pageResponse=getPurchaseRequestListByIdOrNot(userId,page,size,null);
        return ApiResponse.success(pageResponse);
    }

    @Override
    public ApiResponse deletePurchaseRequest(Long id) {
        LambdaQueryWrapper<PurchaseRequest> queryWrapper=new LambdaQueryWrapper<>();
        queryWrapper.eq(PurchaseRequest::getId,id);

        purchaseRequestMapper.delete(queryWrapper);
        return ApiResponse.success();
    }

    @Override
    public ApiResponse closePurchaseRequest(Long id) {
        LambdaUpdateWrapper<PurchaseRequest> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper.eq(PurchaseRequest::getId, id)
                .set(PurchaseRequest::getStatus, "closed");
        purchaseRequestMapper.update(null, updateWrapper);
        return ApiResponse.success();
    }


    private PageResponse<PurchaseSimpleVO> getPurchaseRequestListByIdOrNot(Long id,Integer page , Integer size , String keywords) {
        LambdaQueryWrapper<PurchaseRequest> queryWrapper=new LambdaQueryWrapper<>();
        // 始终添加 is_deleted=0 条件（假设你需要过滤已删除的记录）
        queryWrapper.eq(PurchaseRequest::getIsDeleted, 0);

        // 仅当 keywords 不为空时添加 like 条件
        if (StringUtils.hasText(keywords)) {
            queryWrapper.like(PurchaseRequest::getTitle, keywords)
                    .like(PurchaseRequest::getDescription, keywords);
        }
        if(id!=null){
            queryWrapper.eq(PurchaseRequest::getRequesterId,id);
        }

        Page<PurchaseRequest> purchaseRequestPage = new Page<>(page, size);
        page(purchaseRequestPage,queryWrapper);

        List<PurchaseRequest> records = purchaseRequestPage.getRecords();

        List<PurchaseSimpleVO> purchaseSimpleVOS = BeanCopyUtils.copyList(records , PurchaseSimpleVO.class);

        List<PurchaseSimpleVO> purchaseSimpleVOListResponse =enrichPurchaseSimpleVOs(purchaseSimpleVOS);


        PageResponse<PurchaseSimpleVO> pageResponse = new PageResponse<>(purchaseRequestPage.getTotal(),purchaseRequestPage.getPages(),page,size,purchaseSimpleVOListResponse);

        return pageResponse;
    }

    private PurchaseDetailVO enrichPurchaseDetailVO(PurchaseDetailVO purchaseDetailVO) {
        Long id = purchaseDetailVO.getId();
        purchaseDetailVO.setTags(getPurchaseRequestTagNames(id));
        return purchaseDetailVO;
    }

    private List<PurchaseSimpleVO> enrichPurchaseSimpleVOs(List<PurchaseSimpleVO> purchaseSimpleVOS) {

        for (PurchaseSimpleVO vo : purchaseSimpleVOS) {
            vo.setTags(getPurchaseRequestTagNames(vo.getId()));
        }
        return purchaseSimpleVOS;

    }

    private List<String> getPurchaseRequestTagNames(Long id) {
        List<Long> tagIdList = getTagIdListByPurchaseRequestId(id);
        List<String> tagNames = tagMapper.selectTagNameByIds(tagIdList);

        return tagNames;
    }
    private List<Long> getTagIdListByPurchaseRequestId(Long id) {
        LambdaQueryWrapper<PurchaseRequestTag> lambdaQueryWrapper = new LambdaQueryWrapper<>();
        lambdaQueryWrapper.eq(PurchaseRequestTag::getPurchaseRequestId , id);
        List<PurchaseRequestTag> purchaseRequestTags = purchaseRequestTagMapper.selectList(lambdaQueryWrapper);
        List<Long> tagIdList = purchaseRequestTags.stream()
                .map(PurchaseRequestTag::getTagId).collect(Collectors.toList());

        return tagIdList;
    }


    private void insertProductRequestTags(Long purchaseRequestId, List<String> tags) {
        if (tags == null || tags.isEmpty()) {
            PurchaseRequestTag pt = new PurchaseRequestTag(purchaseRequestId, 0L);
            purchaseRequestTagMapper.insert(pt);
            return;
        }

        for (String tagName : tags) {
            Tag tag = tagMapper.selectOne(new LambdaQueryWrapper<Tag>().eq(Tag::getName, tagName));
            if (tag == null) {
                tag = new Tag();
                tag.setName(tagName);
                tagMapper.insert(tag);
            }
            purchaseRequestTagMapper.insert(new PurchaseRequestTag(purchaseRequestId, tag.getId()));
        }
    }
}
