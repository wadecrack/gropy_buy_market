package cn.bugstack.types.design.framework.tree;

/**
 * StrategyHandler
 *
 * @author wadecrack
 * @since 2025-11-28 10:05
 **/
public interface StrategyHandler<T,D,R> {

    StrategyHandler DEFAULT=(T,D)->null;
    R apply(T requestParameter,D dynamicContent) throws  Exception;
}
