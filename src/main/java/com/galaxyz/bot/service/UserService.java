package com.galaxyz.bot.service;

import discord4j.core.spec.EmbedCreateSpec;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    public EmbedCreateSpec findRanking() {
        return EmbedCreateSpec.builder()
                .title("Ranking players")
                .build();
    }

}
