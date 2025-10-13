package ru.tearose.cardservice.integration.controller.handler;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.MDC;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.servlet.HandlerInterceptor;

import java.util.UUID;

import static ru.tearose.cardservice.utils.Constant.HEADER_REQUEST_ID;
import static ru.tearose.cardservice.utils.Constant.REQUEST_ID;

@Slf4j
@Service
public class LogInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        String requestIdHeader = request.getHeader(HEADER_REQUEST_ID);
        MDC.put(REQUEST_ID, StringUtils.hasText(requestIdHeader) ? requestIdHeader : UUID.randomUUID().toString());

        return true;
    }
}
