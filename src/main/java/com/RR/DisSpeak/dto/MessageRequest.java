package com.RR.DisSpeak.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

/** Testo di un nuovo messaggio: l'autore è l'utente loggato. */
@Data
public class MessageRequest {

    @NotBlank(message = "Il messaggio è vuoto")
    @Size(max = 2000, message = "Il messaggio può avere al massimo 2000 caratteri")
    private String content;
}
