package com.xxqqyy.controller;

import com.xxqqyy.common.ApiResponse;
import com.xxqqyy.common.PageResponse;
import com.xxqqyy.domain.vo.NotificationVO;
import com.xxqqyy.service.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/notification")
public class NotificationController {

    @Autowired
    private NotificationService notificationService;

    @GetMapping("/list")
    public ApiResponse<PageResponse<NotificationVO>> getNotificationList(Integer page,Integer size) {
        return notificationService.getNotificationList(page,size);
    }

    @PutMapping("/read/{id}")
    public ApiResponse readNotification(@PathVariable("id") Long id) {
        return notificationService.readNotification(id);
    }
}
