package com.RR.DisSpeak.security;

import com.RR.DisSpeak.model.entity.User;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

/** Adatta l'entità User al modello di Spring Security, conservando l'id dell'utente. */
public class DisSpeakUserDetails implements UserDetails {

    private final Long id;
    private final String username;
    private final String password;

    public DisSpeakUserDetails(User user) {
        this.id = user.getId();
        this.username = user.getUsername();
        this.password = user.getPassword();
    }

    public Long getId() {
        return id;
    }

    @Override
    public String getUsername() {
        return username;
    }

    @Override
    public String getPassword() {
        return password;
    }

    /** Ruolo globale unico: i ruoli ADMIN/MODERATOR valgono per singolo server e si controllano nei service. */
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority("ROLE_USER"));
    }
}
