package com.example.demo.controller;

import com.example.demo.dto.LoginRequest;
import com.example.demo.dto.LoginResponse;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class LoginController {

    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest request) {
        // Validación dummy (usuario=admin, pass=1234)
        if ("admin".equals(request.getUsername()) && "1234".equals(request.getPassword())) {
            return new LoginResponse("Login exitoso, bienvenido " + request.getUsername(), true);
        } else {
            return new LoginResponse("Credenciales inválidas", false);
        }
    }

    @GetMapping("/ping")
    public String ping() {
        return "Servidor activo ✅";
    }
}

