package com.RR.DisSpeak.service;

import java.util.Optional;

/**
 * Operazioni comuni ai messaggi di canale e ai messaggi privati.
 * @param <T> tipo di messaggio gestito (ChannelMessage o PrivateMessage)
 */
public abstract class MessageService<T> {

    /** Cerca un messaggio tramite id. */
    public abstract Optional<T> findById(Long id);

    /** Sostituisce il testo del messaggio. */
    public abstract T updateContent(Long id, String newContent);

    /** Elimina il messaggio. */
    public abstract void delete(Long id);
}
