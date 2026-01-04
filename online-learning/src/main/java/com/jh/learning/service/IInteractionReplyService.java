package com.jh.learning.service;

import com.jh.common.domain.dto.PageDTO;
import com.jh.learning.domain.dto.ReplyDTO;
import com.jh.learning.domain.po.InteractionReply;
import com.baomidou.mybatisplus.extension.service.IService;
import com.jh.learning.domain.query.ReplyPageQuery;
import com.jh.learning.domain.vo.ReplyVO;

/**
 * <p>
 * 互动问题的回答或评论 服务类
 * </p>
 */
public interface IInteractionReplyService extends IService<InteractionReply> {

    void saveReply(ReplyDTO replyDTO);

    PageDTO<ReplyVO> queryReplyPage(ReplyPageQuery pageQuery, boolean isStudent);

    void hiddenReply(Long id, Boolean hidden);

    ReplyVO queryReplyById(Long id);
}
