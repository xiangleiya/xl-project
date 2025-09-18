package com.myself.feign;

import com.myself.feign.fallback.ProductFeignClientFallback;
import com.myself.product.bean.Product;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(value = "service-product" ,fallback = ProductFeignClientFallback.class) //说明feign客服端(想要远程调用的微服务的名字) //fallback指定调用失败了用谁来进行兜底
public interface ProductFeignClient {

    //mvc注解的两套使用逻辑
    //1.标注在Controller上，是接受这样的请求
    //2.标注在feignClient上，是发送这样的请求
    @GetMapping("/getProduct/{id}")
    Product getProductId(@PathVariable("id") Long id);  //自动负载均衡
}
