package cn.bugstack.domain.activity.model.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * MarketProductEntity
 *
 * @author wadecrack
 * @since 2025-11-28 10:34
 **/
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class MarketProductEntity {
    private String userId;
    private String goodsId;
    private String source;
    private String channel;
}
