package cn.bugstack.api.dto;

import lombok.Data;

/**
 * GoodsMarketRequestDTO
 *
 * @author wadecrack
 * @since 2026-01-06 18:45
 **/
@Data
public class GoodsMarketRequestDTO {
    // 用户ID
    private String userId;
    // 渠道
    private String source;
    // 来源
    private String channel;
    // 商品ID
    private String goodsId;
}
