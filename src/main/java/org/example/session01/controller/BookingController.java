package org.example.session01.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/bookings")
public class BookingController {
    private final ChatClient chatClient;
    public BookingController(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    @PostMapping
    public String chat(@RequestParam String chat ,@RequestParam String sessionId ){
        return chatClient.prompt()
                .user(chat)
                .advisors(a -> a.param("chat_memory_conversation_id",sessionId))
                .call()
                .content();

    }
}
