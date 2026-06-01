package org.botnicholas.projects.ratelimiting.services;

import io.github.bucket4j.Bandwidth;
import io.github.bucket4j.Bucket;
import lombok.RequiredArgsConstructor;
import org.botnicholas.projects.ratelimiting.config.RateLimitingProps;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.concurrent.ConcurrentHashMap;

@Service
@RequiredArgsConstructor
public class BucketService {
    private final RateLimitingProps props;
    private final ConcurrentHashMap<String, Bucket> bucketMap = new ConcurrentHashMap<>();

    public Bucket resolveBucket(String ip) {
        return bucketMap.computeIfAbsent(ip, this::newBucket); //if not found we will create a new one
    }

    private Bucket newBucket(String ip) {
        Bandwidth bandwidth = Bandwidth.builder()
                .capacity(props.getTokens())
                .refillIntervally(props.getTokens(), Duration.ofMinutes(props.getRefillDuration()))
                .build();

        return Bucket.builder().addLimit(bandwidth).build();
    }
}
