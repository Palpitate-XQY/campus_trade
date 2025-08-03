package com.xxqqyy.service.impl;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xxqqyy.common.ApiResponse;
import com.xxqqyy.domain.dto.MessageCreateDto;
import com.xxqqyy.domain.entity.Message;
import com.xxqqyy.domain.vo.MessageVO;
import com.xxqqyy.mapper.MessageMapper;
import com.xxqqyy.service.MessageService;
import com.xxqqyy.utils.BeanCopyUtils;
import com.xxqqyy.utils.SecurityUtils;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 商品留言评论表(Message)表服务实现类
 *
 * @author makejava
 * @since 2025-07-09 14:30:41
 */
@Service
public class MessageServiceImpl extends ServiceImpl<MessageMapper, Message> implements MessageService {

    @Autowired
    private MessageMapper messageMapper;

    @Autowired
    private UserServiceImpl userService;

    @Override
    public ApiResponse sendMessage(MessageCreateDto messageCreateDto) {
        Long senderId = SecurityUtils.getUserId();

        Message message = BeanCopyUtils.copy(messageCreateDto , Message.class);

        message.setSenderId(senderId);
        this.save(message);

        return ApiResponse.success();
    }

    @Override
    public ApiResponse<List<MessageVO>> getMessage(Long productId) {

        //获取到所有留言

        LambdaQueryWrapper<Message> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Message::getProductId, productId)
                .orderByDesc(Message::getCreatedAt);

        List<Message> messages = messageMapper.selectList(queryWrapper);




        List<MessageVO> messageVOS = BeanCopyUtils.copyList(messages , MessageVO.class);

        for(int i=0;i<messageVOS.size();i++){
            messageVOS.get(i).setSenderUsername(userService.getUserNameById(messages.get(i).getSenderId()));
        }


        Map<Long, MessageVO> messageMap = new HashMap<>();
        // 3.2 根留言列表（replyTo为null的留言）
        List<MessageVO> rootMessages = new ArrayList<>();

        // 先将所有VO放入Map，并初始化replies列表（避免空指针）
        for (MessageVO vo : messageVOS) {
            vo.setReplies(new ArrayList<>()); // 初始化子回复列表
            messageMap.put(vo.getId(), vo);
        }

        // 遍历所有留言，构建父子关系

        for (MessageVO msg : messageVOS) {
            if (msg.getReplyTo() == null) {
                rootMessages.add(msg);
            } else {
                // 子留言：找到父留言并添加到其replies列表
                MessageVO parent = messageMap.get(msg.getReplyTo());
                if (parent != null) {
                    parent.getReplies().add(msg);
                }
            }
        }

        messageVOS = messageVOS.stream()
                .filter(msg -> msg.getReplyTo() == null)
                .collect(Collectors.toList());


        return ApiResponse.success(messageVOS);
    }

    @Override
    public ApiResponse replyMessage(MessageCreateDto messageCreateDto) {
        Long senderId = SecurityUtils.getUserId();

        Message message = BeanCopyUtils.copy(messageCreateDto , Message.class);

        message.setSenderId(senderId);
        this.save(message);
        return ApiResponse.success();
    }

    @Override
    public ApiResponse deleteMessage(Long id) {
        messageMapper.deleteById(id);
        return ApiResponse.success();
    }

    @Override
    public Long getMessagesToday() {
        LocalDateTime yesterday = LocalDateTime.now().minusDays(1);

        // 构建查询条件
        LambdaQueryWrapper<Message> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.ge(Message::getCreatedAt, yesterday) ;

        Long count = messageMapper.selectCount(queryWrapper);


        return count == null ? 0L : count;
    }

}
