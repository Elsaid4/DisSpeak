package com.RR.DisSpeak.controller;

import com.RR.DisSpeak.dto.MessageRequest;
import com.RR.DisSpeak.dto.response.MessageDto;
import com.RR.DisSpeak.model.entity.ChannelMessage;
import com.RR.DisSpeak.service.ChannelMessageService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/channels")
@RequiredArgsConstructor
public class MessageController {

    private final ChannelMessageService messageService;

    @GetMapping("/{channelId}/messages")
    public ResponseEntity<List<MessageDto>> getChannelMessages(@PathVariable Long channelId) {
        return ResponseEntity.ok(messageService.getMessagesForChannel(channelId).stream()
                .map(MessageDto::from)
                .toList());
    }

    @PostMapping("/{channelId}/messages")
    public ResponseEntity<MessageDto> sendMessage(
            @PathVariable Long channelId,
            @RequestBody MessageRequest request) {
        return ResponseEntity.ok(MessageDto.from(
                messageService.sendMessage(channelId, request.getContent(), request.getUserId())));
    }

}
