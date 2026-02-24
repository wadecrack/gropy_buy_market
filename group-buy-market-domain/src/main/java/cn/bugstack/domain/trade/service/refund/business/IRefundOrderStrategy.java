package cn.bugstack.domain.trade.service.refund.business;

import cn.bugstack.domain.trade.model.entity.TradeRefundOrderEntity;

/**
 * IRefundOrderStrategy
 *
 * @author wadecrack
 * @since 2026-02-24 18:21
 **/
public interface IRefundOrderStrategy {
    void refundOrder(TradeRefundOrderEntity tradeRefundOrderEntity) throws Exception;
}
