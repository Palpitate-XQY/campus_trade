package com.xxqqyy.service.impl;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xxqqyy.common.ApiResponse;
import com.xxqqyy.common.PageResponse;
import com.xxqqyy.domain.dto.ReportDto;
import com.xxqqyy.domain.dto.ReportHandleDto;
import com.xxqqyy.domain.entity.Notification;
import com.xxqqyy.domain.entity.Report;
import com.xxqqyy.domain.vo.ReportVO;
import com.xxqqyy.mapper.NotificationMapper;
import com.xxqqyy.mapper.ReportMapper;
import com.xxqqyy.service.ProductService;
import com.xxqqyy.service.ReportService;
import com.xxqqyy.utils.BeanCopyUtils;
import com.xxqqyy.utils.SecurityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 举报信息表(Report)表服务实现类
 *
 * @author makejava
 * @since 2025-07-09 14:31:08
 */
@Service
public class ReportServiceImpl extends ServiceImpl<ReportMapper, Report> implements ReportService {


    @Autowired
    private ReportMapper reportMapper;

    @Autowired
    private ProductService productService;

    @Autowired
    private NotificationMapper notificationMapper;
    @Override
    public ApiResponse sendReport(ReportDto reportDto) {

        Long reporterId = SecurityUtils.getUserId();

        Report report = BeanCopyUtils.copy(reportDto , Report.class);
        report.setReporterId(reporterId);

        this.save(report);

        return ApiResponse.success();
    }

    @Override
    public ApiResponse<PageResponse<ReportVO>> getMyReportList(Integer page , Integer size) {

        Long userId = SecurityUtils.getUserId();
        LambdaQueryWrapper<Report> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Report::getReporterId, userId);


        Page<Report> reportPage = new Page<>(page, size);
        page(reportPage,queryWrapper);
        List<Report> reportList = reportPage.getRecords();

        List<ReportVO> reportVOList = BeanCopyUtils.copyList(reportList, ReportVO.class);
        reportVOList=enrichReportVOList(reportVOList,reportList);

        PageResponse<ReportVO> reportPageResponse = new PageResponse<>(reportPage.getTotal() , reportPage.getPages() , page , size , reportVOList);

        return ApiResponse.success(reportPageResponse);
    }

    @Override
    public ApiResponse resolveReport(Long id , ReportHandleDto reportHandleDto) {
        changeReportStatus(id);
        Long userId=getReporterId(id);
        sendNotification(userId,reportHandleDto);

        return ApiResponse.success();
    }

    @Override
    public ApiResponse<PageResponse<ReportVO>> getReportList(Integer page , Integer size , String status) {

        LambdaQueryWrapper<Report> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(StringUtils.hasText(status) ,Report::getStatus, status);



        Page<Report> reportPage = new Page<>(page, size);
        page(reportPage,queryWrapper);
        List<Report> reportList = reportPage.getRecords();

        List<ReportVO> reportVOList = BeanCopyUtils.copyList(reportList, ReportVO.class);
        reportVOList=enrichReportVOList(reportVOList,reportList);

        PageResponse<ReportVO> reportPageResponse = new PageResponse<>(reportPage.getTotal() , reportPage.getPages() , page , size , reportVOList);

        return ApiResponse.success(reportPageResponse);
    }

    @Override
    public Long getUnhandledReportsCount() {
        LambdaQueryWrapper<Report> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Report::getStatus, "pending");
        Long count = reportMapper.selectCount(queryWrapper);
        return count == null ? 0L : count;
    }

    private Long getReporterId(Long id) {
        return reportMapper.selectOne(new LambdaQueryWrapper<Report>().eq(Report::getId,id)).getId();
    }

    private void sendNotification(Long userId , ReportHandleDto reportHandleDto) {
        Notification notification = new Notification();
        notification.setUserId(userId);
        notification.setContent(reportHandleDto.getResult());
        notification.setType("report_result");
        notificationMapper.insert(notification);

    }

    private void changeReportStatus(Long id) {
        LambdaUpdateWrapper<Report> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper.eq(Report::getId, id)
                .set(Report::getStatus,"solved");
        reportMapper.update(null, updateWrapper);

    }

    private List<ReportVO> enrichReportVOList(List<ReportVO> reportVOList, List<Report> originalReports) {
        // 使用Map关联VO和原始Report对象
        Map<Long, Report> reportMap = originalReports.stream()
                .collect(Collectors.toMap(Report::getId, report -> report));

        return reportVOList.stream()
                .map(vo -> {
                    Report originalReport = reportMap.get(vo.getId());
                    if (originalReport != null) {
                        if (originalReport.getMessageId() != null&& originalReport.getProductId()!= null) {
                            // 留言举报
                            vo.setType("留言举报");
                            String title = productService.getTitleById(originalReport.getProductId());
                            vo.setTargetTitle(title);
                        } else if(originalReport.getProductId()!= null){
                            // 商品举报
                            vo.setType("商品举报");
                            String title = productService.getTitleById(originalReport.getProductId());
                            vo.setTargetTitle(title);
                        }else {
                            vo.setType("未知举报");
                        }
                    }
                    return vo;
                })
                .collect(Collectors.toList());
    }
}
