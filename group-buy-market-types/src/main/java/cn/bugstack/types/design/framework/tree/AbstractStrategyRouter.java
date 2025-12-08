package cn.bugstack.types.design.framework.tree;

import lombok.Getter;
import lombok.Setter;

/**
 * AbstractStrategyRouter
 *
 * @author wadecrack
 * @since 2025-11-28 10:14
 **/
public abstract  class AbstractStrategyRouter <T,D,R> implements StrategyHandler<T, D, R>, StrategyMapper<T, D, R>{
    @Getter
    @Setter
    protected  StrategyHandler<T,D,R> defaultStrategyHandler=StrategyHandler.DEFAULT;


    public R router(T requestParameter,D daynamicContent) throws  Exception{
        StrategyHandler<T,D,R> strategyHandler = get(requestParameter, daynamicContent);
        if(null==strategyHandler){
            strategyHandler=defaultStrategyHandler;
        }
        return strategyHandler.apply(requestParameter,daynamicContent);
    }
}
