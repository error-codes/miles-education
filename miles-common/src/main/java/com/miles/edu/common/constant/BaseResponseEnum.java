package com.miles.edu.common.constant;

import lombok.Getter;

/**
 * @author: miles.liu
 * @description: 基础响应枚举
 */
@Getter
public enum BaseResponseEnum implements ResponseEnum {

    SUCCESS("200", "操作成功"),
    FAIL("500", "操作失败"),
    PARAM_ERROR("400", "参数错误"),
    SYSTEM_ERROR("500", "系统异常");

    final String code;
    final String message;

    BaseResponseEnum(String code, String message) {
        this.code = code;
        this.message = message;
    }
}
