package com.ecommerce.mcp.config;

import java.io.IOException;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

@Component
public class McpAuthFilter extends OncePerRequestFilter {

    private static final String TOKEN = "mcp-secret-token";

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain)
            throws ServletException, IOException {

        if (request.getRequestURI().equals("/mcp")) {

            String authHeader =
                    request.getHeader("Authorization");
            
            System.out.println("Authorization Header = [" + authHeader + "]");

            if (authHeader == null ||
                    !authHeader.equals("Bearer " + TOKEN)) {

                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);

                response.getWriter().write(
                        "{\"error\":\"Unauthorized\"}");

                return;
            }
        }

        filterChain.doFilter(request, response);
    }
}