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
@ConfigurationProperties(prefix = "spring.rate-limiting")
public class RateLimitingProps {
    private int tokens;
    private int refillDuration;
}
