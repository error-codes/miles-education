package com.miles.edu.common.event;

import com.miles.edu.common.context.OperatorContext;
import com.miles.edu.common.domain.AggregateRoot;
import com.miles.edu.common.domain.AggregateRootType;
import com.miles.edu.common.domain.EventOperator;
import com.miles.edu.common.utils.SnowFlakeGenerator;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldNameConstants;

import java.io.Serial;
import java.io.Serializable;
import java.time.OffsetDateTime;
import java.util.Objects;

/**
 * @author: miles.liu
 * @description: 领域事件基类
 */
@Getter
@FieldNameConstants
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public abstract class DomainEvent implements Serializable {

    @Serial
    private static final long serialVersionUID = -716563148913765750L;

    /**
     * 领域事件id
     */
    private String id;

    /**
     * 聚合根id
     */
    private String arId;

    /**
     * 领域事件类型
     */
    private DomainEventType type;

    /**
     * 聚合根类型
     */
    private AggregateRootType arType;

    /**
     * 触发者
     */
    private EventOperator trigger;

    /**
     * 触发时间
     */
    private OffsetDateTime triggerAt;

    protected DomainEvent(DomainEventType type) {
        Objects.requireNonNull(type, "Domain event type must not be null.");
        Objects.requireNonNull(OperatorContext.get(), "User must not be null.");

        this.id = newEventId();
        this.type = type;
        this.trigger = OperatorContext.get();
        this.triggerAt = OffsetDateTime.now();
    }

    public String newEventId() {
        return "EVT-" + SnowFlakeGenerator.newSnowflakeId();
    }
}
