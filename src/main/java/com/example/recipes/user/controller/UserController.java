package com.example.recipes.user.controller;

import com.example.recipes.service.JwtService;
import com.example.recipes.user.UserService;
import com.example.recipes.user.dto.MeResponse;
import com.example.recipes.user.dto.UserUpdateRequest;
import com.example.recipes.user.entity.Users;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
@Valid
@Validated
public class UserController {
    private final UserService userService;
    private final JwtService jwtService;

    @Value("${app.jwt.access-ttl-seconds:600}")
    private int accessTtlSeconds;

    @Value("${app.jwt.cookie.secure:true}")
    private boolean cookieSecure;

    @Value("${app.jwt.cookie.domain:}")
    private String cookieDomain;

    private void addAccessTokenCookie(HttpServletResponse response, String token) {
        Cookie cookie = new Cookie("access_token", token);
        cookie.setHttpOnly(true);
        cookie.setSecure(cookieSecure);
        cookie.setPath("/");
        cookie.setMaxAge(accessTtlSeconds);

        if (cookieDomain != null && !cookieDomain.isBlank()) {
            cookie.setDomain(cookieDomain);
        }

        response.addCookie(cookie);
    }

    @PutMapping("/me")
    public MeResponse updateMyProfile(@Valid @RequestBody UserUpdateRequest request,
                                      HttpServletResponse response) {
        Users updated = userService.updateProfile(request);

        String token = jwtService.generateAccessToken(updated.getEmail(), updated.getRole().name());
        addAccessTokenCookie(response, token);

        return new MeResponse(updated.getId(), updated.getUsername(), updated.getEmail(), updated.getRole());
    }

    private void clearAccessTokenCookie(HttpServletResponse response) {
        Cookie cookie = new Cookie("access_token", "");
        cookie.setHttpOnly(true);
        cookie.setSecure(cookieSecure);
        cookie.setPath("/");
        cookie.setMaxAge(0);

        if (cookieDomain != null && !cookieDomain.isBlank()) {
            cookie.setDomain(cookieDomain);
        }

        response.addCookie(cookie);
    }

    @DeleteMapping("me")
    public ResponseEntity<?> deleteMyAccount(
            @NotBlank(message = "Password cannot be empty or null") @RequestParam String password,
            HttpServletResponse response) {

        userService.deleteProfile(password);
        clearAccessTokenCookie(response);
        return ResponseEntity.noContent().build();
    }
}
