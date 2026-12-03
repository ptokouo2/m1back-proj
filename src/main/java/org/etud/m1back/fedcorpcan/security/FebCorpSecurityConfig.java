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

/**
 * Classe de configuration de la securite basee sur Spring security
 * 
 * @see {@link FebCorpTokenFilter}
 */
@Configuration
@EnableWebSecurity
public class FebCorpSecurityConfig {

    @Value(Consts.SEC.TOKEN_PROP)
    private String token;
    
    @Value(Consts.SEC.SECURITE_API_EXCLUS_PROP)
    private List<String> urlsExclus;

    /**
     * Filtrage des requetes http:
     * - les authentifications par compte/mot de passe sont desactivees
     * - toutes les requetes GET sont authorisees
     * - les requetes qui matchent les URLs a exclure (securite.api.urls-exclus) sont autorisees
     * - toute autre requete necessite une verifiaction du token
     * 
     * @param http une requete http
     * @return une chaine de securite
     * @throws Exception excepion potentielle
     */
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