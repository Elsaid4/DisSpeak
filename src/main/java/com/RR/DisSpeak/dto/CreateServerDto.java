package com.RR.DisSpeak.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

/** Dati per creare un server: il proprietario è l'utente loggato. */
@Data
public class CreateServerDto {

    @NotBlank(message = "Inserisci il nome del server")
    @Size(max = 50, message = "Il nome può avere al massimo 50 caratteri")
    private String name;
}
