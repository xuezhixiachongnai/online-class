package com.jh.learning.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.jh.api.dto.leanring.LearningLessonDTO;
import com.jh.learning.domain.dto.LearningRecordFormDTO;
import com.jh.learning.domain.po.LearningRecord;

/**
 * <p>
 * 学习记录表 服务类
 * </p>
 */
public interface ILearningRecordService extends IService<LearningRecord> {

    LearningLessonDTO queryLearningRecordByCourse(Long courseId);

    void addLearningRecord(LearningRecordFormDTO formDTO);
}
