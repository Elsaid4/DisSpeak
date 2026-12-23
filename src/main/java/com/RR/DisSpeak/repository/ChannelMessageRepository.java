package com.RR.DisSpeak.repository;

import com.RR.DisSpeak.model.entity.ChannelMessage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ChannelMessageRepository extends JpaRepository<ChannelMessage, Long> {
    @Query("SELECT cm FROM ChannelMessage cm WHERE cm.channel.id = :channelId ORDER BY cm.timestamp ASC")
    List<ChannelMessage> findByChannelId(@Param("channelId") Long channelId);

}
