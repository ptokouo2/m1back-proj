package org.etud.m1back.fedcorpcan.security;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.List;

import org.etud.m1back.fedcorpcan.util.Consts;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.util.AntPathMatcher;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Classe de verification du token de securite
 * 
 * @see {@link FebCorpSecurityConfig}
 */
public class FebCorpTokenFilter extends OncePerRequestFilter {

	private final String tokenDeBase;
    private final List<String> urlsExclus;
    private final AntPathMatcher urlMatcher = new AntPathMatcher();

	public FebCorpTokenFilter(String tokenDeBase, List<String> urlsExclus) {
		this.tokenDeBase = tokenDeBase;
		this.urlsExclus = urlsExclus;
	}
	
	/**
	 * Ne pas verifier les urls exclus
	 */
	@Override
    protected boolean shouldNotFilter(HttpServletRequest request) {
        return (HttpMethod.GET.matches(request.getMethod())) 
        		|| this.urlsExclus.stream().anyMatch(pattern -> this.urlMatcher.match(pattern, request.getServletPath()));
    }
	
	/**
	 * Filtrer la requete http
	 */
	@Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)	
    		throws ServletException, IOException {

        String authHeader = request.getHeader(Consts.SEC.AUTH);

        if (authHeader != null && authHeader.startsWith(Consts.SEC.TOKEN_PREFIX + " ")) {
        	
        	String token = authHeader.substring(7);

            if (MessageDigest.isEqual(token.getBytes(StandardCharsets.UTF_8), tokenDeBase.getBytes(StandardCharsets.UTF_8))) {
            	
            	UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(
                                "api-client", null, AuthorityUtils.createAuthorityList(Consts.SEC.ROLE_PAR_DEFAUT_API));

                SecurityContextHolder.getContext().setAuthentication(authentication);
            }
        }

        filterChain.doFilter(request, response);
    }
}
