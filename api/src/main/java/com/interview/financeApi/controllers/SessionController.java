package com.interview.financeApi.controllers;

import com.interview.financeApi.models.User;
import com.interview.financeApi.services.UserService;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@AllArgsConstructor
public class SessionController {
    private final UserService userService;

    @PostMapping("/session")
    public ResponseEntity<Void> createSession(@RequestBody Map<String, String> request, HttpServletResponse response) {
        String email = request.get("email");
        if (email == null || email.isEmpty()) {
            return ResponseEntity.badRequest().build();
        }

        List<User> users = userService.findAll();
        User user = users.stream()
                .filter(u -> email.equalsIgnoreCase(u.getEmail()))
                .findFirst()
                .orElse(null);

        if (user == null) {
            return ResponseEntity.notFound().build();
        }

        Cookie cookie = new Cookie("fawdSession", user.getId().toString());
        cookie.setPath("/");
        cookie.setMaxAge(3600);
        response.addCookie(cookie);

        return ResponseEntity.ok().build();
    }
}
