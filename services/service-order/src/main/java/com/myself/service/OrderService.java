package com.myself.service;

import com.myself.order.bean.Order;

public interface OrderService {

    Order create(Long userId, Long productId);
}
