package com.xxqqyy.adminController;

import com.xxqqyy.common.ApiResponse;
import com.xxqqyy.common.PageResponse;
import com.xxqqyy.domain.dto.ReportHandleDto;
import com.xxqqyy.domain.vo.ReportVO;
import com.xxqqyy.service.ReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/report")
public class AdminReportController {

    @Autowired
    private ReportService reportService;

    @PutMapping("/{id}/resolve")
    public ApiResponse resolveReport(@PathVariable("id") Long id, @RequestBody ReportHandleDto reportHandleDto){
        return reportService.resolveReport(id, reportHandleDto);
    }
    @GetMapping("/list")
    private ApiResponse<PageResponse<ReportVO>> getReportList(Integer page, Integer size, String status){
        return reportService.getReportList(page, size, status);
    }
}
