package cn.bugstack.types.design.framework.link.model2.handler;

/**
 * ILogicHandler
 *
 * @author wadecrack
 * @since 2025-12-22 18:09
 **/
public interface ILogicHandler<T, D, R> {
    default R next(T requestParameter, D dynamicContext) {
        return null;
    }

    R apply(T requestParameter, D dynamicContext) throws Exception;

}
