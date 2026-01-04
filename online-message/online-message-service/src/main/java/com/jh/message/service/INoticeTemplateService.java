package com.jh.message.service;

import com.jh.message.domain.dto.NoticeTemplateDTO;
import com.jh.message.domain.dto.NoticeTemplateFormDTO;
import com.jh.message.domain.query.NoticeTemplatePageQuery;
import com.jh.common.domain.dto.PageDTO;
import com.jh.message.domain.po.NoticeTemplate;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 * 通知模板 服务类
 * </p>
 */
public interface INoticeTemplateService extends IService<NoticeTemplate> {

    Long saveNoticeTemplate(NoticeTemplateFormDTO noticeTemplateFormDTO);

    void updateNoticeTemplate(NoticeTemplateFormDTO noticeTemplateFormDTO);

    PageDTO<NoticeTemplateDTO> queryNoticeTemplates(NoticeTemplatePageQuery pageQuery);

    NoticeTemplateDTO queryNoticeTemplate(Long id);

    NoticeTemplate queryByCode(String code);
}
