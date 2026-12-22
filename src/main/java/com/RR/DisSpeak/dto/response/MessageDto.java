package com.RR.DisSpeak.dto.response;

import com.RR.DisSpeak.model.entity.ChannelMessage;

import java.time.LocalDateTime;

/** Messaggio di un canale, con l'autore in forma pubblica. Usato sia via REST sia via WebSocket. */
public record MessageDto(Long id, String content, LocalDateTime timestamp, Long channelId, UserSummaryDto author) {

    public static MessageDto from(ChannelMessage message) {
        return new MessageDto(
                message.getId(),
                message.getContent(),
                message.getTimestamp(),
                message.getChannel().getId(),
                UserSummaryDto.from(message.getUser()));
    }
}
