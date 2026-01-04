package com.jh.learning.service;

import com.jh.common.domain.dto.PageDTO;
import com.jh.learning.domain.dto.NoteFormDTO;
import com.jh.learning.domain.po.Note;
import com.baomidou.mybatisplus.extension.service.IService;
import com.jh.learning.domain.query.NoteAdminPageQuery;
import com.jh.learning.domain.query.NotePageQuery;
import com.jh.learning.domain.vo.NoteAdminDetailVO;
import com.jh.learning.domain.vo.NoteAdminVO;
import com.jh.learning.domain.vo.NoteVO;

/**
 * <p>
 *  服务类
 * </p>
 */
public interface INoteService extends IService<Note> {

    void saveNote(NoteFormDTO noteDTO);

    void gatherNote(Long id);

    void removeGatherNote(Long id);

    void updateNote(NoteFormDTO noteDTO);

    PageDTO<NoteVO> queryNotePage(NotePageQuery query);

    PageDTO<NoteAdminVO> queryNotePageForAdmin(NoteAdminPageQuery query);

    NoteAdminDetailVO queryNoteDetailForAdmin(Long id);

    void hiddenNote(Long id, boolean hidden);

    void removeMyNote(Long id);
}
