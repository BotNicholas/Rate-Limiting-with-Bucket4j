package org.botnicholas.projects.ratelimiting.config;

import io.github.bucket4j.distributed.proxy.ProxyManager;
import io.github.bucket4j.redis.lettuce.Bucket4jLettuce;
import io.lettuce.core.RedisClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class Bucket4jConfig {
    @Bean
    public ProxyManager<byte[]> proxyManager(final RedisClient client) {
        return Bucket4jLettuce.casBasedBuilder(client).build();
    }
}
