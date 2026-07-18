package bi.pds_gl4_g4.gestion_vente.security;

import bi.pds_gl4_g4.gestion_vente.feature.Utilisateur.entity.Utilisateur;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import lombok.Builder;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Component
public class JwtUtil {
    @Value("${app.jwt.secret}")
    private String jwtSecret;

    @Value("${app.jwt.expiration-ms}")
    private long jwtExpirationMs;

    private Key getSigningKey() {
        byte[] keyBytes = Decoders.BASE64.decode(jwtSecret);
        return Keys.hmacShaKeyFor(keyBytes);
    }

    public String generateToken(UserDetails userDetails) {
        Map<String, Object> claims = new HashMap<>();
        List<String> roles = userDetails.getAuthorities().stream()
                .map(Object::toString)
                .collect(Collectors.toList());
        claims.put("roles", roles);
        return createToken(claims, userDetails.getUsername());
    }

    private String createToken(Map<String, Object> claims, String subject) {
        Date now = new Date();
        Date expiry = new Date(now.getTime() + jwtExpirationMs);

        return Jwts.builder()
                .setClaims(claims)
                .setSubject(subject)
                .setIssuedAt(now)
                .setExpiration(expiry)
                .signWith(getSigningKey(), SignatureAlgorithm.HS256)
                .compact();
    }

    public String extractUsername(String token) {
        return extractClaim(token, Claims::getSubject);
    }

    public Date extractExpiration(String token) {
        return extractClaim(token, Claims::getExpiration);
    }

    public <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
        Claims claims = extractAllClaims(token);
        return claimsResolver.apply(claims);
    }

    private Claims extractAllClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(getSigningKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    public boolean isTokenExpired(String token) {
        return extractExpiration(token).before(new Date());
    }

    public boolean validateToken(String token, UserDetails userDetails) {
        String username = extractUsername(token);
        return username.equals(userDetails.getUsername()) && !isTokenExpired(token);
    }

//    public TokenRefreshResponse refreshToken(RefreshTokenRequest request) {
//        String requestRefreshToken = request.refreshToken();
//
////        RefreshToken refreshToken = refreshTokenService.findByToken(requestRefreshToken);
////        refreshTokenService.verifyExpiration(refreshToken);
//
//        Utilisateur user = refreshToken.getUtilisateur();
//
//        UserDetails userDetails = userDetailsService.loadUserByUsername(user.getUsername());
//        String newAccessToken =generateToken(userDetails);
//
//        // Rotation : on invalide l'ancien refresh token et on en génère un nouveau
//        RefreshToken newRefreshToken = refreshTokenService.createRefreshToken(user);
//
//        return TokenRefreshResponse.builder()
//                .token(newAccessToken)
//                .refreshToken(newRefreshToken.getToken())
//                .tokenType("Bearer")
//                .build();
//    }
//
//    @Builder
//    public record TokenRefreshResponse(
//            String token,
//            String refreshToken,
//            String tokenType
//    ) {}
//
//    public record RefreshTokenRequest(String refreshToken) {}

}
