package com.galaxyz.bot.handlers;

import com.galaxyz.bot.service.UserService;
import discord4j.core.object.entity.Message;
import discord4j.core.spec.MessageCreateMono;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import discord4j.core.object.entity.channel.MessageChannel;
import reactor.core.publisher.Mono;

@Service
public class EventHandle {

    @Autowired
    UserService userService;

    public MessageCreateMono handleEvent(MessageChannel messageChannel, Message message) {
        String[] messageArray = message.getContent().split(" ");
        switch (messageArray[1]) {
            case "ranking":
                return messageChannel.createMessage(userService.findRanking());
            default:
                return messageChannel.createMessage("Lo siento, revisa la lista de comandos");
        }
    }

}
