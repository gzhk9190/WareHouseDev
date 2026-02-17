package com.mbs.api.util;

import com.mbs.api.dto.jwt.JwtDTO;
import com.mbs.api.enums.ProfileRole;
import com.mbs.api.exp.AppForbiddenException;
import com.mbs.api.exp.TokenNotValidException;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;


public class JwtUtil {
    private static final int tokenLiveTime = 1000 * 3600 * 24 * 2;
    private static final String secretKey = "SalomMenDasturchimanMengaQandaySavollaringizBor";
    public static String getIdFromHeader(HttpServletRequest request, ProfileRole... requiredRoles) {
        try {
            JwtDTO dto = (JwtDTO) request.getAttribute("jwtDto");

            if (requiredRoles == null || requiredRoles.length == 0) {
                return dto.getId();
            }
            for (ProfileRole role : requiredRoles) {
                if (role.name().equals(dto.getRole())) {
                    return dto.getId();
                }
            }
        } catch (RuntimeException e) {

            throw new TokenNotValidException("Not Authorized");
        }
        throw new AppForbiddenException("Not Access");
    }
    public static String encode(String id, String phone, String role) {
        Map<String, Object> claimsMap = new HashMap<>();
        claimsMap.put("phone", phone);
        claimsMap.put("role", role);

        return Jwts.
                builder()
                .claims(claimsMap)
                .issuedAt(new Date(System.currentTimeMillis()))
                .subject(id)
                .issuer("Force turtles")
                .expiration(new Date(System.currentTimeMillis() + tokenLiveTime))
                .signWith(secretKey())
                .compact();
    }

    public static JwtDTO decode(String token) {
        try {
            // JJWT 0.12.x dan boshlab parser() ishlatiladi
            Claims claims = Jwts.parser()
                    .verifyWith(secretKey()) // Imzoni tekshirish
                    .build()
                    .parseSignedClaims(token)    // Tokenni qismlarga bo'lish
                    .getPayload();               // Ma'lumotlarni olish

            String id = claims.getSubject();
            String phone = claims.get("phone", String.class);
            String role = claims.get("role", String.class);

            return new JwtDTO(id, phone, role);

        } catch (JwtException e) {
            // Token muddati o'tgan yoki noto'g'ri bo'lsa
            System.err.println("JWT xatosi: " + e.getMessage());
            return null;
        }
    }

    private static SecretKey secretKey() {
        byte [] bytes = Decoders.BASE64.decode(secretKey);
        return Keys.hmacShaKeyFor(bytes);
    }
}

