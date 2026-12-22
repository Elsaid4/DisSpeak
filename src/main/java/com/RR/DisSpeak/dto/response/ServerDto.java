package com.RR.DisSpeak.dto.response;

import com.RR.DisSpeak.model.entity.Server;

/** Server come lo vede il client: il proprietario è indicato solo con id e username. */
public record ServerDto(Long id, String name, Long ownerId, String ownerUsername) {

    public static ServerDto from(Server server) {
        return new ServerDto(
                server.getId(),
                server.getName(),
                server.getOwner().getId(),
                server.getOwner().getUsername());
    }
}
