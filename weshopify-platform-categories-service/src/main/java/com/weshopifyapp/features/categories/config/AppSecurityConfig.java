package com.weshopifyapp.features.categories.config;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityCustomizer;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.www.BasicAuthenticationFilter;
import lombok.extern.slf4j.Slf4j;

@Configuration
@Slf4j
public class AppSecurityConfig {

    private PasswordEncoder passwordEncoder;
    private UserAuthzService userAuthzService;

    public AppSecurityConfig(PasswordEncoder passwordEncoder, UserAuthzService userAuthzService) {
        this.passwordEncoder = passwordEncoder;
        this.userAuthzService = userAuthzService;
    }

    @Bean
    public InMemoryUserDetailsManager userDetails() {

        UserDetails user = User.withUsername("user")
                .password(passwordEncoder.encode("user"))
                .roles("user")
                .build();
        return new InMemoryUserDetailsManager(user);

    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity httpSecurity) throws Exception {
        httpSecurity.authorizeHttpRequests(request -> {
            try {
                request
                        .anyRequest()
                        .authenticated()
                        .and()
                        .cors()
                        .disable()
                        .csrf()
                        .disable()
                        .anonymous()
                        .disable()
                        .addFilterBefore(new CategoriesAuthzFilter(userAuthzService), BasicAuthenticationFilter.class);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });

        return httpSecurity.build();
    }


    @Bean
    public WebSecurityCustomizer webSecurityCustomizer() {
        log.info("Ignoring the security...");
        return (web) -> web.ignoring()
                .requestMatchers("/swagger-ui.html", "/swagger-ui/**", "/v3/api-docs/**");

    }

}