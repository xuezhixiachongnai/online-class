package com.jh.promotion.strategy.scope;

import com.jh.api.dto.promotion.OrderCourseDTO;
import com.jh.promotion.constants.ScopeType;

import java.util.List;

public interface Scope {

    boolean canUse(OrderCourseDTO course);

    ScopeType getType();

    List<Long> getScopeIds();
}
