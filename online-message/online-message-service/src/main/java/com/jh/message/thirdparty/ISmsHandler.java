package com.jh.message.thirdparty;

import com.jh.api.dto.sms.SmsInfoDTO;
import com.jh.message.domain.po.MessageTemplate;

/**
 * 第三方接口对接平台
 */
public interface ISmsHandler {

    /**
     * 发送短信
     */
    void send(SmsInfoDTO platformSmsInfoDTO, MessageTemplate template);
}
