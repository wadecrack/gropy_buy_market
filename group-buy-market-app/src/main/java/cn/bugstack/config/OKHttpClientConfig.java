package cn.bugstack.config;

import okhttp3.OkHttpClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * OKHttpClientConfig
 *
 * @author wadecrack
 * @since 2025-12-29 17:46
 **/
@Configuration
public class OKHttpClientConfig {
    @Bean
    public OkHttpClient httpClient() {
        return new OkHttpClient();
    }

}
