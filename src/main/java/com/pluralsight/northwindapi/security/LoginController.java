package com.pluralsight.northwindapi.security;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

// Practice only: two made-up users, written in the code.
// A real app (and Capstone 3) keeps its users in a database, with scrambled (hashed) passwords.
@RestController
public class LoginController {

    private final JwtUtil jwtUtil;

    public LoginController(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    // POST /login → 200 and a token; a wrong username or password → 401
    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest request) {
        String role = findRole(request.getUsername(), request.getPassword());

        if (role == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        String token = jwtUtil.createToken(request.getUsername(), role);
        return ResponseEntity.ok(new LoginResponse(token));
    }

    // the user's role, or null when the username or password is wrong
    private String findRole(String username, String password) {
        if (!"password".equals(password)) {
            return null;
        }
        if ("admin".equals(username)) {
            return "ROLE_ADMIN";
        }
        if ("user".equals(username)) {
            return "ROLE_USER";
        }
        return null;
    }
}
