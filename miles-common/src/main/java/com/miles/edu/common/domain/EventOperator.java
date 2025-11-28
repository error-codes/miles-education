package com.miles.edu.common.domain;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Value;

import java.io.Serial;
import java.io.Serializable;

/**
 * @author: miles.liu
 * @description: 操作者对象-Value
 */
@Value
@Builder
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class EventOperator implements Serializable {

    @Serial
    private static final long serialVersionUID = 6182830159240538099L;

    /**
     * 操作者ID
     */
    String operatorId;

    /**
     * 操作者名称
     */
    String operatorName;

    /**
     * 操作者类型
     */
    String operatorType;
}