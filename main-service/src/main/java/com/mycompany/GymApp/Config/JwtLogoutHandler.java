
package com.mycompany.GymApp.Config;
 
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.logout.LogoutHandler;
import org.springframework.stereotype.Component;

import com.mycompany.GymApp.service.Security.JWTService;
import com.mycompany.GymApp.service.Security.TokenBlacklistService;

import java.util.Date;
 
@Component
public class JwtLogoutHandler implements LogoutHandler {
 
    private final TokenBlacklistService blacklistService;
    private final JWTService jwtService;
 
    public JwtLogoutHandler(TokenBlacklistService blacklistService, JWTService jwtService) {
        this.blacklistService = blacklistService;
        this.jwtService = jwtService;
    }
 
    @Override
    public void logout(HttpServletRequest request,
                       HttpServletResponse response,
                       Authentication authentication) {
 
        String header = request.getHeader("Authorization");
        if (header == null || !header.startsWith("Bearer ")) {
            return; 
        }
 
        String token = header.substring(7);
        try {
            Date expiration = jwtService.extractExpiration(token);
            blacklistService.blacklist(token, expiration);
        } catch (Exception e) {
        }
    }
}
 