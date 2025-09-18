package com.myself.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;

//调用第三方api
@FeignClient(value = "weather-client",url = "http://aliv18.data.moji.com")  //指定url地质
public interface WeatherFeignClient {

    @PostMapping("/whapi/json/alicityweather/condition")   //阅读官方api文档确定请求路径和需要传入的参数等
    String getWeather(@RequestHeader String auth,
                    @RequestParam("token") String token,
                    @RequestParam("cityId") String cityId);
}
