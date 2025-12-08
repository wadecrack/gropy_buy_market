package cn.bugstack.domain.activity.service;

import cn.bugstack.domain.activity.model.entity.MarketProductEntity;
import cn.bugstack.domain.activity.model.entity.TrialBalanceEntity;
import cn.bugstack.domain.activity.service.trial.factory.DefaultActivityStrategyFactory;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
 * IIndexGroupBuyMarketService
 *
 * @author wadecrack
 * @since 2025-11-28 11:06
 **/

public interface IIndexGroupBuyMarketService {

    TrialBalanceEntity indexMarketTrailBalance(MarketProductEntity marketProductEntity) throws Exception;

}
