package com.wsomad.OAuthWithSpringBoot.controller;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    @GetMapping("/")
    public String home() {
        return "Public page. Go to /login to sign in.";
    }

    @GetMapping("/profile")
    public Object profile(@AuthenticationPrincipal OAuth2User principal) {
        return principal.getAttributes(); // shows all user info JSON
    }
}
