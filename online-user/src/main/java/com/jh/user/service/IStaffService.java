package com.jh.user.service;

import com.jh.common.domain.dto.PageDTO;
import com.jh.user.domain.query.UserPageQuery;
import com.jh.user.domain.vo.StaffVO;

/**
 * <p>
 * 员工详情表 服务类
 * </p>
 */
public interface IStaffService {
    PageDTO<StaffVO> queryStaffPage(UserPageQuery pageQuery);
}
