package com.miles.edu.common.event;

import com.miles.edu.common.domain.AggregateRootType;
import lombok.Getter;

import static com.miles.edu.common.domain.AggregateRootType.ORDER;

/**
 * @author: miles.liu
 * @description: 领域事件类型枚举
 */
@Getter
public enum DomainEventType {

    ORDER_CREATE(ORDER);

    private final AggregateRootType arType;


    DomainEventType(AggregateRootType arType) {
        this.arType = arType;
    }

}
