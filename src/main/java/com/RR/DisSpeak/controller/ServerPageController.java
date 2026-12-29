package com.RR.DisSpeak.controller;

import com.RR.DisSpeak.dto.CreateServerDto;
import com.RR.DisSpeak.dto.response.ServerDto;
import com.RR.DisSpeak.model.entity.Server;
import com.RR.DisSpeak.security.DisSpeakUserDetails;
import com.RR.DisSpeak.service.ServerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/** Azioni sui server fatte dalle pagine: creazione dal modale, ricerca e iscrizione. */
@Controller
@RequestMapping("/servers")
@RequiredArgsConstructor
public class ServerPageController {

    private final ServerService serverService;

    /** Crea il server dal modale della dashboard e lo apre; se il nome non è valido torna indietro con l'errore. */
    @PostMapping
    public String create(@Valid @ModelAttribute CreateServerDto form, BindingResult result,
                         @AuthenticationPrincipal DisSpeakUserDetails currentUser,
                         RedirectAttributes redirect) {
        if (result.hasErrors()) {
            redirect.addFlashAttribute("error", result.getFieldError("name").getDefaultMessage());
            return "redirect:/dashboard";
        }
        Server server = serverService.createServer(form, currentUser.getId());
        redirect.addFlashAttribute("notice", "Server \"" + server.getName() + "\" creato.");
        return "redirect:/dashboard?server=" + server.getId();
    }

    /** Pagina "Esplora server": cerca per nome tra i server a cui l'utente non è ancora iscritto. */
    @GetMapping("/discover")
    public String discover(@RequestParam(name = "query", required = false) String query,
                           @AuthenticationPrincipal DisSpeakUserDetails currentUser,
                           Model model) {
        model.addAttribute("query", query);
        model.addAttribute("results", serverService.searchServers(query, currentUser.getId()).stream()
                .map(ServerDto::from)
                .toList());
        return "discover";
    }

    /** Iscrive l'utente al server scelto dai risultati e lo apre nella dashboard. */
    @PostMapping("/{serverId}/join")
    public String join(@PathVariable Long serverId,
                       @AuthenticationPrincipal DisSpeakUserDetails currentUser,
                       RedirectAttributes redirect) {
        Server server = serverService.joinServer(serverId, currentUser.getId());
        redirect.addFlashAttribute("notice", "Sei entrato in \"" + server.getName() + "\".");
        return "redirect:/dashboard?server=" + server.getId();
    }
}
