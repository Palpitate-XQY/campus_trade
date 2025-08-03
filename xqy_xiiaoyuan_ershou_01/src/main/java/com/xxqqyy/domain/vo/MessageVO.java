package com.xxqqyy.domain.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MessageVO {
    private Long id;
    private String content;
    private String senderUsername;
    private Date createdAt;
    private Long replyTo;
    private List<MessageVO> replies;
}
