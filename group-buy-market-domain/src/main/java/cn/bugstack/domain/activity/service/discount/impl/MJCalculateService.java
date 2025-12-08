package cn.bugstack.domain.activity.service.discount.impl;

import cn.bugstack.domain.activity.model.valobj.GroupBuyActivityDiscountVO;
import cn.bugstack.domain.activity.service.discount.AbstractDiscountCalculateService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

/**
 * MJCalculateService
 *
 * @author wadecrack
 * @since 2025-12-05 20:01
 **/
@Slf4j
@Service("MJ")
public class MJCalculateService extends AbstractDiscountCalculateService {
    @Override
    protected BigDecimal doCalculate(BigDecimal originalPrice, GroupBuyActivityDiscountVO.GroupBuyDiscount groupBuyDiscount) {
        log.info("优惠策略折扣计算:{}", groupBuyDiscount.getDiscountType().getCode());
        String marketExpr = groupBuyDiscount.getMarketExpr();
        String[] exprArr = marketExpr.split(",");
        BigDecimal x = new BigDecimal(exprArr[0]);
        BigDecimal y = new BigDecimal(exprArr[1]);
        if(originalPrice.compareTo(x) < 0){
            return  originalPrice;
        }
        BigDecimal deductionPrice = originalPrice.subtract(y);
        if(deductionPrice.compareTo(BigDecimal.ZERO) <=0){
            return new BigDecimal("0.01");
        }
        return  deductionPrice;

    }
}
