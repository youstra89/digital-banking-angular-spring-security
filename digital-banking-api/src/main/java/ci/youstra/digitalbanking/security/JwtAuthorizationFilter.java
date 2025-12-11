package ci.youstra.digitalbanking.security;

import ci.youstra.digitalbanking.entity.User;
import ci.youstra.digitalbanking.repository.UserRepository;
import com.auth0.jwt.exceptions.TokenExpiredException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.java.Log;
import org.jetbrains.annotations.NotNull;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;

@Log
@Configuration
@RequiredArgsConstructor
public class JwtAuthorizationFilter extends OncePerRequestFilter {
    private final JwtDecoder jwtDecoder;
    private final UserRepository userRepository;


    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) {
        String path = request.getRequestURI();
        return path.startsWith("/auth") ||
                request.getMethod().equals("OPTIONS");
    }

    @Override
    protected void doFilterInternal(@NotNull HttpServletRequest request,
                                    @NotNull HttpServletResponse response,
                                    @NotNull FilterChain filterChain) throws ServletException, IOException {

        if (shouldNotFilter(request)) {
            filterChain.doFilter(request, response);
            return;
        }

        String authorizationHeader = request.getHeader("Authorization");
        if (authorizationHeader != null && authorizationHeader.startsWith("Bearer ")) {
            try {
                String      token       = authorizationHeader.substring(7);
                Jwt         decodedJWT  = jwtDecoder.decode(token);
                String      username    = decodedJWT.getSubject();
                String[]    roles       = decodedJWT.getClaim("scope").toString().split(",");

                Collection<GrantedAuthority> authorities = new ArrayList<GrantedAuthority>();
                for (String role : roles) {
                    authorities.add(new SimpleGrantedAuthority(role));
                }

                User user = userRepository.findByEmail(username).orElseThrow(() -> new UsernameNotFoundException("Aucun utilisateur rencontré avec les informations fournies"));

                CustomUserDetails principal = new CustomUserDetails(user);

                UsernamePasswordAuthenticationToken authenticationToken =
                        new UsernamePasswordAuthenticationToken(principal, null, authorities);
                SecurityContextHolder.getContext().setAuthentication(authenticationToken);
                filterChain.doFilter(request, response);

            } catch (TokenExpiredException e) {
                log.info(e.getMessage());
                response.addHeader("error-message", e.getMessage());
                response.setStatus(e.getClass().getName().equals("com.auth0.jwt.exceptions.TokenExpiredException") ? HttpServletResponse.SC_UNAUTHORIZED : HttpServletResponse.SC_FORBIDDEN);
                response.getWriter().write("{\"error\": \"RefreshToken has expired. Please login again.\"}");
            } catch (Exception e) {
                log.info(e.getMessage());
                response.addHeader("error-message", e.getMessage());
                response.setStatus(HttpServletResponse.SC_FORBIDDEN);
                response.getWriter().write("{\"error\": \"RefreshToken has expired. Please login again.\"}");
            }

        } else {
            filterChain.doFilter(request, response);
        }
    }
}
