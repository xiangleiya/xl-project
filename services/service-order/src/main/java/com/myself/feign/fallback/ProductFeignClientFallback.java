package com.myself.feign.fallback;
import java.math.BigDecimal;

import com.myself.feign.ProductFeignClient;
import com.myself.product.bean.Product;
import org.springframework.stereotype.Component;

@Component
public class ProductFeignClientFallback implements ProductFeignClient {
    @Override
    public Product getProductId(Long id) {
        System.out.println("兜底回调");
        Product product = new Product();
        product.setId(id);
        product.setPrice(new BigDecimal("0"));
        product.setProductName("兜底商品");
        product.setNum(0);

        return product;
    }
}
