package com.miles.edu.common.domain;

import com.miles.edu.common.event.DomainEvent;
import com.miles.edu.common.utils.Identified;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * @author: miles.liu
 * @description: 通用聚合根
 */
@Getter
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class AggregateRoot implements Identified, Serializable {

    @Serial
    private static final long serialVersionUID = 6310711518527620858L;

    /**
     * 通过Snowflake算法生成
     */
    private String id;
    
    /**
     * 创建时间
     */
    private OffsetDateTime createdAt;
    
    /**
     * 创建人Id
     */
    private String createdBy;
    
    /**
     * 创建人姓名
     */
    private String creator;
    
    /**
     * 更新时间
     */
    private OffsetDateTime updatedAt;
    
    /**
     * 更新人Id
     */
    private String updatedBy;
    
    /**
     * 更新人姓名
     */
    private String updater;

    /**
     * 版本号
     */
    private Long version;

    /**
     * 领域事件
     */
    private transient final List<DomainEvent> events = new ArrayList<>();

    @Override
    public String getIdentifier() {
        return id;
    }
}
