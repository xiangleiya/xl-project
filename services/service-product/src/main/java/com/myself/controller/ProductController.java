package com.myself.controller;

import com.myself.product.bean.Product;
import com.myself.service.ProductService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

@RestController
public class ProductController {

    @Resource
    private ProductService productService;

    @GetMapping("/getProduct/{id}")
    public Product getProduct(@PathVariable("id") Long productId,
                              HttpServletRequest request){
        String header = request.getHeader("X-Token");   //获取请求头，验证拦截器是否生效
        System.out.println("hello...token = 【" + header +"】");
        return productService.getProduct(productId);
    }
}
