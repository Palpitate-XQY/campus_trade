package com.xxqqyy.service.impl;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xxqqyy.common.ApiResponse;
import com.xxqqyy.common.PageResponse;
import com.xxqqyy.domain.entity.Notification;
import com.xxqqyy.domain.vo.NotificationVO;
import com.xxqqyy.mapper.NotificationMapper;
import com.xxqqyy.service.NotificationService;
import com.xxqqyy.utils.BeanCopyUtils;
import com.xxqqyy.utils.SecurityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 系统通知表(Notification)表服务实现类
 *
 * @author makejava
 * @since 2025-07-09 14:30:51
 */
@Service
public class NotificationServiceImpl extends ServiceImpl<NotificationMapper, Notification> implements NotificationService {


    @Autowired
    private NotificationMapper notificationMapper;

    @Override
    public ApiResponse<PageResponse<NotificationVO>> getNotificationList(Integer page , Integer size) {
        Long userId = SecurityUtils.getUserId();

        LambdaQueryWrapper<Notification> queryWrapper=new LambdaQueryWrapper<>();
        queryWrapper.eq(Notification::getUserId,userId)
                .orderByDesc(Notification::getCreatedAt);

        Page<Notification> notificationPage = new Page(page,size);

        page(notificationPage,queryWrapper);

        long total = notificationPage.getTotal();
        long pages = notificationPage.getPages();
        List<Notification> notificationPageRecords = notificationPage.getRecords();
        List<NotificationVO> notificationVOS = BeanCopyUtils.copyList(notificationPageRecords , NotificationVO.class);

        PageResponse<NotificationVO> notificationVOPageResponse = new PageResponse<>(total , pages , page , size , notificationVOS);

        return ApiResponse.success(notificationVOPageResponse);
    }

    @Override
    public ApiResponse readNotification(Long id) {
        LambdaUpdateWrapper<Notification> updateWrapper=new LambdaUpdateWrapper<>();
        updateWrapper.eq(Notification::getId,id)
                .set(Notification::getIsRead,1);
        notificationMapper.update(updateWrapper);


        return ApiResponse.success();
    }
}
