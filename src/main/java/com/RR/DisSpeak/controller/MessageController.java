package com.RR.DisSpeak.controller;

import com.RR.DisSpeak.dto.MessageRequest;
import com.RR.DisSpeak.dto.response.MessageDto;
import com.RR.DisSpeak.security.DisSpeakUserDetails;
import com.RR.DisSpeak.service.ChannelMessageService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/channels")
@RequiredArgsConstructor
public class MessageController {

    private final ChannelMessageService messageService;

    @GetMapping("/{channelId}/messages")
    public ResponseEntity<List<MessageDto>> getChannelMessages(@PathVariable Long channelId, @AuthenticationPrincipal DisSpeakUserDetails currentUser) {
        return ResponseEntity.ok(messageService.getMessagesForChannel(channelId, currentUser.getId()).stream()
                .map(MessageDto::from)
                .toList());
    }

    /** Invia un messaggio nel canale a nome dell'utente loggato e restituisce il messaggio salvato. */
    @PostMapping("/{channelId}/messages")
    public ResponseEntity<MessageDto> sendMessage(
            @PathVariable Long channelId,
            @Valid @RequestBody MessageRequest request,
            @AuthenticationPrincipal DisSpeakUserDetails currentUser) {
        return ResponseEntity.ok(MessageDto.from(
                messageService.sendMessage(channelId, request.getContent().trim(), currentUser.getId())));
    }


}
