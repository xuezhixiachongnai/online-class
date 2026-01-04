package com.jh.learning.service.impl;

import com.jh.learning.domain.po.NoteUser;
import com.jh.learning.mapper.NoteUserMapper;
import com.jh.learning.service.INoteUserService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * <p>
 *  服务实现类
 * </p>
 */
@Service
public class NoteUserServiceImpl extends ServiceImpl<NoteUserMapper, NoteUser> implements INoteUserService {

}
