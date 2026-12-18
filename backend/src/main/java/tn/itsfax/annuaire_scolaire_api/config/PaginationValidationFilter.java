
package tn.itsfax.annuaire_scolaire_api.config;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;

@Component
@Order(Ordered.HIGHEST_PRECEDENCE)
public class PaginationValidationFilter extends OncePerRequestFilter {

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain
    ) throws ServletException, IOException {

        String page = request.getParameter("page");
        String size = request.getParameter("size");

        String error = null;

        try {
            if (page != null && Integer.parseInt(page) < 0) {
                error = "Le numéro de page doit être supérieur ou égal à 0.";
            }

            if (size != null) {
                int pageSize = Integer.parseInt(size);

                if (pageSize <= 0) {
                    error = "La taille de page doit être supérieure à 0.";
                }
            }
        } catch (NumberFormatException ex) {
            error = "Les paramètres page et size doivent être des nombres entiers.";
        }

        if (error != null) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            response.setContentType("application/json");
            response.setCharacterEncoding("UTF-8");

            Map<String, Object> body = new LinkedHashMap<>();
            body.put("status", 400);
            body.put("error", "Bad Request");
            body.put("message", error);

            response.getWriter().write(
                    new com.fasterxml.jackson.databind.ObjectMapper()
                            .writeValueAsString(body)
            );
            return;
        }

        filterChain.doFilter(request, response);
    }
}
