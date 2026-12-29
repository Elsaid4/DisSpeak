package com.RR.DisSpeak.dto.response;

import com.RR.DisSpeak.model.entity.ServerMembers;
import com.RR.DisSpeak.model.entity.enums.Role;

/** Membro di un server: i dati pubblici dell'utente e il suo ruolo in quel server. */
public record MemberDto(UserSummaryDto user, Role role) {

    public static MemberDto from(ServerMembers member) {
        return new MemberDto(UserSummaryDto.from(member.getUser()), member.getRole());
    }
}
