package com.proje.eshop.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .authorizeHttpRequests(auth -> auth
                // Herkese açık: statik dosyalar, ana sayfa, ürün listesi, kayıt, giriş
                .requestMatchers("/css/**", "/js/**", "/images/**",
                                 "/", "/products/**", "/register", "/login").permitAll()
                // Yalnızca yönetici
                .requestMatchers("/admin/**").hasRole("ADMIN")
                // Geri kalan her şey giriş ister
                .anyRequest().authenticated())
            // GÜN 2: Spring'in hazır giriş sayfası. GÜN 3'te kendi login.html'imizi
            // yazınca burayı .loginPage("/login") ile değiştireceğiz.
            .formLogin(Customizer.withDefaults())
            .logout(logout -> logout.logoutSuccessUrl("/"));

        return http.build();
    }

    // Şifreler düz metin saklanmaz; BCrypt ile hash'lenir.
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
