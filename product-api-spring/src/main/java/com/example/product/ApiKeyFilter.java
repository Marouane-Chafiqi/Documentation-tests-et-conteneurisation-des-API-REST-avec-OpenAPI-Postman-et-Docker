package com.example.product;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
@Component
public class ApiKeyFilter extends OncePerRequestFilter {
  @Value("${api.key}") String key;
  protected void doFilterInternal(HttpServletRequest q, HttpServletResponse r, FilterChain c) throws ServletException, IOException {
    if (q.getRequestURI().startsWith("/api/") && !("Bearer " + key).equals(q.getHeader("Authorization"))) { r.setStatus(401); return; }
    c.doFilter(q, r);
  }
}
