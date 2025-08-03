package com.xxqqyy.controller;

import com.xxqqyy.common.ApiResponse;
import com.xxqqyy.domain.dto.MessageCreateDto;
import com.xxqqyy.domain.vo.MessageVO;
import com.xxqqyy.service.MessageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/message")
public class MessageController {

    @Autowired
    private MessageService messageService;

    @PostMapping("/send")
    public ApiResponse sendMessage(@RequestBody MessageCreateDto messageCreateDto){
        return messageService.sendMessage(messageCreateDto);
    }

    @GetMapping("/{productId}")
    public ApiResponse<List<MessageVO>> getMessage(@PathVariable("productId") Long productId){
        return messageService.getMessage(productId);
    }

    @PostMapping("/reply")
    public ApiResponse replyMessage(@RequestBody MessageCreateDto messageCreateDto){
        return messageService.replyMessage(messageCreateDto);
    }


}
