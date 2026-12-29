package com.RR.DisSpeak.controller;

import com.RR.DisSpeak.dto.response.ChannelDto;
import com.RR.DisSpeak.dto.response.MemberDto;
import com.RR.DisSpeak.dto.response.MessageDto;
import com.RR.DisSpeak.dto.response.ServerDto;
import com.RR.DisSpeak.security.DisSpeakUserDetails;
import com.RR.DisSpeak.service.ChannelMessageService;
import com.RR.DisSpeak.service.ChannelService;
import com.RR.DisSpeak.service.ServerService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.Optional;

/** Pagina principale: server dell'utente, canali del server scelto, messaggi del canale scelto e membri. */
@Controller
@RequiredArgsConstructor
public class DashboardController {

    private final ServerService serverService;
    private final ChannelService channelService;
    private final ChannelMessageService messageService;

    /** La radice del sito porta alla dashboard (o al login, se non si è autenticati). */
    @GetMapping("/")
    public String root() {
        return "redirect:/dashboard";
    }

    /**
     * Mostra la dashboard. Senza parametri apre il primo server e il suo primo canale.
     * Un server o un canale non accessibile (inesistente o di cui l'utente non è membro) riporta alla dashboard.
     */
    @GetMapping("/dashboard")
    public String dashboard(@RequestParam(name = "server", required = false) Long serverId,
                            @RequestParam(name = "channel", required = false) Long channelId,
                            @AuthenticationPrincipal DisSpeakUserDetails currentUser,
                            Model model) {
        Long userId = currentUser.getId();
        model.addAttribute("currentUser", currentUser);

        List<ServerDto> servers = serverService.getServersByUserId(userId).stream()
                .map(ServerDto::from)
                .toList();
        model.addAttribute("servers", servers);
        if (servers.isEmpty()) {
            return "dashboard";                       // nessun server: la pagina invita a crearne uno
        }

        Optional<ServerDto> currentServer = pick(servers, serverId, ServerDto::id);
        if (currentServer.isEmpty()) {
            return "redirect:/dashboard";             // server inesistente o non suo
        }
        ServerDto server = currentServer.get();
        model.addAttribute("currentServer", server);

        List<ChannelDto> channels = channelService.getChannelsByServerId(server.id()).stream()
                .map(ChannelDto::from)
                .toList();
        model.addAttribute("channels", channels);
        model.addAttribute("members", serverService.getMembers(server.id(), userId).stream()
                .map(MemberDto::from)
                .toList());

        if (channels.isEmpty()) {
            return "dashboard";
        }
        Optional<ChannelDto> currentChannel = pick(channels, channelId, ChannelDto::id);
        if (currentChannel.isEmpty()) {
            return "redirect:/dashboard?server=" + server.id();   // canale non di questo server
        }
        ChannelDto channel = currentChannel.get();
        model.addAttribute("currentChannel", channel);
        model.addAttribute("messages", messageService.getMessagesForChannel(channel.id(), userId).stream()
                .map(MessageDto::from)
                .toList());
        return "dashboard";
    }

    /** Senza id sceglie il primo elemento; con un id lo cerca nella lista (vuoto se non c'è). */
    private static <T> Optional<T> pick(List<T> items, Long id, java.util.function.Function<T, Long> idOf) {
        if (id == null) {
            return items.stream().findFirst();
        }
        return items.stream().filter(item -> id.equals(idOf.apply(item))).findFirst();
    }
}
