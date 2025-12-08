package cn.bugstack.infrastructure.dao;

import cn.bugstack.infrastructure.dao.po.Sku;
import org.apache.ibatis.annotations.Mapper;

/**
 * ISkuDao
 *
 * @author wadecrack
 * @since 2025-12-02 12:40
 **/
@Mapper
public interface ISkuDao {
    Sku querySkuByGoodsId(String goodsId);
}
