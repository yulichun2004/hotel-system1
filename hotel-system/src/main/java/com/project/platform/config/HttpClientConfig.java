package com.project.platform.config;

import org.apache.http.client.config.RequestConfig;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.impl.conn.PoolingHttpClientConnectionManager;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.concurrent.TimeUnit;

/**
 * HTTP 客户端配置类，声明 CloseableHttpClient Bean
 */
@Configuration
public class HttpClientConfig {

    // 从配置文件读取超时时间（单位：毫秒）
    @Value("${http.client.connect-timeout:5000}")
    private int connectTimeout;

    @Value("${http.client.socket-timeout:10000}")
    private int socketTimeout;

    @Value("${http.client.connection-request-timeout:5000}")
    private int connectionRequestTimeout;

    // 连接池最大连接数
    @Value("${http.client.max-total:20}")
    private int maxTotal;

    // 单个路由最大连接数
    @Value("${http.client.default-max-per-route:10}")
    private int defaultMaxPerRoute;

    /**
     * 声明连接池管理器 Bean
     */
    @Bean
    public PoolingHttpClientConnectionManager connectionManager() {
        PoolingHttpClientConnectionManager manager = new PoolingHttpClientConnectionManager();
        manager.setMaxTotal(maxTotal); // 最大连接数
        manager.setDefaultMaxPerRoute(defaultMaxPerRoute); // 单个路由最大连接数
        return manager;
    }

    /**
     * 声明请求配置 Bean（超时设置）
     */
    @Bean
    public RequestConfig requestConfig() {
        return RequestConfig.custom()
                .setConnectTimeout(connectTimeout) // 连接超时
                .setSocketTimeout(socketTimeout) // 读取超时
                .setConnectionRequestTimeout(connectionRequestTimeout) // 从连接池获取连接的超时时间
                .build();
    }

    /**
     * 声明 CloseableHttpClient Bean（核心）
     */
    @Bean
    public CloseableHttpClient closeableHttpClient(PoolingHttpClientConnectionManager connectionManager,
                                                   RequestConfig requestConfig) {
        return HttpClients.custom()
                .setConnectionManager(connectionManager) // 设置连接池
                .setDefaultRequestConfig(requestConfig) // 设置超时配置
                .evictIdleConnections(30, TimeUnit.SECONDS) // 定期清理空闲连接
                .build();
    }
}