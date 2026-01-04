package com.jh.message.service;

import com.jh.api.dto.sms.SmsInfoDTO;
import com.jh.api.dto.user.UserDTO;
import com.jh.message.domain.po.NoticeTemplate;

import java.util.List;

public interface ISmsService {
    void sendMessageByTemplate(NoticeTemplate noticeTemplate, List<UserDTO> users);

    void sendMessage(SmsInfoDTO smsInfoDTO);

    void sendMessageAsync(SmsInfoDTO smsInfoDTO);
}
