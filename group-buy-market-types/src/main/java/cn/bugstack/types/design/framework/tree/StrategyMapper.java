package cn.bugstack.types.design.framework.tree;

/**
 * StrategyMapper
 *
 * @author wadecrack
 * @since 2025-11-28 10:05
 **/
public interface StrategyMapper<T ,D,R> {
        StrategyHandler<T,D,R> get(T requestParameter,D daynamicContent) throws  Exception;
        }
