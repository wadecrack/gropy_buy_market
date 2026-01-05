package cn.bugstack.api.dto;

import lombok.Data;

import java.util.List;

/**
 * NotifyRequestDTO
 * 这是一个用于封装通知请求数据的传输对象(Data Transfer Object)类

 *
 * @author wadecrack  // 作者名称
 * @since 2025-12-29 17:18  // 创建或最后修改的日期时间
 **/
@Data
public class NotifyRequestDTO {
    /** 组队ID */
    private String teamId;
    /** 外部单号 */
    private List<String> outTradeNoList;

}
