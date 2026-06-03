package org.botnicholas.projects.ratelimiting.config.filters;

import io.github.bucket4j.Bucket;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.botnicholas.projects.ratelimiting.services.BucketService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@RequiredArgsConstructor
@Component
public class RateLimitingFilter extends OncePerRequestFilter {
    private final BucketService bucketService;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
//        String name = request.getRequestURI().split("/")[2];
        String ip = request.getRemoteAddr();
        Bucket bucket = bucketService.resolveBucket("rate-limit:ip:" + ip); //this will be used in redis keys...

        if(bucket.tryConsume(1)) {
           filterChain.doFilter(request, response);
        } else {
            response.setStatus(HttpStatus.TOO_MANY_REQUESTS.value());
            response.getWriter().write("Too many requests!");
        }
    }
}
