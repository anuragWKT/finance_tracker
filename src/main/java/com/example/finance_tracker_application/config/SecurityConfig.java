//package com.example.finance_tracker_application.config;
//
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.security.config.annotation.web.builders.HttpSecurity;
//import org.springframework.security.web.SecurityFilterChain;
//
//@Configuration
//public class SecurityConfig {
//
//    @Bean
//    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
//
//        http
//                .csrf(csrf -> csrf.disable())
//                .authorizeHttpRequests(auth -> auth
//                        // Swagger & OpenAPI
//                        .requestMatchers(
//                                "/v3/api-docs/**",
//                                "/swagger-ui/**",
//                                "/swagger-ui.html"
//                        ).permitAll()
//
//                        // allow actuator if needed (optional)
//                        // .requestMatchers("/actuator/**").permitAll()
//
//                        // all other APIs secured
//                        .anyRequest().authenticated()
//                )
//                .httpBasic(); // or formLogin()
//
//        return http.build();
//    }
//}
