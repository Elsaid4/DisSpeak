package com.RR.DisSpeak.controller;

import com.RR.DisSpeak.dto.RegisterForm;
import com.RR.DisSpeak.exception.UserAlreadyExistsException;
import com.RR.DisSpeak.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

/** Pagine di accesso e registrazione. Il POST /login lo gestisce Spring Security. */
@Controller
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;

    /** Mostra la pagina di login, o porta alla dashboard chi è già autenticato. */
    @GetMapping("/login")
    public String login(Authentication authentication) {
        return isLoggedIn(authentication) ? "redirect:/dashboard" : "login";
    }

    /** Mostra il form di registrazione vuoto. */
    @GetMapping("/register")
    public String registerForm(Model model, Authentication authentication) {
        if (isLoggedIn(authentication)) {
            return "redirect:/dashboard";
        }
        model.addAttribute("form", new RegisterForm());
        return "register";
    }

    /** Valida i dati, registra l'utente e rimanda al login; in caso di errore ripresenta il form. */
    @PostMapping("/register")
    public String register(@Valid @ModelAttribute("form") RegisterForm form, BindingResult result) {
        if (!result.hasFieldErrors("password") && !form.getPassword().equals(form.getConfirmPassword())) {
            result.rejectValue("confirmPassword", "mismatch", "Le password non coincidono");
        }
        if (result.hasErrors()) {
            return "register";
        }
        try {
            userService.registerUser(form);
        } catch (UserAlreadyExistsException e) {
            result.rejectValue(e.getField(), "duplicate", e.getMessage());
            return "register";
        } catch (DataIntegrityViolationException e) {
            // Due registrazioni contemporanee con gli stessi dati: interviene il vincolo UNIQUE del database
            result.reject("duplicate", "Username o email già in uso");
            return "register";
        }
        return "redirect:/login?registered";
    }

    private boolean isLoggedIn(Authentication authentication) {
        return authentication != null
                && authentication.isAuthenticated()
                && !(authentication instanceof AnonymousAuthenticationToken);
    }
}
