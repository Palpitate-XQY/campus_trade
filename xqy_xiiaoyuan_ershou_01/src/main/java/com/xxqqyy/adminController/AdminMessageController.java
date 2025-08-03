package com.xxqqyy.adminController;

import com.xxqqyy.common.ApiResponse;
import com.xxqqyy.service.MessageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/admin/message")
public class AdminMessageController {

    @Autowired
    private MessageService messageService;

    @DeleteMapping("/{id}")
    private ApiResponse deleteMessage(@PathVariable("id") Long id) {
        return messageService.deleteMessage(id);
    }
}
