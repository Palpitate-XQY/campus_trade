import {request} from '@/utils/request'
import type { MessageCreateDto, MessageVO } from '@/types/message'

export function getMessageApi(productId: string) {
    const url = `/message/${productId}`;
    console.log("请求 URL：", url); // 确认是否为 "/message/3"

    return request.get<MessageVO[]>(url)
}

export function sendMessageApi(data: MessageCreateDto) {
    return request.post('/message/send', data)
}

export function replyMessageApi(data: MessageCreateDto) {
    return request.post('/message/reply', data)
}
