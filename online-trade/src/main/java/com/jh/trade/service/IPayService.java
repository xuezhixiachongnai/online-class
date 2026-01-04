package com.jh.trade.service;

import com.jh.trade.domain.dto.OrderDelayQueryDTO;
import com.jh.trade.domain.dto.PayApplyFormDTO;
import com.jh.trade.domain.vo.PayChannelVO;

import java.util.List;

public interface IPayService {
    List<PayChannelVO> queryPayChannels();

    String applyPayOrder(PayApplyFormDTO payApply);

    void queryPayResult(OrderDelayQueryDTO message);
}
