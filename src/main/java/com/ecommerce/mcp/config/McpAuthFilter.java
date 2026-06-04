package com.ecommerce.mcp.config;

import java.io.IOException;
import java.util.UUID;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

@Component
public class McpAuthFilter extends OncePerRequestFilter {

    private static final Logger log =
            LoggerFactory.getLogger(McpAuthFilter.class);

    private static final String TOKEN =
            "mcp-secret-token";

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain)
            throws ServletException, IOException {

        String requestId =
                UUID.randomUUID().toString();

        log.info("requestId={} uri={}",
                requestId,
                request.getRequestURI());

        if (request.getRequestURI().equals("/mcp")) {

            String authHeader =
                    request.getHeader("Authorization");

            if (authHeader == null ||
                    !authHeader.equals("Bearer " + TOKEN)) {

                response.setStatus(
                        HttpServletResponse.SC_UNAUTHORIZED);

                response.setContentType(
                        "application/json");

                response.getWriter().write(
                        """
                        {
                          "jsonrpc":"2.0",
                          "id":null,
                          "error":{
                            "code":-32001,
                            "message":"Unauthorized"
                          }
                        }
                        """);

                return;
            }
        }

        filterChain.doFilter(request, response);
    }
}