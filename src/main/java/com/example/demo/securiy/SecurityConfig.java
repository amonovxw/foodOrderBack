package com.example.demo.securiy;

import com.example.demo.MyFilter.MyFilter;
import com.example.demo.repository.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.List;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    private final MyFilter myFilter;
    private final UserRepo userRepo;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .cors(cors -> cors.configurationSource(corsConfigurationSource()))
                .csrf(AbstractHttpConfigurer::disable)
                .formLogin(AbstractHttpConfigurer::disable)
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/api/auth/register", "/api/auth/login", "/").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/category/get").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/foods/add").permitAll()
                        .requestMatchers(HttpMethod.GET,"/api/application/get").permitAll()
                        .requestMatchers(HttpMethod.POST,"/api/application/add").permitAll()
                        .requestMatchers(HttpMethod.DELETE,"/api/application/delete/**").permitAll()
                        .requestMatchers(HttpMethod.PUT,"/api/cart/update-order").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/foods/get").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/foods/get/**").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/cart/all").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/cart/add").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/student/get").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/api/student/delete/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.POST, "/api/category/add").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/api/category/delete/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PUT, "/api/category/update/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/api/foods/delete/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE,"/api/cart/delete/**").permitAll()
                        .requestMatchers("/uploads/**").permitAll()
                        .requestMatchers("/images/**").permitAll()
                        .anyRequest().authenticated()
                )
                .addFilterBefore(myFilter, UsernamePasswordAuthenticationFilter.class);
        return http.build();
    }

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration();
        configuration.setAllowedOrigins(List.of("http://localhost:5173"));
        configuration.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS"));
        configuration.setAllowedHeaders(List.of("*"));
        configuration.setAllowCredentials(true);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration);
        return source;
    }

    @Bean
    public UserDetailsService userDetailsService() {
        return username -> {
            var user = userRepo.findByEmail(username)
                    .orElseThrow(() -> new RuntimeException("User not found"));
            return new org.springframework.security.core.userdetails.User(
                    user.getUsername(),
                    user.getPassword(),
                    List.of()
            );
        };
    }

    @Bean
    public BCryptPasswordEncoder encoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }
}