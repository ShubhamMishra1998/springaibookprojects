package com.shubham.boardgameservice;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class SpringAIBoardGameService implements BoardGameService {
    private final ChatClient chatClient;

    public SpringAIBoardGameService(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    @Override
    public Answer askQuestion(Question question) {
        String response = chatClient.prompt()
                .user(question.question())
                .call()
                .content();

        return new Answer(response);
    }
}
