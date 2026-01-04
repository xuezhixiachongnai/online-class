package com.jh.user.service;

import com.jh.common.domain.dto.PageDTO;
import com.jh.user.domain.query.UserPageQuery;
import com.jh.user.domain.vo.TeacherPageVO;

/**
 * <p>
 * 教师详情表 服务类
 * </p>
 */
public interface ITeacherService{
    PageDTO<TeacherPageVO> queryTeacherPage(UserPageQuery pageQuery);

}
