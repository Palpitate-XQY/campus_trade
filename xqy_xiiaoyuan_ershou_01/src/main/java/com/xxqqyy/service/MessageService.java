package com.xxqqyy.service;
import com.baomidou.mybatisplus.extension.service.IService;
import com.xxqqyy.common.ApiResponse;
import com.xxqqyy.domain.dto.MessageCreateDto;
import com.xxqqyy.domain.entity.Message;
import com.xxqqyy.domain.vo.MessageVO;

import java.util.List;

/**
 * 商品留言评论表(Message)表服务接口
 *
 * @author makejava
 * @since 2025-07-09 14:30:41
 */
public interface MessageService extends IService<Message> {
    ApiResponse sendMessage(MessageCreateDto messageCreateDto);

    ApiResponse<List<MessageVO>> getMessage(Long productId);

    ApiResponse replyMessage(MessageCreateDto messageCreateDto);

    ApiResponse deleteMessage(Long id);

    Long getMessagesToday();
}
