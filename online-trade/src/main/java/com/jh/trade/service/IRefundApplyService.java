package com.jh.trade.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.jh.common.domain.dto.PageDTO;
import com.jh.pay.sdk.dto.RefundResultDTO;
import com.jh.trade.domain.dto.ApproveFormDTO;
import com.jh.trade.domain.dto.RefundCancelDTO;
import com.jh.trade.domain.dto.RefundFormDTO;
import com.jh.trade.domain.po.RefundApply;
import com.jh.trade.domain.query.RefundApplyPageQuery;
import com.jh.trade.domain.vo.RefundApplyPageVO;
import com.jh.trade.domain.vo.RefundApplyVO;

import java.util.List;

/**
 * <p>
 * 退款申请 服务类
 * </p>
 */
public interface IRefundApplyService extends IService<RefundApply> {

    List<RefundApply> queryByDetailId(Long id);

    void applyRefund(RefundFormDTO refundFormDTO);

    PageDTO<RefundApplyPageVO> queryRefundApplyByPage(RefundApplyPageQuery pageQuery);

    RefundApplyVO queryRefundDetailById(Long id);

    RefundApplyVO nextRefundApplyToApprove();

    void approveRefundApply(ApproveFormDTO approveDTO);

    void cancelRefundApply(RefundCancelDTO cancelDTO);

    RefundApplyVO queryRefundDetailByDetailId(Long id);

    void handleRefundResult(RefundResultDTO refundResult);

    List<RefundApply> queryApplyToSend(int page, int size);

    void sendRefundRequest(RefundApply refundApply);

    boolean checkRefundStatus(RefundApply refundApply);
}
