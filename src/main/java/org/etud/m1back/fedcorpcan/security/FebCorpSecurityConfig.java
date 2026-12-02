package org.etud.m1back.fedcorpcan.security;

import java.util.List;

import org.etud.m1back.fedcorpcan.util.Consts;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class FebCorpSecurityConfig {

    @Value(Consts.SEC.TOKEN_PROP)
    private String token;
    
    @Value(Consts.SEC.SECURITE_API_EXCLUS_PROP)
    private List<String> urlsExclus;


    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
    	
    	return http
                .csrf(csrf -> csrf.disable())
                .httpBasic(basic -> basic.disable())
                .formLogin(form -> form.disable())
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth -> auth
                		.requestMatchers(HttpMethod.GET, "/**").permitAll()
                        .requestMatchers(this.urlsExclus.toArray(new String[0])).permitAll()
                		.anyRequest().authenticated())
                .addFilterBefore(new FebCorpTokenFilter(this.token, this.urlsExclus), UsernamePasswordAuthenticationFilter.class)
                .build();
    }
}