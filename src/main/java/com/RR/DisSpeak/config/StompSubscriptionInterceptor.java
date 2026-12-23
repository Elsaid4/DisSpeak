package com.RR.DisSpeak.config;

import com.RR.DisSpeak.security.DisSpeakUserDetails;
import com.RR.DisSpeak.service.ServerService;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.Message;
import org.springframework.messaging.MessageChannel;
import org.springframework.messaging.simp.stomp.StompCommand;
import org.springframework.messaging.simp.stomp.StompHeaderAccessor;
import org.springframework.messaging.support.ChannelInterceptor;
import org.springframework.messaging.support.MessageHeaderAccessor;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

/** Consente l'iscrizione a un canale solo ai membri del server a cui il canale appartiene. */
@Component
@RequiredArgsConstructor
public class StompSubscriptionInterceptor implements ChannelInterceptor {

    private static final String CHANNEL_TOPIC = "/topic/channel/";

    private final ServerService serverService;

    @Override
    public Message<?> preSend(Message<?> message, MessageChannel channel) {
        StompHeaderAccessor accessor = MessageHeaderAccessor.getAccessor(message, StompHeaderAccessor.class);
        if (accessor == null || accessor.getCommand() != StompCommand.SUBSCRIBE) {
            return message;
        }
        String destination = accessor.getDestination();
        if (destination != null && destination.startsWith(CHANNEL_TOPIC)) {
            Long channelId = parseId(destination.substring(CHANNEL_TOPIC.length()));
            serverService.checkChannelMembership(channelId, currentUserId(accessor));
        }
        return message;
    }

    /** L'utente della sessione WebSocket è quello che ha fatto login via HTTP. */
    private Long currentUserId(StompHeaderAccessor accessor) {
        if (accessor.getUser() instanceof Authentication auth
                && auth.getPrincipal() instanceof DisSpeakUserDetails user) {
            return user.getId();
        }
        throw new AccessDeniedException("Utente non autenticato");
    }

    private Long parseId(String value) {
        try {
            return Long.valueOf(value);
        } catch (NumberFormatException e) {
            throw new AccessDeniedException("Destinazione non valida");
        }
    }
}
