package com.xxqqyy.controller;

import com.xxqqyy.common.ApiResponse;
import com.xxqqyy.common.PageResponse;
import com.xxqqyy.domain.dto.ReportDto;
import com.xxqqyy.domain.vo.ReportVO;
import com.xxqqyy.service.ReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/report")
public class ReportController {

    @Autowired
    private ReportService reportService;

    @PostMapping("/send")
    public ApiResponse sendReport(@RequestBody ReportDto reportDto){
        return reportService.sendReport(reportDto);
    }

    @GetMapping("/my")
    public ApiResponse<PageResponse<ReportVO>> getMyReportList(Integer page, Integer size){
        return reportService.getMyReportList(page,size);
    }
}
