package com.jh.user.service;

import com.jh.common.domain.dto.PageDTO;
import com.jh.user.domain.dto.StudentFormDTO;
import com.jh.user.domain.query.UserPageQuery;
import com.jh.user.domain.vo.StudentPageVo;

/**
 * <p>
 * 学员详情表 服务类
 * </p>
 */
public interface IStudentService {

    void saveStudent(StudentFormDTO studentFormDTO);

    void updateMyPassword(StudentFormDTO studentFormDTO);

    PageDTO<StudentPageVo> queryStudentPage(UserPageQuery pageQuery);
}
