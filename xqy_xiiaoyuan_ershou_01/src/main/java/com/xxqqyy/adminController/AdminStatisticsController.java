package com.xxqqyy.adminController;

import com.xxqqyy.common.ApiResponse;
import com.xxqqyy.domain.vo.StatisticsOverviewVO;
import com.xxqqyy.service.MessageService;
import com.xxqqyy.service.ProductService;
import com.xxqqyy.service.ReportService;
import com.xxqqyy.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/admin/statistics")
public class AdminStatisticsController {


    @Autowired
    private UserService userService;
    @Autowired
    private ProductService productService;
    @Autowired
    private MessageService messageService;
    @Autowired
    private ReportService reportService;
    @GetMapping("/overview")
    public ApiResponse<StatisticsOverviewVO> getStatisticsOverview() {
        // 这里应该调用服务层获取统计数据
        StatisticsOverviewVO statisticsOverview = new StatisticsOverviewVO();
        // 假设我们从服务层获取了统计数据
        statisticsOverview.setTotalUsers(userService.getTotalUsers());
        statisticsOverview.setTotalProducts(productService.getTotalProducts());
        statisticsOverview.setProductsToday(productService.getProductsAddedToday());
        statisticsOverview.setMessagesToday(messageService.getMessagesToday());
        statisticsOverview.setReportUnhandled(reportService.getUnhandledReportsCount());

        return ApiResponse.success(statisticsOverview);
    }
}
