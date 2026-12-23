package com.RR.DisSpeak.service;

import com.RR.DisSpeak.model.entity.PrivateChat;
import com.RR.DisSpeak.model.entity.PrivateMessage;
import com.RR.DisSpeak.model.entity.User;
import com.RR.DisSpeak.repository.PrivateMessageRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/** Messaggi privati tra utenti. I metodi specifici serviranno in R2.6. */
@Service
@RequiredArgsConstructor
public class PrivateMessageService extends MessageService<PrivateMessage> {

    private final PrivateMessageRepository privateMessageRepository;

    /** Recupera tutti i messaggi appartenenti alla chat privata indicata. */
    public List<PrivateMessage> getMessagesByChat(Long chatId) {
        return privateMessageRepository.findByChatId(chatId);
    }

    /** Crea e salva un messaggio privato; l'ora la imposta @PrePersist dell'entità. */
    public PrivateMessage createPrivateMessage(String content, User sender, PrivateChat chat) {
        PrivateMessage message = new PrivateMessage();
        message.setContent(content);
        message.setSender(sender);
        message.setChat(chat);
        return privateMessageRepository.save(message);
    }

    /** Cerca un messaggio privato tramite id. */
    @Override
    public Optional<PrivateMessage> findById(Long id) {
        return privateMessageRepository.findById(id);
    }

    /** Sostituisce il testo del messaggio; la modifica viene salvata alla fine della transazione. */
    @Override
    @Transactional
    public PrivateMessage updateContent(Long id, String newContent) {
        PrivateMessage message = privateMessageRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Messaggio non trovato: " + id));
        message.setContent(newContent);
        return message;
    }

    /** Elimina il messaggio con l'id indicato. */
    @Override
    public void delete(Long id) {
        privateMessageRepository.deleteById(id);
    }
}
