package com.miles.edu.common.response;

import lombok.Data;
import lombok.experimental.SuperBuilder;

import java.util.Collections;
import java.util.List;

/**
 * @author: miles.liu
 * @description:
 */
@Data
@SuperBuilder
public class Pages<T> {

    private long total;
    private long pageNum;
    private long pageSize;
    private List<T> records;

    public static <T> Pages<T> empty(long pageSize, long pageNum) {
        return Pages.<T>builder()
                .total(0)
                .pageNum(pageNum)
                .pageSize(pageSize)
                .records(Collections.emptyList())
                .build();
    }

    public static <T> Pages<T> success(long total, long pageNum, long pageSize, List<T> records) {
        return Pages.<T>builder()
                .total(total)
                .pageNum(pageNum)
                .pageSize(pageSize)
                .records(records)
                .build();
    }

}
