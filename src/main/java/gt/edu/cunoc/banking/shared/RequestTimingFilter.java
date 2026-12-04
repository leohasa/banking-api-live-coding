package gt.edu.cunoc.banking.shared;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

// Filtro de la cadena HTTP: mide cada petición sin que los controladores lo sepan.
@Component
class RequestTimingFilter extends OncePerRequestFilter {

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response,
                                    FilterChain chain) throws ServletException, IOException {
        long start = System.nanoTime();
        try {
            chain.doFilter(request, response); // pasa la petición al siguiente filtro
        } finally {
            long ms = (System.nanoTime() - start) / 1_000_000;
            System.out.printf("[HTTP] %s %s -> %d (%d ms)%n",
                request.getMethod(), request.getRequestURI(), response.getStatus(), ms);
        }
    }
}
