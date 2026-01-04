package com.jh.media.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.jh.common.domain.dto.PageDTO;
import com.jh.media.domain.dto.MediaDTO;
import com.jh.media.domain.dto.MediaUploadResultDTO;
import com.jh.media.domain.po.Media;
import com.jh.media.domain.query.MediaQuery;
import com.jh.media.domain.vo.MediaVO;
import com.jh.media.domain.vo.VideoPlayVO;

/**
 * <p>
 * 媒资表，主要是视频文件 服务类
 * </p>
 */
public interface IMediaService extends IService<Media> {

    String getUploadSignature();

    VideoPlayVO getPlaySignatureBySectionId(Long fileId);

    MediaDTO save(MediaUploadResultDTO mediaResult);

    void updateMediaProcedureResult(Media media);

    void deleteMedia(String fileId);

    VideoPlayVO getPlaySignatureByMediaId(Long mediaId);

    PageDTO<MediaVO> queryMediaPage(MediaQuery query);
}
