package com.myself.exception;

import com.alibaba.csp.sentinel.adapter.spring.webmvc.callback.BlockExceptionHandler;
import com.alibaba.csp.sentinel.slots.block.BlockException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.myself.common.R;
import org.springframework.stereotype.Component;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.PrintWriter;

@Component
public class MyBlockExceptionHandler implements BlockExceptionHandler {  //sentinel定义的专门处理springmvc web接口的异常

    private ObjectMapper objectMapper = new ObjectMapper();   //springmvc 提供的一个json工具

    @Override
    public void handle(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse, BlockException e) throws Exception {
        httpServletResponse.setContentType("application/json;charset=utf-8");
        PrintWriter writer = httpServletResponse.getWriter();

        R error = R.error(500, e.getMessage());
        String json = objectMapper.writeValueAsString(error);

        writer.write(json);
        writer.flush();
        writer.close();
    }
}
