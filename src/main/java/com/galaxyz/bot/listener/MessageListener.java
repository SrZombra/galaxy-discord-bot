package com.galaxyz.bot.listener;

import com.galaxyz.bot.handlers.EventHandle;
import discord4j.core.object.entity.Message;
import org.springframework.beans.factory.annotation.Autowired;
import reactor.core.publisher.Mono;

public abstract class MessageListener {

    @Autowired
    EventHandle eventHandle;

    public Mono<Void> processCommand(Message eventMessage) {
        return Mono.just(eventMessage)
                .filter(message -> message.getAuthor().map(user -> !user.isBot()).orElse(false))
                .filter(message -> message.getContent().contains("!galaxyz"))
                .flatMap(Message::getChannel)
                .flatMap(channel -> eventHandle.handleEvent(channel, eventMessage))
                .then();
    }



}
