package com.miles.edu.common.response;

import com.miles.edu.common.constant.BaseResponseEnum;
import com.miles.edu.common.constant.ResponseEnum;
import lombok.Builder;
import lombok.Data;

import java.time.OffsetDateTime;

/**
 * @author: miles.liu
 * @description: 数据响应
 */
@Data
@Builder
public class Response<T> {

    private Boolean success;
    private String code;
    private String message;
    private OffsetDateTime timestamp;
    private T data;

    //========================= 成功响应 ==========================
    public static <T> Response<T> success() {
        return Response.<T>builder()
                .success(true)
                .code(BaseResponseEnum.SUCCESS.getCode())
                .message(BaseResponseEnum.SUCCESS.getMessage())
                .timestamp(OffsetDateTime.now())
                .data(null)
                .build();
    }

    public static <T> Response<T> success(T data) {
        return Response.<T>builder()
                .success(true)
                .code(BaseResponseEnum.SUCCESS.getCode())
                .message(BaseResponseEnum.SUCCESS.getMessage())
                .timestamp(OffsetDateTime.now())
                .data(data)
                .build();
    }

    //========================= 错误响应 ==========================
    public static <T> Response<T> error(ResponseEnum responseEnum) {
        return Response.<T>builder()
                .success(false)
                .code(responseEnum.getCode())
                .message(responseEnum.getMessage())
                .timestamp(OffsetDateTime.now())
                .data(null)
                .build();
    }
}
