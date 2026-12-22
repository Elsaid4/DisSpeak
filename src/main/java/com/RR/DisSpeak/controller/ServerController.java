package com.RR.DisSpeak.controller;

import com.RR.DisSpeak.dto.CreateServerDto;
import com.RR.DisSpeak.dto.JoinServerDto;
import com.RR.DisSpeak.dto.response.ChannelDto;
import com.RR.DisSpeak.dto.response.ServerDto;
import com.RR.DisSpeak.model.entity.Channel;
import com.RR.DisSpeak.model.entity.Server;
import com.RR.DisSpeak.service.ChannelService;
import com.RR.DisSpeak.service.ServerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/servers")
@RequiredArgsConstructor
public class ServerController {

    private final ServerService serverService;
    private final ChannelService channelService;

    @PostMapping
    public ResponseEntity<ServerDto> createServer(@RequestBody CreateServerDto dto) {
        return ResponseEntity.ok(ServerDto.from(serverService.createServer(dto)));
    }

    @GetMapping("/search")
    public ResponseEntity<List<ServerDto>> searchServers(
            @RequestParam String query,
            @RequestParam Long userId) {
        return ResponseEntity.ok(serverService.searchServers(query, userId).stream()
                .map(ServerDto::from)
                .toList());
    }

    @PostMapping("/{serverId}/join")
    public ResponseEntity<ServerDto> joinServer(
            @PathVariable Long serverId,
            @RequestBody JoinServerDto dto) {
        return ResponseEntity.ok(ServerDto.from(serverService.joinServer(serverId, dto.getUserId())));
    }

    @GetMapping("/{serverId}/channels")
    public ResponseEntity<List<ChannelDto>> getServerChannels(@PathVariable Long serverId) {
        return ResponseEntity.ok(channelService.getChannelsByServerId(serverId).stream()
                .map(ChannelDto::from)
                .toList());
    }

}