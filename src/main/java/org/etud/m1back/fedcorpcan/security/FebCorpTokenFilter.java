package org.etud.m1back.fedcorpcan.security;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

import org.etud.m1back.fedcorpcan.util.Consts;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class FebCorpTokenFilter extends OncePerRequestFilter {

	private final String tokenDeBase;

	public FebCorpTokenFilter(String tokenDeBase) {
		this.tokenDeBase = tokenDeBase;
	}

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {

		String authHeader = request.getHeader(Consts.SEC.AUTH);

		if (authHeader != null && authHeader.startsWith(Consts.SEC.TOKEN_PREFIX + " ")) {
			String token = authHeader.substring(7);

			// Constant-time comparison to prevent timing attacks
			if (MessageDigest.isEqual(token.getBytes(StandardCharsets.UTF_8),
					tokenDeBase.getBytes(StandardCharsets.UTF_8))) {

				UsernamePasswordAuthenticationToken autentification = new UsernamePasswordAuthenticationToken("api-client", null,
						AuthorityUtils.createAuthorityList(Consts.SEC.ROLE_PAR_DEFAUT_API));
				SecurityContextHolder.getContext().setAuthentication(autentification);
			}
		}

		filterChain.doFilter(request, response);
	}
}
