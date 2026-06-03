package org.botnicholas.projects.ratelimiting.services;

import io.github.bucket4j.Bandwidth;
import io.github.bucket4j.Bucket;
import io.github.bucket4j.BucketConfiguration;
import io.github.bucket4j.distributed.proxy.ProxyManager;
import lombok.RequiredArgsConstructor;
import org.botnicholas.projects.ratelimiting.config.RateLimitingProps;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.concurrent.ConcurrentHashMap;

@Service
@RequiredArgsConstructor
public class BucketService {
    private final RateLimitingProps props;
    private final ProxyManager<byte[]> proxyManager;

    public Bucket resolveBucket(String ip) {
        return proxyManager.builder()
                .build(ip.getBytes(), this::configuration);
//        return bucketMap.computeIfAbsent(ip, this::newBucket); //if not found we will create a new one
    }

    private BucketConfiguration configuration() {
//        Bandwidth bandwidth = Bandwidth.builder()
//                .capacity(props.getTokens())
//                .refillIntervally(props.getTokens(), Duration.ofMinutes(props.getRefillDuration()))
//                .build();

        return BucketConfiguration.builder()
//                .addLimit(bandwidth)
                .addLimit(limit -> limit
                        .capacity(props.getTokens())
//                        .refillGreedy(props.getTokens(), Duration.ofMinutes(props.getRefillDuration()))) // <-- this one refills bucket evenly
                        .refillIntervally(props.getTokens(), Duration.ofMinutes(props.getRefillDuration()))) // <-- this one is better for demonstration purposes
                .build();
    }

//    private Bucket newBucket(String ip) {
//        Bandwidth bandwidth = Bandwidth.builder()
//                .capacity(props.getTokens())
//                .refillIntervally(props.getTokens(), Duration.ofMinutes(props.getRefillDuration()))
//                .build();
//
//        return Bucket.builder().addLimit(bandwidth).build();
//    }
}
