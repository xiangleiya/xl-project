package com.myself.service.impl;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import com.alibaba.csp.sentinel.annotation.SentinelResource;
import com.alibaba.csp.sentinel.slots.block.BlockException;
import com.google.common.collect.Lists;

import com.myself.feign.ProductFeignClient;
import com.myself.order.bean.Order;
import com.myself.product.bean.Product;
import com.myself.service.OrderService;

import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.cloud.client.loadbalancer.LoadBalancerClient;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import javax.annotation.Resource;

@Slf4j
@Service
public class OrderServiceImpl implements OrderService {

    @Resource
    private DiscoveryClient discoveryClient;

    @Resource
    private RestTemplate restTemplate;

    @Resource
    private LoadBalancerClient loadBalancerClient;

    @Resource
    private ProductFeignClient productFeignClient;

    @SentinelResource(value = "creatOrder", blockHandler = "createOrderFallback")    //定义资源的名字   //指定异常处理机制为blockHandler
    @Override
    public Order create(Long userId, Long productId) {

//        Product product = getProductFromRemoteWithLoadBalanceAnnotation(productId);
        Product product = productFeignClient.getProductId(productId);  //使用FeignClient完成远程调用
        Order order = new Order();
        order.setId(0L);
        //总金额
        order.setTotalAmount(product.getPrice().multiply(new BigDecimal(product.getNum())));
        order.setUserId(userId);
        order.setNickName("向磊");
        order.setAddress("武汉");
        order.setProductList(Collections.singletonList(product));

        return order;
    }

    //兜底回调
    public Order createOrderFallback(Long userId, Long productId, BlockException e) { ///BlockException e可以用来反应sentinel到底是啥原因将该方法给限制了
        Order order = new Order();
        order.setId(0L);
        order.setTotalAmount(new BigDecimal("0"));
        order.setUserId(0L);
        order.setNickName("未知用户");
        order.setAddress("异常信息" + e.getClass());
        order.setProductList(Lists.newArrayList());
        return order;
    }

    private Product getProductFromRemote(Long productId){

        List<ServiceInstance> instances = discoveryClient.getInstances("service-product");
        ServiceInstance instance = instances.get(0);
        //远程的url地址
        String url = "http://" + instance.getHost() + ":" + instance.getPort() + "/getProduct/" + productId;
        log.info("远程请求：{}",url);
        //给远程发送请求
        return restTemplate.getForObject(url, Product.class);
    }

    //完成负载均衡实现请求
    private Product getProductFromRemoteWithLoadBalance(Long productId){

        //获取到商品服务所在的所有机器IP+port
        ServiceInstance choose = loadBalancerClient.choose("service-product");
        //远程的url地址
        String url = "http://" + choose.getHost() + ":" + choose.getPort() + "/getProduct/" + productId;
        log.info("远程请求：{}",url);
        //给远程发送请求
        return restTemplate.getForObject(url, Product.class);
    }

    //基于注解得负载均衡
    private Product getProductFromRemoteWithLoadBalanceAnnotation(Long productId){

        String url = "http://service-product/getProduct/" + productId;
        log.info("远程请求：{}",url);
        //给远程发送请求
        return restTemplate.getForObject(url, Product.class);
    }
}
