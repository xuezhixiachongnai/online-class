package com.jh.learning.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.jh.common.domain.dto.PageDTO;
import com.jh.learning.domain.dto.QuestionFormDTO;
import com.jh.learning.domain.po.InteractionQuestion;
import com.jh.learning.domain.query.QuestionAdminPageQuery;
import com.jh.learning.domain.query.QuestionPageQuery;
import com.jh.learning.domain.vo.QuestionAdminVO;
import com.jh.learning.domain.vo.QuestionVO;

/**
 * <p>
 * 互动提问的问题表 服务类
 * </p>
 */
public interface IInteractionQuestionService extends IService<InteractionQuestion> {

    InteractionQuestion saveQuestion(QuestionFormDTO questionDTO);

    PageDTO<QuestionVO> queryQuestionPage(QuestionPageQuery query);

    QuestionVO queryQuestionById(Long id);

    PageDTO<QuestionAdminVO> queryQuestionPageAdmin(QuestionAdminPageQuery query);

    QuestionAdminVO queryQuestionByIdAdmin(Long id);

    void hiddenQuestion(Long id, Boolean hidden);

    void updateQuestion(Long id, QuestionFormDTO questionDTO);

    void deleteById(Long id);
}
