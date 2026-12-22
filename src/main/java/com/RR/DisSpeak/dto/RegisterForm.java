package com.RR.DisSpeak.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

/** Dati inseriti nel form di registrazione, con le regole di validazione. */
@Data
public class RegisterForm {

    @NotBlank(message = "Inserisci uno username")
    @Size(min = 3, max = 30, message = "Lo username deve avere tra 3 e 30 caratteri")
    @Pattern(regexp = "^[A-Za-z0-9._-]+$", message = "Usa solo lettere, numeri, punto, trattino e underscore")
    private String username;

    @NotBlank(message = "Inserisci l'email")
    @Email(message = "Email non valida")
    @Size(max = 100, message = "Email troppo lunga")
    private String email;

    @NotBlank(message = "Inserisci nome e cognome")
    @Size(max = 80, message = "Nome troppo lungo")
    private String fullName;

    @NotBlank(message = "Inserisci una password")
    @Size(min = 8, max = 72, message = "La password deve avere tra 8 e 72 caratteri")
    private String password;

    @NotBlank(message = "Conferma la password")
    private String confirmPassword;
}
