package cn.bugstack.types.design.framework.link.model1;

/**
 * ILogicLink
 *
 * @author wadecrack
 * @since 2025-12-22 17:56
 **/
public interface ILogicLink <T,D,R> extends ILogicChainArmory<T, D, R> {
    R apply(T requestParameter, D dynamicContext) throws Exception;
}
