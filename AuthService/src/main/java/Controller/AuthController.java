package Controller;

import Service.AuthService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Map;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

public class AuthController {


    @Autowired
    private AuthService authService;

    // Dummy login
    @PostMapping("/login")
    public Map<String, String> login(@RequestBody User user) {
        Map<String, String> response = new HashMap<>();
        // In real case, validate against DB
        if ("admin".equals(user.getUsername()) && "password".equals(user.getPassword())) {
            String token = authService.generateToken(user.getUsername());
            response.put("token", token);
        } else {
            response.put("error", "Invalid credentials");
        }
        return response;
    }

    // Optional: for checking token validity
    @GetMapping("/validate")
    public Map<String, Object> validateToken(@RequestParam String token) {
        Map<String, Object> result = new HashMap<>();
        boolean valid = authService.validateToken(token);
        result.put("valid", valid);
        if (valid) {
            result.put("username", authService.extractUsername(token));
        }
        return result;
    }
}
