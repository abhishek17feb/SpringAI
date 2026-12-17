package org.spring.chat.chatbot.controller;

import lombok.Getter;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/")
public class AIChatController {

    @Autowired
    private ChatClient chatClient;

    @GetMapping("/chat")
    public ResponseEntity<String> sendMessage(@RequestParam(name="message") String message,
                                              @RequestParam(name = "userName") String userName) {
        String response = chatClient.prompt(message)
                .system("You are a computer science teacher, your work is to help students" +
                        "on there queries. Don't answer anything outside computer science topics, like " +
                        "questions on Maths or anything appart from computer science. If anything else" +
                        "appart from computer science is asked, you can simply reject the query politely")
                .advisors(new SimpleLoggerAdvisor())
                .advisors(a -> a.param(ChatMemory.CONVERSATION_ID, userName))
                .call()
                .content();

        return ResponseEntity.ok(response);
    }
}
