package com.RR.DisSpeak.dto.response;

import com.RR.DisSpeak.model.entity.Channel;
import com.RR.DisSpeak.model.entity.enums.ChannelType;

/** Canale di un server, con il solo id del server a cui appartiene. */
public record ChannelDto(Long id, String name, ChannelType type, boolean publicChannel, Long serverId) {

    public static ChannelDto from(Channel channel) {
        return new ChannelDto(
                channel.getId(),
                channel.getName(),
                channel.getType(),
                channel.isPublic(),
                channel.getServer().getId());
    }
}
