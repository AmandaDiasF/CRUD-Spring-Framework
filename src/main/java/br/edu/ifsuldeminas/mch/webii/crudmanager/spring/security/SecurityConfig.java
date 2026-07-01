package br.edu.ifsuldeminas.mch.webii.crudmanager.spring.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .authorizeHttpRequests((requests) -> requests
                .anyRequest().authenticated() // Bloqueia todas as telas do sistema
            )
            .formLogin((form) -> form
                .defaultSuccessUrl("/", true) // Vai para o menu principal após logar
                .permitAll()
            )
            .logout((logout) -> logout
                .logoutSuccessUrl("/login?logout") // Volta para o login ao sair
                .permitAll()
            );

        return http.build();
    }

    @Bean
    public UserDetailsService userDetailsService() {
        // Cria o usuário "chumbado" no código para você acessar o sistema
        UserDetails user = User.withDefaultPasswordEncoder()
            .username("admin")
            .password("123")
            .roles("USER")
            .build();

        return new InMemoryUserDetailsManager(user);
    }
}