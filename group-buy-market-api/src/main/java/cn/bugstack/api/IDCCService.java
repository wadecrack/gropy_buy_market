package cn.bugstack.api;

import cn.bugstack.api.response.Response;

/**
 * IDCCService
 *
 * @author wadecrack
 * @since 2025-12-15 11:43
 **/
public interface IDCCService {
    Response<Boolean> updateConfig(String key, String value);
}
