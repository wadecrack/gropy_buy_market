package cn.bugstack.types.design.framework.link.model1;

/**
 * ILogicChainArmory
 *
 * @author wadecrack
 * @since 2025-12-22 17:55
 **/
public interface ILogicChainArmory<T,D,R> {
    ILogicLink<T, D, R> next();

    ILogicLink<T, D, R> appendNext(ILogicLink<T, D, R> next);

}
