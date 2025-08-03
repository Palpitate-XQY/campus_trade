package com.xxqqyy.service;
import com.baomidou.mybatisplus.extension.service.IService;
import com.xxqqyy.common.ApiResponse;
import com.xxqqyy.common.PageResponse;
import com.xxqqyy.domain.dto.PurchaseRequestDto;
import com.xxqqyy.domain.vo.PurchaseDetailVO;
import com.xxqqyy.domain.vo.PurchaseSimpleVO;
import com.xxqqyy.domain.entity.PurchaseRequest;

/**
 * 求购信息表(PurchaseRequest)表服务接口
 *
 * @author makejava
 * @since 2025-07-09 14:31:08
 */
public interface PurchaseRequestService extends IService<PurchaseRequest> {
    ApiResponse addPurchaseRequest(PurchaseRequestDto purchaseRequestDto);

    ApiResponse<PageResponse<PurchaseSimpleVO>> getPurchaseRequestList(Integer page , Integer size , String keywords);

    ApiResponse<PurchaseDetailVO> getPurchaseRequestDetail(Long id);

    ApiResponse<PageResponse<PurchaseSimpleVO>> getMyPurchaseRequestList(Integer page , Integer size);

    ApiResponse deletePurchaseRequest(Long id);

    ApiResponse closePurchaseRequest(Long id);
}
