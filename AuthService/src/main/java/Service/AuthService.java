package Service;

import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;

import java.security.Key;
import java.util.Date;

public class AuthService {

    @Value("${jwt.secret}")
    private String secret;

    @Value("${jwt.expiration}")
    private long expiration;

    private Key getSigningKey() {
        return Keys.hmacShaKeyFor(secret.getBytes());//it is used to generate a secure cryptographic key
    }

    public String generateToken(String username) {
        return Jwts.builder()
                .setSubject(username)// map username as getsubject.
                .setIssuedAt(new Date())// adding issue date here
                .setExpiration(new Date(System.currentTimeMillis() + expiration))// set expiration of token
                .signWith(getSigningKey(), SignatureAlgorithm.HS256)// signing the token.
                .compact();
    }

    public boolean validateToken(String token) {
        try {
            Jwts.parserBuilder()
                    .setSigningKey(getSigningKey())
                    .build()
                    .parseClaimsJws(token);
            //.parseClaimsJws(token) checks if:
            //
            //Token was signed with this key
            //
            //Token is not expired
            //
            //Token is not tampered
            return true;
        } catch (JwtException | IllegalArgumentException e) {
            return false;
        }
    }

    public String extractUsername(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(getSigningKey())
                .build()
                .parseClaimsJws(token)   // Step 1: Validate
                .getBody()               // Step 2: Extract payload (claims)
                .getSubject();           // Step 3: Get username from the "sub" claim

    }
}
