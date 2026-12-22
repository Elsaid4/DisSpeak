package com.RR.DisSpeak.controller;

import com.RR.DisSpeak.dto.SignInDto;
import com.RR.DisSpeak.model.entity.User;
import com.RR.DisSpeak.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/auth")
@CrossOrigin(origins = "http://localhost:3000")
public class AuthenticationController {

    @Autowired
    private UserService userService;

    /** Registra l'utente, lo marca online e restituisce il profilo creato. */
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody SignInDto register) {
        User user = userService.registerUser(register);
        userService.connect(user);
        return ResponseEntity.ok(user);
    }

}
