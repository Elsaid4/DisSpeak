package com.RR.DisSpeak.controller;

import com.RR.DisSpeak.dto.response.ServerDto;
import com.RR.DisSpeak.security.DisSpeakUserDetails;
import com.RR.DisSpeak.service.ServerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final ServerService serverService;

    /** Restituisce i server a cui è iscritto l'utente loggato. */
    @GetMapping("/me/servers")
    public ResponseEntity<List<ServerDto>> getMyServers(
            @AuthenticationPrincipal DisSpeakUserDetails currentUser) {
        return ResponseEntity.ok(serverService.getServersByUserId(currentUser.getId()).stream()
                .map(ServerDto::from)
                .toList());
    }


}