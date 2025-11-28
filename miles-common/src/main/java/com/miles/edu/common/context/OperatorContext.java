package com.miles.edu.common.context;

import com.miles.edu.common.domain.EventOperator;

/**
 * @author: miles.liu
 * @description: 操作者上下文
 */
public class OperatorContext {

    private static final ThreadLocal<EventOperator> OPERATOR_CONTEXT = new ThreadLocal<>();

    public static void set(EventOperator operator) {OPERATOR_CONTEXT.set(operator);}
    public static EventOperator get() {return OPERATOR_CONTEXT.get();}
    public static void clear() {OPERATOR_CONTEXT.remove();}
}
