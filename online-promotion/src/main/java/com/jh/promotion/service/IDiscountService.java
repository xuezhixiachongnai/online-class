package com.jh.promotion.service;

import com.jh.api.dto.promotion.CouponDiscountDTO;
import com.jh.api.dto.promotion.OrderCouponDTO;
import com.jh.api.dto.promotion.OrderCourseDTO;

import java.util.List;

public interface IDiscountService {
    List<CouponDiscountDTO> findDiscountSolution(List<OrderCourseDTO> orderCourses);

    CouponDiscountDTO queryDiscountDetailByOrder(OrderCouponDTO orderCouponDTO);
}
