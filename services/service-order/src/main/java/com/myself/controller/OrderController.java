package com.myself.controller;

import com.myself.order.bean.Order;
import com.myself.properties.OrderProperties;
import com.myself.service.OrderService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

//@RefreshScope //自动刷新
@RequestMapping("/api/order")
@RestController
public class OrderController {

    @Resource
    private OrderService orderService;

//    @Value("${order.timeout}")
//    String orderTimeout;
//
//    @Value("${order.auto-confirm}")
//    String orderAutoConfirm;
    @Resource
    private OrderProperties orderProperties;

    @GetMapping("/config")
    public String config(){
        return "order.timeout=" + orderProperties.getTimeout() +
                " : order.auto-confirm = " + orderProperties.getAutoConfirm() + ": " +
                "order.dbUrl" + orderProperties.getDbUrl();
    }


    @GetMapping("/create")
    public Order create(@RequestParam("userId") Long userId,
                        @RequestParam("productId")Long productId){
        return orderService.create(userId,productId);
    }


}
