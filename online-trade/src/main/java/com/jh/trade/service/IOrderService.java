package com.jh.trade.service;

import com.jh.common.domain.dto.PageDTO;
import com.jh.pay.sdk.dto.PayResultDTO;
import com.jh.trade.constants.OrderCancelReason;
import com.jh.trade.domain.dto.PlaceOrderDTO;
import com.jh.trade.domain.po.Order;
import com.baomidou.mybatisplus.extension.service.IService;
import com.jh.trade.domain.po.OrderDetail;
import com.jh.trade.domain.query.OrderPageQuery;
import com.jh.trade.domain.vo.OrderConfirmVO;
import com.jh.trade.domain.vo.OrderPageVO;
import com.jh.trade.domain.vo.OrderVO;
import com.jh.trade.domain.vo.PlaceOrderResultVO;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 订单 服务类
 * </p>
 */
public interface IOrderService extends IService<Order> {

    PlaceOrderResultVO placeOrder(PlaceOrderDTO placeOrderDTO);

    @Transactional
    void saveOrderAndDetails(Order order, List<OrderDetail> orderDetails);

    void cancelOrder(Long orderId, OrderCancelReason cancelReason);

    void deleteOrder(Long id);

    PageDTO<OrderPageVO> queryMyOrderPage(OrderPageQuery pageQuery);

    OrderVO queryOrderById(Long id);

    PlaceOrderResultVO queryOrderStatus(Long orderId);

    void handlePaySuccess(PayResultDTO payResult);

    PlaceOrderResultVO enrolledFreeCourse(Long courseId);

    OrderConfirmVO prePlaceOrder(List<Long> courseIds);

}
