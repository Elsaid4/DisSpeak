package com.RR.DisSpeak.controller;

import com.RR.DisSpeak.dto.CreateServerDto;
import com.RR.DisSpeak.dto.response.ChannelDto;
import com.RR.DisSpeak.dto.response.ServerDto;
import com.RR.DisSpeak.security.DisSpeakUserDetails;
import com.RR.DisSpeak.service.ChannelService;
import com.RR.DisSpeak.service.ServerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/servers")
@RequiredArgsConstructor
public class ServerController {

    private final ServerService serverService;
    private final ChannelService channelService;

    /** Crea un server di cui l'utente loggato diventa proprietario e amministratore. */
    @PostMapping
    public ResponseEntity<ServerDto> createServer(
            @Valid @RequestBody CreateServerDto dto,
            @AuthenticationPrincipal DisSpeakUserDetails currentUser) {
        return ResponseEntity.ok(ServerDto.from(serverService.createServer(dto, currentUser.getId())));
    }

    /** Cerca server per nome, escludendo quelli a cui l'utente loggato è già iscritto. */
    @GetMapping("/search")
    public ResponseEntity<List<ServerDto>> searchServers(
            @RequestParam String query,
            @AuthenticationPrincipal DisSpeakUserDetails currentUser) {
        return ResponseEntity.ok(serverService.searchServers(query, currentUser.getId()).stream()
                .map(ServerDto::from)
                .toList());
    }

    /** Iscrive l'utente loggato al server indicato. */
    @PostMapping("/{serverId}/join")
    public ResponseEntity<ServerDto> joinServer(
            @PathVariable Long serverId,
            @AuthenticationPrincipal DisSpeakUserDetails currentUser) {
        return ResponseEntity.ok(ServerDto.from(serverService.joinServer(serverId, currentUser.getId())));
    }

    /** Recupera i canali di un server. */
    @GetMapping("/{serverId}/channels")
    public ResponseEntity<List<ChannelDto>> getServerChannels(@PathVariable Long serverId, @AuthenticationPrincipal DisSpeakUserDetails currentUser) {
        serverService.checkMembership(serverId, currentUser.getId());
        return ResponseEntity.ok(channelService.getChannelsByServerId(serverId).stream()
                .map(ChannelDto::from)
                .toList());
    }

}