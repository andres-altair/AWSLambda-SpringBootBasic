package com.spring.aws.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

import java.io.IOException;
@Component
public class SecurityFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        HttpServletRequest httpServletRequest = (HttpServletRequest) request;
        HttpServletResponse  httpServletResponse = (HttpServletResponse) response;

        String token = httpServletRequest.getHeader("token");
        if (token == null ||  token.isEmpty() || !token.equalsIgnoreCase("ABC")) {
           ObjectMapper objectMapper = new ObjectMapper();
           ObjectNode objectNode = objectMapper.createObjectNode();
           objectNode.put("message", "Token invalid");
           httpServletResponse.setStatus(401);
           httpServletResponse.setContentType("application/json");
           httpServletResponse.getOutputStream().write(objectMapper.writeValueAsBytes(objectNode));
           httpServletResponse.getOutputStream().flush();
        }else{
            chain.doFilter(request, response);
        }




    }
}
