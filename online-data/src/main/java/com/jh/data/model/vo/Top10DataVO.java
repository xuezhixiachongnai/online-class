package com.jh.data.model.vo;

import com.jh.data.model.po.CourseInfo;
import lombok.Data;

import java.util.List;

@Data
public class Top10DataVO {
    // 热门课程
    private List<CourseInfo> hot;
    // 热销课程
    private List<CourseInfo> hotSales;
}
