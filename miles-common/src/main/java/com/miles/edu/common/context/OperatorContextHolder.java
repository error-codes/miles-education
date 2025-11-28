package com.miles.edu.common.context;

import com.miles.edu.common.domain.EventOperator;

/**
 * @author: miles.liu
 * @description: 操作者上下文适配器
 */
public class OperatorContextHolder {

    public static EventOperator get() {
        EventOperator operator = OperatorContext.get();
        if (operator != null) {
            return EventOperator.builder()
                    .operatorId(operator.getOperatorId())
                    .operatorName(operator.getOperatorName())
                    .operatorType(operator.getOperatorType())
                    .build();
        }
        return null;
    }
}
