package com.RR.DisSpeak.service;

import com.RR.DisSpeak.config.Status;
import com.RR.DisSpeak.dto.RegisterForm;
import com.RR.DisSpeak.exception.UserAlreadyExistsException;
import com.RR.DisSpeak.model.entity.User;
import com.RR.DisSpeak.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    /** Inizializza il servizio con il repository degli utenti. */
    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    /** Imposta online l'utente esistente e restituisce la versione salvata. */
    public User connect(User user) {
        if (user == null || user.getId() == null) {
            return null;
        }
        Optional<User> checkUser = userRepository.findById(user.getId());
        if (checkUser.isPresent()) {
            User storedUser = checkUser.get();
            storedUser.setStatus(Status.ONLINE);
            return userRepository.save(storedUser);
        }
        return null;
    }

    /** Imposta offline l'utente esistente e restituisce la versione salvata. */
    public User disconnect(User user) {
        if (user == null || user.getId() == null) {
            return null;
        }
        Optional<User> checkUser = userRepository.findById(user.getId());
        if (checkUser.isPresent()) {
            User storedUser = checkUser.get();
            storedUser.setStatus(Status.OFFLINE);
            return userRepository.save(storedUser);
        }
        return null;
    }

    /** Restituisce gli utenti il cui stato risulta online. */
    public List<User> getConnectedUsers() {
        return userRepository.findByStatus(Status.ONLINE);
    }


    /** Crea e salva un utente con i dati di registrazione e stato iniziale offline. */
    /** Registra un nuovo utente: controlla che username ed email siano liberi e cifra la password. */
    @Transactional
    public User registerUser(RegisterForm form) {
        String username = form.getUsername().trim();
        String email = form.getEmail().trim().toLowerCase();

        if (userRepository.existsByUsername(username)) {
            throw new UserAlreadyExistsException("username", "Username già in uso");
        }
        if (userRepository.existsByEmail(email)) {
            throw new UserAlreadyExistsException("email", "Email già registrata");
        }

        return userRepository.save(new User(
                username,
                passwordEncoder.encode(form.getPassword()),
                form.getFullName().trim(),
                email,
                Status.OFFLINE
        ));
    }


    /** Cerca un utente tramite ID e restituisce null se l'ID è nullo o non trovato. */
    public User find(Long id) {
        if (id == null) {
            return null;
        }
        Optional<User> checkUser = userRepository.findById(id);
        if (checkUser.isPresent()) {
            return checkUser.get();
        }
        return null;
    }
}
