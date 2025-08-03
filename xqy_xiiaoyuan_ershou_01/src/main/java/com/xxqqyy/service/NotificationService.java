package com.xxqqyy.service;
import com.baomidou.mybatisplus.extension.service.IService;
import com.xxqqyy.common.ApiResponse;
import com.xxqqyy.common.PageResponse;
import com.xxqqyy.domain.entity.Notification;
import com.xxqqyy.domain.vo.NotificationVO;

/**
 * 系统通知表(Notification)表服务接口
 *
 * @author makejava
 * @since 2025-07-09 14:30:51
 */
public interface NotificationService extends IService<Notification> {
    ApiResponse<PageResponse<NotificationVO>> getNotificationList(Integer page , Integer size);

    ApiResponse readNotification(Long id);
}
