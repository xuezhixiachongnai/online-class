package com.jh.learning.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.jh.learning.domain.po.PointsBoard;
import com.jh.learning.domain.query.PointsBoardQuery;
import com.jh.learning.domain.vo.PointsBoardVO;

import java.util.List;

/**
 * <p>
 * 学霸天梯榜 服务类
 * </p>
 */
public interface IPointsBoardService extends IService<PointsBoard> {
    PointsBoardVO queryPointsBoardBySeason(PointsBoardQuery query);

    void createPointsBoardTableBySeason(Integer season);

    List<PointsBoard> queryCurrentBoardList(String key, Integer pageNo, Integer pageSize);
}
