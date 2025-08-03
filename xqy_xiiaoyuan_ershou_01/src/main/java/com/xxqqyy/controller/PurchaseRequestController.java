package com.xxqqyy.controller;

import com.xxqqyy.common.ApiResponse;
import com.xxqqyy.common.PageResponse;
import com.xxqqyy.domain.dto.PurchaseRequestDto;
import com.xxqqyy.domain.vo.PurchaseDetailVO;
import com.xxqqyy.domain.vo.PurchaseSimpleVO;
import com.xxqqyy.service.PurchaseRequestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/purchase-request")
public class PurchaseRequestController {


    @Autowired
    private PurchaseRequestService purchaseRequestService;

    @PostMapping("/add")
    public ApiResponse addPurchaseRequest(@RequestBody PurchaseRequestDto purchaseRequestDto){
        return purchaseRequestService.addPurchaseRequest(purchaseRequestDto);
    }

    @GetMapping("/list")
    public ApiResponse<PageResponse<PurchaseSimpleVO>> getPurchaseRequestList(Integer page,Integer size , String keywords){
        return purchaseRequestService.getPurchaseRequestList(page,size,keywords);
    }

    @GetMapping("/{id}")
    private ApiResponse<PurchaseDetailVO> getPurchaseRequestDetail(@PathVariable("id") Long id){
        return purchaseRequestService.getPurchaseRequestDetail(id);
    }

    @GetMapping("/my")
    public ApiResponse<PageResponse<PurchaseSimpleVO>> getMyPurchaseRequestList(Integer page,Integer size){
        return purchaseRequestService.getMyPurchaseRequestList(page,size);
    }

    @PutMapping("/{id}/close")
    public ApiResponse closePurchaseRequest(@PathVariable("id") Long id){
        return purchaseRequestService.closePurchaseRequest(id);
    }

    @DeleteMapping("/{id}")
    public ApiResponse deletePurchaseRequest(@PathVariable("id") Long id){
        return purchaseRequestService.deletePurchaseRequest(id);
    }

}
