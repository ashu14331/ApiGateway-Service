//package com.apigateway.config;
//
//import lombok.RequiredArgsConstructor;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.security.config.annotation.web.builders.HttpSecurity;
//import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
//import org.springframework.security.config.annotation.web.reactive.EnableWebFluxSecurity;
//import org.springframework.security.config.http.SessionCreationPolicy;
//import org.springframework.security.config.web.server.SecurityWebFiltersOrder;
//import org.springframework.security.web.SecurityFilterChain;
//import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
////
////@Configuration
////@RequiredArgsConstructor
////public class SecurityConFig {
////
////    private final JwtFilter jwtFilter;
////
////    @Bean
////    SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
////
////        http.csrf(AbstractHttpConfigurer::disable)
////
////                .authorizeHttpRequests(auth -> auth
////                        .requestMatchers("/api/v1/auth/**", "/public/**").permitAll()
////                        .requestMatchers("/api/v1/admin/**").hasRole("ADMIN")
////                        .requestMatchers("/api/v1/users/**")
////                        .hasAnyRole("CUSTOMER", "ADMIN")
////                        .anyRequest().authenticated()
////                )
////
////                .sessionManagement(s ->
////                        s.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
////                )
////                .addFilterBefore(jwtFilter,
////                        UsernamePasswordAuthenticationFilter.class);
////
////        return http.build();
////    }
////
////}
//
//
//import lombok.RequiredArgsConstructor;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.security.config.Customizer;
//import org.springframework.security.config.annotation.web.reactive.EnableWebFluxSecurity;
//import org.springframework.security.config.web.server.ServerHttpSecurity;
//import org.springframework.security.web.server.SecurityWebFilterChain;
//
//@Configuration
//@EnableWebFluxSecurity
//@RequiredArgsConstructor
//public class SecurityConfig {
//
//    private final JwtFilter jwtFilter;
//
//    @Bean
//    public SecurityWebFilterChain springSecurityFilterChain(
//            ServerHttpSecurity http) {
//
//        return http
//                .csrf(ServerHttpSecurity.CsrfSpec::disable)
//
//                .authorizeExchange(exchange -> exchange
//                        .pathMatchers("/api/v1/users/auth/**", "/public/**")
//                        .permitAll()
//
//                        .pathMatchers("/api/v1/users/admin/**")
//                        .hasRole("ADMIN")
//
//                        .pathMatchers("/api/v1/users/**")
//                        .hasAnyRole("CUSTOMER", "ADMIN")
//
//                        .anyExchange()
//                        .authenticated()
//                )
//                .addFilterAt(jwtFilter, SecurityWebFiltersOrder.AUTHENTICATION)
//                .httpBasic(Customizer.withDefaults())
//                .build();
//    }
//}
