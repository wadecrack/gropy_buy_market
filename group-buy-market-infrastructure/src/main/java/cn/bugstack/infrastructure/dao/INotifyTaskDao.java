package cn.bugstack.infrastructure.dao;

import cn.bugstack.infrastructure.dao.po.NotifyTask;
import org.apache.ibatis.annotations.Mapper;

/**
 * INotifyTaskDao
 *
 * @author wadecrack
 * @since 2025-12-26 16:42
 **/
@Mapper
public interface INotifyTaskDao {
    void insert(NotifyTask notifyTask);
}
