package com.RR.DisSpeak.dto.response;

import com.RR.DisSpeak.config.Status;
import com.RR.DisSpeak.model.entity.User;

/** Dati pubblici di un utente, mostrati agli altri membri. */
public record UserSummaryDto(Long id, String username, String fullName, Status status) {

    public static UserSummaryDto from(User user) {
        return new UserSummaryDto(user.getId(), user.getUsername(), user.getFullName(), user.getStatus());
    }
}
