package com.jh.exam.service.impl;

import com.jh.exam.domain.po.QuestionDetail;
import com.jh.exam.mapper.QuestionDetailMapper;
import com.jh.exam.service.IQuestionDetailService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 题目 服务实现类
 * </p>
 */
@Service
public class QuestionDetailServiceImpl extends ServiceImpl<QuestionDetailMapper, QuestionDetail> implements IQuestionDetailService {

}
