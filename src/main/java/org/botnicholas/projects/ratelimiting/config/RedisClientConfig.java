package org.botnicholas.projects.ratelimiting.config;

import io.lettuce.core.RedisClient;
import io.lettuce.core.RedisURI;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

//We need to create a Lettuce Redis client for Bucket4J ProxyManager. Spring starter doesn't provide it.
@Configuration
@RequiredArgsConstructor
public class RedisClientConfig {
    private final RedisProps props;

    @Bean
    public RedisClient redisClient() {
        RedisURI uri = RedisURI.builder()
                .withHost(props.getHost())
                .withPort(props.getPort())
                .withDatabase(props.getDatabase())
                .withAuthentication(props.getUsername(), props.getPassword())
                .build();

        return RedisClient.create(uri);
    }
}
