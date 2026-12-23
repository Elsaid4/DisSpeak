package com.RR.DisSpeak.service;

import com.RR.DisSpeak.dto.response.MessageDto;
import com.RR.DisSpeak.model.entity.Channel;
import com.RR.DisSpeak.model.entity.ChannelMessage;
import com.RR.DisSpeak.model.entity.User;
import com.RR.DisSpeak.repository.ChannelMessageRepository;
import com.RR.DisSpeak.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/** Messaggi dei canali: cronologia, invio con pubblicazione in tempo reale, modifica ed eliminazione. */
@Service
@RequiredArgsConstructor
public class ChannelMessageService extends MessageService<ChannelMessage> {

    private final ServerService serverService;
    private final ChannelMessageRepository channelMessageRepository;
    private final UserRepository userRepository;
    private final SimpMessagingTemplate messagingTemplate;

    /** Recupera i messaggi del canale, solo se l'utente è membro del server. */
    public List<ChannelMessage> getMessagesForChannel(Long channelId, Long userId) {
        serverService.checkChannelMembership(channelId, userId);
        return channelMessageRepository.findByChannelId(channelId);
    }

    /** Crea, salva e pubblica in tempo reale un messaggio sul canale indicato. */
    public ChannelMessage sendMessage(Long channelId, String content, Long userId) {
        Channel channel = serverService.checkChannelMembership(channelId, userId);
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Utente non trovato: " + userId));

        ChannelMessage message = new ChannelMessage();
        message.setContent(content);
        message.setChannel(channel);
        message.setUser(user);
        ChannelMessage savedMessage = channelMessageRepository.save(message);
        messagingTemplate.convertAndSend("/topic/channel/" + channelId, MessageDto.from(savedMessage));
        return savedMessage;
    }

    /** Cerca un messaggio di canale tramite id. */
    @Override
    public Optional<ChannelMessage> findById(Long id) {
        return channelMessageRepository.findById(id);
    }

    /** Sostituisce il testo del messaggio; la modifica viene salvata alla fine della transazione. */
    @Override
    @Transactional
    public ChannelMessage updateContent(Long id, String newContent) {
        ChannelMessage message = channelMessageRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Messaggio non trovato: " + id));
        message.setContent(newContent);
        return message;
    }

    /** Elimina il messaggio con l'id indicato. */
    @Override
    public void delete(Long id) {
        channelMessageRepository.deleteById(id);
    }
}
