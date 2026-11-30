package org.example;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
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
                        .requestMatchers("/h2-console/**").permitAll() // Разрешаем доступ к консоли БД (для учебы)
                        .requestMatchers("/css/**", "/js/**").permitAll() // Разрешаем стили
                        .requestMatchers("/login").permitAll() // Разрешаем всем видеть страницу входа
                        .anyRequest().authenticated() // Все остальные страницы только для авторизованных
                )
                .formLogin(form -> form
                        .loginPage("/login") // Говорим, что у нас есть своя страница
                        .defaultSuccessUrl("/web", true)
                        .permitAll()
                )
                .logout(logout -> logout
                        .logoutSuccessUrl("/login?logout") // Куда перекинуть после выхода
                        .permitAll()
                )
                .csrf(csrf -> csrf.disable()) // Отключаем CSRF (пока для простоты)
                .headers(headers -> headers.frameOptions(frame -> frame.disable())); // Для H2 Console

        return http.build();
    }

    // Этот бин нужен, чтобы пароли в базе хранились в зашифрованном виде (BCrypt)
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
    @Bean
    public org.springframework.security.core.userdetails.UserDetailsService userDetailsService() {
        // Создаем пользователя "admin" с паролем "123"
        var user = org.springframework.security.core.userdetails.User.withUsername("admin")
                .password(passwordEncoder().encode("123"))
                .roles("USER")
                .build();

        return new org.springframework.security.provisioning.InMemoryUserDetailsManager(user);
    }
}