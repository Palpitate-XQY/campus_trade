package com.xxqqyy.service;
import com.baomidou.mybatisplus.extension.service.IService;
import com.xxqqyy.common.ApiResponse;
import com.xxqqyy.common.PageResponse;
import com.xxqqyy.domain.dto.ReportDto;
import com.xxqqyy.domain.dto.ReportHandleDto;
import com.xxqqyy.domain.entity.Report;
import com.xxqqyy.domain.vo.ReportVO;

/**
 * 举报信息表(Report)表服务接口
 *
 * @author makejava
 * @since 2025-07-09 14:31:08
 */
public interface ReportService extends IService<Report> {
    ApiResponse sendReport(ReportDto reportDto);

    ApiResponse<PageResponse<ReportVO>> getMyReportList(Integer page , Integer size);

    ApiResponse resolveReport(Long id , ReportHandleDto reportHandleDto);

    ApiResponse<PageResponse<ReportVO>> getReportList(Integer page , Integer size , String status);

    Long getUnhandledReportsCount();
}
