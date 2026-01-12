package com.weshopifyapp.features.categories.config;

import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;

import org.springframework.data.redis.core.HashOperations;
import org.springframework.data.redis.core.RedisTemplate;;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Service;

import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class UserAuthzService {

    private RedisTemplate<String, String> redisTemplate;

    public UserAuthzService(RedisTemplate<String, String> redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    public Authentication authorizeToken(HttpServletRequest httpRequest) {
        String token = resolveToken(httpRequest);
        if (token != null && !token.isEmpty()) {
            HashOperations<String, String, String> operations = redisTemplate.opsForHash();
            String tokenExpiry = operations.get("tokenExpiry", token.trim());

            boolean isTokenValid = isTokenValid(tokenExpiry);

            if (isTokenValid) {
                String subject = null;
                String profileJason = operations.get(token, token);
                Authentication authentication = new UsernamePasswordAuthenticationToken(profileJason, null,
                        Arrays.asList(new SimpleGrantedAuthority("admin")));
                return authentication;
            }
        }

        return null;

    }

    private String resolveToken(HttpServletRequest httpRequest) {
        String tokenWithBearer = httpRequest.getHeader("Authorization");
        if (tokenWithBearer != null && !tokenWithBearer.isEmpty()) {
            log.info("Token with bearer is: " + tokenWithBearer);
            String token = tokenWithBearer.replace("Bearer", "");
            log.info("Token without bearer is: " + token);
            return token.trim();
        }
        return "";
    }

    private boolean isTokenValid(String tokenExpiry) {
        Calendar calendar = Calendar.getInstance();
        calendar.add(Calendar.SECOND, Integer.valueOf(tokenExpiry));
        Date tokenExpiryDate = calendar.getTime();
        Date currentDate = new Date();
        if (tokenExpiryDate.before(currentDate)) {
            return false;
        } else {
            return true;
        }


    }

}
