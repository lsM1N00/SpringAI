package dev.first.myspringaiproject.chap01_chatclient;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import javax.swing.*;

@Component
public class AiRunner implements ApplicationRunner {
    private final ChatClient chatClient;

    public AiRunner(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    @Override
    public void run(ApplicationArguments args) throws Exception {
        String answer = chatClient.prompt()
                .user("Spring AI를 한 문장으로 요약해 줘")
                .call()
                .content();
        System.out.println("answer = " + answer);
    }
}