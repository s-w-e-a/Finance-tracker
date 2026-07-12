package com.financeTracker.finance_tracker_backend.security;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;
import javax.crypto.SecretKey;
import java.util.Date;

@Component
public class JwtUtil {
	private final SecretKey secretKey=Keys.hmacShaKeyFor("financeTrackerSuperSecretKeyThatIsLongEnough123456".getBytes());
	
	private final long EXPIRATION_TIME = 1000 * 60 * 60 * 24; //24 hrs in milliseconds
	
	//token generation when a user logs in successfully.
	
	public String generateToken(String username) {
		return Jwts.builder()
				.setSubject(username)
				.setIssuedAt(new Date())
				.setExpiration(new Date(System.currentTimeMillis()+EXPIRATION_TIME))
				.signWith(secretKey).compact();
		
	}
	
	//Extract username
	public String extractUsername(String token) {
		return Jwts.parserBuilder()
                .setSigningKey(secretKey)
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
	}
	
	
	// checks if token is valid or not by checking signature and expiration time
	
	public boolean validateToken(String token,String username) {
		String extractedUsername=extractUsername(token);
		return (extractedUsername.equals(username) && !isTokenExpired(token));
	}
	
	private boolean isTokenExpired(String token) {
		Date expiration = Jwts.parserBuilder()
                .setSigningKey(secretKey)
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getExpiration();
        return expiration.before(new Date());
	}
	
}

