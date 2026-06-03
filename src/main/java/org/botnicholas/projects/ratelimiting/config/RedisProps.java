package org.botnicholas.projects.ratelimiting.config;

import lombok.*;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
@Configuration
@ConfigurationProperties(prefix = "spring.data.redis")
public class RedisProps {
    private int port;
    private String host;
    private String username;
    private String password;
    private int database;
}
