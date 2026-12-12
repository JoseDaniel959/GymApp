package com.mycompany.GymApp.Config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configurers.userdetails.DaoAuthenticationConfigurer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) {

        http.csrf(csrf -> csrf.disable())
                .authorizeHttpRequests((authorize) -> authorize
                        .requestMatchers(
                                "/users/login",
                                "/trainees/register",
                                "/trainers/register")
                        .permitAll()
                        .anyRequest().authenticated());

        return http.build();
    }

    @Bean 
    public AuthenticationProvider authenticationProvider(){
        DaoAuthenticationConfigurer

    }

    @Bean
    public UserDetailsService userDetailsService(){

    }
}
