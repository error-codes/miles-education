package com.miles.edu.common.interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.util.StringUtils;
import org.springframework.web.servlet.HandlerInterceptor;

/**
 * @author: miles.liu
 * @description:
 */
@Slf4j
public class AuthUserInterceptor implements HandlerInterceptor {

    private static final String AUTH_USER_KEY = "Authorization";

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        // 获取 Header 中的用户信息
        String authUser = request.getHeader(AUTH_USER_KEY);

        if(StringUtils.hasText(authUser)) {
            try {

            }
        }
        if (authUser != null) {
            EventOperator operator = OperatorContextHolder.get();
            operator.setOperatorId(authUser);
            operator.setOperatorName(authUser);
            operator.setOperatorType(EventOperatorType.USER);
        }
        return true;
    }
}
