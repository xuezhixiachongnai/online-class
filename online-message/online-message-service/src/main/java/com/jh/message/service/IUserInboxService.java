package com.jh.message.service;

import com.jh.message.domain.dto.UserInboxDTO;
import com.jh.message.domain.dto.UserInboxFormDTO;
import com.jh.api.dto.user.UserDTO;
import com.jh.message.domain.query.UserInboxQuery;
import com.jh.common.domain.dto.PageDTO;
import com.jh.message.domain.po.NoticeTemplate;
import com.jh.message.domain.po.UserInbox;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * <p>
 * 用户通知记录 服务类
 * </p>
 */
public interface IUserInboxService extends IService<UserInbox> {

    void saveNoticeToInbox(NoticeTemplate noticeTemplate, List<UserDTO> users);

    PageDTO<UserInboxDTO> queryUserInBoxesPage(UserInboxQuery query);

    Long sentMessageToUser(UserInboxFormDTO userInboxFormDTO);
}
